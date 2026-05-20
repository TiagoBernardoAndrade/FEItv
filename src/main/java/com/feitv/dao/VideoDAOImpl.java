package com.feitv.dao;

import com.feitv.model.Filme;
import com.feitv.model.Serie;
import com.feitv.model.Situacao;
import com.feitv.model.Video;
import com.feitv.util.ConexaoBanco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação concreta de {@link VideoDAO} com acesso ao PostgreSQL via JDBC.
 *
 * <p>Centraliza todas as queries SQL relacionadas à entidade {@link Video} e suas
 * subclasses ({@link Filme} e {@link Serie}). Utiliza JOINs com as tabelas
 * {@code filme} e {@code serie} para reconstruir os objetos polimorficamente.</p>
 *
 * <p>As operações de curtida são executadas em transações para garantir consistência
 * entre a tabela {@code usuario_curtida} e o contador {@code curtidas} na tabela {@code video}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see VideoDAO
 * @see ConexaoBanco
 */
public class VideoDAOImpl implements VideoDAO {

    /** SQL para listar todos os vídeos com dados de filme e série via LEFT JOIN. */
    private static final String SQL_LISTAR_TODOS = """
            SELECT v.*, f.duracao_minutos, f.diretor,
                   s.numero_temporadas, s.numero_episodios, s.situacao
            FROM video v
            LEFT JOIN filme f ON v.id = f.id
            LEFT JOIN serie s ON v.id = s.id
            ORDER BY v.titulo
            """;

    /** SQL para buscar vídeos por título (case-insensitive, busca parcial). */
    private static final String SQL_BUSCAR_POR_NOME = """
            SELECT v.*, f.duracao_minutos, f.diretor,
                   s.numero_temporadas, s.numero_episodios, s.situacao
            FROM video v
            LEFT JOIN filme f ON v.id = f.id
            LEFT JOIN serie s ON v.id = s.id
            WHERE LOWER(v.titulo) LIKE LOWER(?)
            ORDER BY v.titulo
            """;

    /** SQL para verificar se um usuário já curtiu um vídeo. */
    private static final String SQL_CHECK_CURTIDA =
            "SELECT COUNT(*) FROM usuario_curtida WHERE usuario_id=? AND video_id=?";

    /** SQL para inserir um registro de curtida. */
    private static final String SQL_INSERT_CURTIDA =
            "INSERT INTO usuario_curtida (usuario_id, video_id) VALUES (?,?)";

    /** SQL para incrementar o contador de curtidas do vídeo. */
    private static final String SQL_INCREMENT_CURTIDAS =
            "UPDATE video SET curtidas = curtidas + 1 WHERE id = ?";

    /** SQL para remover um registro de curtida. */
    private static final String SQL_DELETE_CURTIDA =
            "DELETE FROM usuario_curtida WHERE usuario_id=? AND video_id=?";

    /** SQL para decrementar o contador de curtidas (mínimo zero). */
    private static final String SQL_DECREMENT_CURTIDAS =
            "UPDATE video SET curtidas = GREATEST(curtidas-1, 0) WHERE id=?";

    /**
     * {@inheritDoc}
     *
     * <p>Executa JOIN com {@code filme} e {@code serie} para retornar
     * objetos polimorficamente tipados via {@link #mapear(ResultSet)}.</p>
     */
    @Override
    public List<Video> listarTodos() throws SQLException {
        List<Video> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR_TODOS)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    /**
     * {@inheritDoc}
     *
     * <p>O termo é envolvido com {@code %} para busca parcial via {@code LIKE}.</p>
     */
    @Override
    public List<Video> buscarPorNome(String nome) throws SQLException {
        List<Video> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_POR_NOME)) {
            ps.setString(1, "%" + nome + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    /**
     * {@inheritDoc}
     *
     * <p>A operação é executada em transação: insere em {@code usuario_curtida}
     * e incrementa {@code curtidas} em {@code video} atomicamente.</p>
     */
    @Override
    public boolean curtir(int videoId, int usuarioId) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_CHECK_CURTIDA)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, videoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) return false;
        }
        try (Connection con = ConexaoBanco.getConexao()) {
            con.setAutoCommit(false);
            try {
                PreparedStatement ps1 = con.prepareStatement(SQL_INSERT_CURTIDA);
                ps1.setInt(1, usuarioId);
                ps1.setInt(2, videoId);
                ps1.executeUpdate();

                PreparedStatement ps2 = con.prepareStatement(SQL_INCREMENT_CURTIDAS);
                ps2.setInt(1, videoId);
                ps2.executeUpdate();

                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    /**
     * {@inheritDoc}
     *
     * <p>A operação é executada em transação: remove de {@code usuario_curtida}
     * e decrementa {@code curtidas} em {@code video} atomicamente.
     * O valor mínimo do contador é zero ({@code GREATEST}).</p>
     */
    @Override
    public boolean descurtir(int videoId, int usuarioId) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao()) {
            con.setAutoCommit(false);
            try {
                PreparedStatement ps1 = con.prepareStatement(SQL_DELETE_CURTIDA);
                ps1.setInt(1, usuarioId);
                ps1.setInt(2, videoId);
                if (ps1.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }
                PreparedStatement ps2 = con.prepareStatement(SQL_DECREMENT_CURTIDAS);
                ps2.setInt(1, videoId);
                ps2.executeUpdate();
                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean usuarioCurtiu(int videoId, int usuarioId) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_CHECK_CURTIDA)) {
            ps.setInt(1, usuarioId);
            ps.setInt(2, videoId);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }

    /**
     * Mapeia uma linha do {@link ResultSet} para o objeto polimórfico correto
     * ({@link Filme} ou {@link Serie}), com base na coluna {@code tipo}.
     *
     * <p>Este método é {@code public static} para ser reutilizado por
     * {@link ListaReproducaoDAOImpl} ao carregar os vídeos de uma lista.</p>
     *
     * @param rs {@link ResultSet} posicionado na linha a ser mapeada
     * @return instância de {@link Filme} ou {@link Serie} com os dados preenchidos
     * @throws SQLException se ocorrer erro ao ler os dados do ResultSet
     */
    public static Video mapear(ResultSet rs) throws SQLException {
        String tipo      = rs.getString("tipo");
        int id           = rs.getInt("id");
        String titulo    = rs.getString("titulo");
        String descricao = rs.getString("descricao");
        int ano          = rs.getInt("ano_lancamento");
        String genero    = rs.getString("genero");
        int curtidas     = rs.getInt("curtidas");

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
}
