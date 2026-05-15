package com.feitv.model;

import com.feitv.util.ConexaoBanco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Model ListaReproducao com SQL integrado (sem DAO separado).
 */
public class ListaReproducao {

    private int id;
    private String nome;
    private String descricao;
    private int usuarioId;
    private List<Video> videos = new ArrayList<>();

    public ListaReproducao() {}

    public ListaReproducao(int id, String nome, String descricao, int usuarioId) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.usuarioId = usuarioId;
    }

    // ── Métodos de banco ──────────────────────────────────────

    /**
     * Salva a lista no banco e preenche o id gerado.
     */
    public boolean salvar() throws SQLException {
        String sql = "INSERT INTO lista_reproducao (nome, descricao, usuario_id) VALUES (?,?,?) RETURNING id";
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, this.nome);
            ps.setString(2, this.descricao);
            ps.setInt(3, this.usuarioId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                this.id = rs.getInt(1);
                return true;
            }
        }
        return false;
    }

    /**
     * Atualiza nome e descrição da lista no banco.
     */
    public boolean atualizar() throws SQLException {
        String sql = "UPDATE lista_reproducao SET nome=?, descricao=? WHERE id=? AND usuario_id=?";
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, this.nome);
            ps.setString(2, this.descricao);
            ps.setInt(3, this.id);
            ps.setInt(4, this.usuarioId);
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Remove a lista do banco.
     */
    public boolean excluir() throws SQLException {
        String sql = "DELETE FROM lista_reproducao WHERE id=? AND usuario_id=?";
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, this.id);
            ps.setInt(2, this.usuarioId);
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Retorna todas as listas de um usuário, já com os vídeos carregados.
     */
    public static List<ListaReproducao> buscarPorUsuario(int usuarioId) throws SQLException {
        String sql = "SELECT * FROM lista_reproducao WHERE usuario_id=? ORDER BY nome";
        List<ListaReproducao> listas = new ArrayList<>();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ListaReproducao l = new ListaReproducao(
                        rs.getInt("id"), rs.getString("nome"),
                        rs.getString("descricao"), rs.getInt("usuario_id"));
                l.carregarVideos(); // carrega os vídeos da lista
                listas.add(l);
            }
        }
        return listas;
    }

    /**
     * Adiciona um vídeo a esta lista no banco.
     */
    public boolean adicionarVideo(int videoId) throws SQLException {
        String sql = "INSERT INTO lista_video (lista_id, video_id) VALUES (?,?) ON CONFLICT DO NOTHING";
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, this.id);
            ps.setInt(2, videoId);
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Remove um vídeo desta lista no banco.
     */
    public boolean removerVideo(int videoId) throws SQLException {
        String sql = "DELETE FROM lista_video WHERE lista_id=? AND video_id=?";
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, this.id);
            ps.setInt(2, videoId);
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Carrega os vídeos desta lista do banco e preenche a lista interna.
     */
    public void carregarVideos() throws SQLException {
        String sql = """
                SELECT v.*, f.duracao_minutos, f.diretor,
                       s.numero_temporadas, s.numero_episodios, s.situacao
                FROM lista_video lv
                JOIN video v ON lv.video_id = v.id
                LEFT JOIN filme f ON v.id = f.id
                LEFT JOIN serie s ON v.id = s.id
                WHERE lv.lista_id = ?
                """;
        videos.clear();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, this.id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) videos.add(Video.mapear(rs));
        }
    }

    // ── Getters e Setters ─────────────────────────────────────

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public List<Video> getVideos() { return videos; }
    public void setVideos(List<Video> videos) { this.videos = videos; }

    @Override
    public String toString() { return nome; }
}
