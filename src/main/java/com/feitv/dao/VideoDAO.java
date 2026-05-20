package com.feitv.dao;

import com.feitv.model.Video;

import java.sql.SQLException;
import java.util.List;

/**
 * Interface DAO (Data Access Object) para operações de persistência de {@link Video}.
 *
 * <p>Define o contrato de acesso ao banco de dados para a entidade {@link Video},
 * incluindo listagem, busca e gerenciamento de curtidas. A implementação concreta
 * está em {@link VideoDAOImpl}.</p>
 *
 * <p>O uso de interface permite a troca da implementação sem impactar os Controllers,
 * facilitando testes e manutenção.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see VideoDAOImpl
 */
public interface VideoDAO {

    /**
     * Retorna todos os vídeos cadastrados no catálogo, ordenados por título.
     *
     * @return lista de {@link Video}s; lista vazia se não houver registros
     * @throws SQLException se ocorrer erro no acesso ao banco de dados
     */
    List<Video> listarTodos() throws SQLException;

    /**
     * Busca vídeos cujo título contenha o termo informado (case-insensitive).
     *
     * @param nome termo de busca (parcial ou completo)
     * @return lista de {@link Video}s correspondentes; lista vazia se nenhum for encontrado
     * @throws SQLException se ocorrer erro no acesso ao banco de dados
     */
    List<Video> buscarPorNome(String nome) throws SQLException;

    /**
     * Registra uma curtida de um usuário em um vídeo.
     *
     * <p>Retorna {@code false} se o usuário já curtiu este vídeo anteriormente.</p>
     *
     * @param videoId   id do vídeo a ser curtido
     * @param usuarioId id do usuário que está curtindo
     * @return {@code true} se a curtida foi registrada; {@code false} se já havia curtido
     * @throws SQLException se ocorrer erro no acesso ao banco de dados
     */
    boolean curtir(int videoId, int usuarioId) throws SQLException;

    /**
     * Remove a curtida de um usuário de um vídeo.
     *
     * <p>Retorna {@code false} se o usuário não havia curtido este vídeo.</p>
     *
     * @param videoId   id do vídeo a ser descurtido
     * @param usuarioId id do usuário que está removendo a curtida
     * @return {@code true} se a curtida foi removida; {@code false} se não havia curtida
     * @throws SQLException se ocorrer erro no acesso ao banco de dados
     */
    boolean descurtir(int videoId, int usuarioId) throws SQLException;

    /**
     * Verifica se um usuário já curtiu um determinado vídeo.
     *
     * @param videoId   id do vídeo
     * @param usuarioId id do usuário
     * @return {@code true} se o usuário curtiu; {@code false} caso contrário
     * @throws SQLException se ocorrer erro no acesso ao banco de dados
     */
    boolean usuarioCurtiu(int videoId, int usuarioId) throws SQLException;
}
