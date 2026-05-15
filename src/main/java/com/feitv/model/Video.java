package com.feitv.model;

import com.feitv.util.ConexaoBanco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata Video.
 * Além dos atributos, contém os métodos de acesso ao banco (sem DAO separado).
 */
public abstract class Video {

    private int id;
    private String titulo;
    private String descricao;
    private int anoLancamento;
    private String genero;
    private int curtidas;

    public Video() {}

    public Video(int id, String titulo, String descricao,
                 int anoLancamento, String genero, int curtidas) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
        this.curtidas = curtidas;
    }

    public abstract String getTipo();

    // ── Métodos de banco ──────────────────────────────────────

    /**
     * Busca vídeos pelo título (parcial, sem distinção de maiúsculas).
     * Retorna lista de Filme ou Serie conforme o tipo no banco.
     */
    public static List<Video> buscarPorNome(String nome) throws SQLException {
        String sql = """
                SELECT v.*, f.duracao_minutos, f.diretor,
                       s.numero_temporadas, s.numero_episodios, s.situacao
                FROM video v
                LEFT JOIN filme f ON v.id = f.id
                LEFT JOIN serie s ON v.id = s.id
                WHERE LOWER(v.titulo) LIKE LOWER(?)
                ORDER BY v.titulo
                """;
        List<Video> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + nome + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    /**
     * Lista todos os vídeos do banco.
     */
    public static List<Video> listarTodos() throws SQLException {
        String sql = """
                SELECT v.*, f.duracao_minutos, f.diretor,
                       s.numero_temporadas, s.numero_episodios, s.situacao
                FROM video v
                LEFT JOIN filme f ON v.id = f.id
                LEFT JOIN serie s ON v.id = s.id
                ORDER BY v.titulo
                """;
        List<Video> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    /**
     * Registra uma curtida do usuário neste vídeo.
     * Retorna false se o usuário já curtiu.
     */
    public boolean curtir(int usuarioId) throws SQLException {
        // Verifica se já curtiu
        String check = "SELECT COUNT(*) FROM usuario_curtida WHERE usuario_id=? AND video_id=?";
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(check)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, this.id);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) return false;
        }
        // Insere curtida e incrementa contador — dentro de uma transação
        try (Connection con = ConexaoBanco.getConexao()) {
            con.setAutoCommit(false);
            try {
                PreparedStatement ps1 = con.prepareStatement(
                        "INSERT INTO usuario_curtida (usuario_id, video_id) VALUES (?,?)");
                ps1.setInt(1, usuarioId);
                ps1.setInt(2, this.id);
                ps1.executeUpdate();

                PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE video SET curtidas = curtidas + 1 WHERE id = ?");
                ps2.setInt(1, this.id);
                ps2.executeUpdate();

                con.commit();
                this.curtidas++;
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    /**
     * Remove a curtida do usuário neste vídeo.
     * Retorna false se o usuário não havia curtido.
     */
    public boolean descurtir(int usuarioId) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao()) {
            con.setAutoCommit(false);
            try {
                PreparedStatement ps1 = con.prepareStatement(
                        "DELETE FROM usuario_curtida WHERE usuario_id=? AND video_id=?");
                ps1.setInt(1, usuarioId);
                ps1.setInt(2, this.id);
                if (ps1.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }

                PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE video SET curtidas = GREATEST(curtidas-1,0) WHERE id=?");
                ps2.setInt(1, this.id);
                ps2.executeUpdate();

                con.commit();
                this.curtidas = Math.max(0, this.curtidas - 1);
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    /**
     * Verifica se um usuário já curtiu este vídeo.
     */
    public boolean usuarioCurtiu(int usuarioId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuario_curtida WHERE usuario_id=? AND video_id=?";
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, this.id);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }

    // ── Mapeamento ResultSet → objeto ─────────────────────────

    public static Video mapear(ResultSet rs) throws SQLException {
        String tipo     = rs.getString("tipo");
        int id          = rs.getInt("id");
        String titulo   = rs.getString("titulo");
        String descricao = rs.getString("descricao");
        int ano         = rs.getInt("ano_lancamento");
        String genero   = rs.getString("genero");
        int curtidas    = rs.getInt("curtidas");

        if ("FILME".equals(tipo)) {
            return new Filme(id, titulo, descricao, ano, genero, curtidas,
                    rs.getInt("duracao_minutos"), rs.getString("diretor"));
        } else {
            String sit = rs.getString("situacao");
            Situacao.Status status = (sit != null)
                    ? Situacao.Status.valueOf(sit) : Situacao.Status.EM_ANDAMENTO;
            return new Serie(id, titulo, descricao, ano, genero, curtidas,
                    rs.getInt("numero_temporadas"), rs.getInt("numero_episodios"), status);
        }
    }

    // ── Getters e Setters ─────────────────────────────────────

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getCurtidas() { return curtidas; }
    public void setCurtidas(int curtidas) { this.curtidas = curtidas; }

    @Override
    public String toString() { return titulo + " (" + anoLancamento + ")"; }
}
