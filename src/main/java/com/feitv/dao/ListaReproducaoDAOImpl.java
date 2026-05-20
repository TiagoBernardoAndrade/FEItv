package com.feitv.dao;

import com.feitv.model.ListaReproducao;
import com.feitv.model.Video;
import com.feitv.util.ConexaoBanco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação concreta de {@link ListaReproducaoDAO} com acesso ao PostgreSQL via JDBC.
 *
 * <p>Centraliza todas as queries SQL relacionadas às listas de reprodução,
 * incluindo CRUD completo e gerenciamento das associações N:N com vídeos
 * via tabela {@code lista_video}.</p>
 *
 * <p>Utiliza a sintaxe PostgreSQL {@code RETURNING id} para obter o id
 * gerado após inserções, e {@code ON CONFLICT DO NOTHING} para evitar
 * duplicatas na associação de vídeos.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see ListaReproducaoDAO
 * @see ConexaoBanco
 */
public class ListaReproducaoDAOImpl implements ListaReproducaoDAO {

    /** SQL para inserir uma nova lista, retornando o id gerado. */
    private static final String SQL_INSERIR =
            "INSERT INTO lista_reproducao (nome, descricao, usuario_id) VALUES (?,?,?) RETURNING id";

    /** SQL para atualizar nome e descrição de uma lista (restrito ao dono). */
    private static final String SQL_ATUALIZAR =
            "UPDATE lista_reproducao SET nome=?, descricao=? WHERE id=? AND usuario_id=?";

    /** SQL para excluir uma lista (restrito ao dono). */
    private static final String SQL_EXCLUIR =
            "DELETE FROM lista_reproducao WHERE id=? AND usuario_id=?";

    /** SQL para buscar todas as listas de um usuário, ordenadas por nome. */
    private static final String SQL_BUSCAR_POR_USUARIO =
            "SELECT * FROM lista_reproducao WHERE usuario_id=? ORDER BY nome";

    /** SQL para associar um vídeo a uma lista (ignora duplicatas). */
    private static final String SQL_ADICIONAR_VIDEO =
            "INSERT INTO lista_video (lista_id, video_id) VALUES (?,?) ON CONFLICT DO NOTHING";

    /** SQL para remover a associação de um vídeo com uma lista. */
    private static final String SQL_REMOVER_VIDEO =
            "DELETE FROM lista_video WHERE lista_id=? AND video_id=?";

    /** SQL para carregar os vídeos de uma lista com JOIN completo. */
    private static final String SQL_CARREGAR_VIDEOS = """
            SELECT v.*, f.duracao_minutos, f.diretor,
                   s.numero_temporadas, s.numero_episodios, s.situacao
            FROM lista_video lv
            JOIN video v ON lv.video_id = v.id
            LEFT JOIN filme f ON v.id = f.id
            LEFT JOIN serie s ON v.id = s.id
            WHERE lv.lista_id = ?
            """;

    /**
     * {@inheritDoc}
     *
     * <p>Usa {@code RETURNING id} (sintaxe PostgreSQL) para capturar e
     * atribuir o id gerado ao objeto {@link ListaReproducao}.</p>
     */
    @Override
    public boolean salvar(ListaReproducao lista) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_INSERIR)) {
            ps.setString(1, lista.getNome());
            ps.setString(2, lista.getDescricao());
            ps.setInt(3, lista.getUsuarioId());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                lista.setId(rs.getInt(1));
                return true;
            }
        }
        return false;
    }

    /** {@inheritDoc} */
    @Override
    public boolean atualizar(ListaReproducao lista) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_ATUALIZAR)) {
            ps.setString(1, lista.getNome());
            ps.setString(2, lista.getDescricao());
            ps.setInt(3, lista.getId());
            ps.setInt(4, lista.getUsuarioId());
            return ps.executeUpdate() > 0;
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean excluir(ListaReproducao lista) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_EXCLUIR)) {
            ps.setInt(1, lista.getId());
            ps.setInt(2, lista.getUsuarioId());
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * {@inheritDoc}
     *
     * <p>Para cada lista encontrada, chama {@link #carregarVideos(ListaReproducao)}
     * para popular os vídeos associados antes de retornar.</p>
     */
    @Override
    public List<ListaReproducao> buscarPorUsuario(int usuarioId) throws SQLException {
        List<ListaReproducao> listas = new ArrayList<>();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_POR_USUARIO)) {
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ListaReproducao l = new ListaReproducao(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        rs.getInt("usuario_id")
                );
                carregarVideos(l);
                listas.add(l);
            }
        }
        return listas;
    }

    /** {@inheritDoc} */
    @Override
    public boolean adicionarVideo(int listaId, int videoId) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_ADICIONAR_VIDEO)) {
            ps.setInt(1, listaId);
            ps.setInt(2, videoId);
            return ps.executeUpdate() > 0;
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean removerVideo(int listaId, int videoId) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_REMOVER_VIDEO)) {
            ps.setInt(1, listaId);
            ps.setInt(2, videoId);
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * {@inheritDoc}
     *
     * <p>Delega o mapeamento de cada linha ao método estático
     * {@link VideoDAOImpl#mapear(ResultSet)}, reutilizando a lógica
     * de criação polimórfica de {@link Video}.</p>
     */
    @Override
    public void carregarVideos(ListaReproducao lista) throws SQLException {
        List<Video> videos = new ArrayList<>();
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_CARREGAR_VIDEOS)) {
            ps.setInt(1, lista.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) videos.add(VideoDAOImpl.mapear(rs));
        }
        lista.setVideos(videos);
    }
}
