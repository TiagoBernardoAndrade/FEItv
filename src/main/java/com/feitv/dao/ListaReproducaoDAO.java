package com.feitv.dao;

import com.feitv.model.ListaReproducao;

import java.sql.SQLException;
import java.util.List;

/**
 * Interface DAO (Data Access Object) para operações de persistência de {@link ListaReproducao}.
 *
 * <p>Define o contrato de acesso ao banco de dados para listas de reprodução,
 * cobrindo CRUD completo e gerenciamento dos vídeos associados a cada lista.
 * A implementação concreta está em {@link ListaReproducaoDAOImpl}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see ListaReproducaoDAOImpl
 */
public interface ListaReproducaoDAO {

    /**
     * Persiste uma nova lista de reprodução no banco de dados.
     *
     * <p>Após inserção bem-sucedida, o id gerado é atribuído ao objeto via
     * {@link ListaReproducao#setId(int)}.</p>
     *
     * @param lista objeto {@link ListaReproducao} a ser salvo
     * @return {@code true} se inserido com sucesso; {@code false} caso contrário
     * @throws SQLException se ocorrer erro no banco de dados
     */
    boolean salvar(ListaReproducao lista) throws SQLException;

    /**
     * Atualiza os dados (nome e descrição) de uma lista existente.
     *
     * <p>Só atualiza se a lista pertencer ao usuário correto (verificação via {@code usuario_id}).</p>
     *
     * @param lista objeto com os novos dados e o id da lista a atualizar
     * @return {@code true} se atualizado; {@code false} se a lista não foi encontrada
     * @throws SQLException se ocorrer erro no banco de dados
     */
    boolean atualizar(ListaReproducao lista) throws SQLException;

    /**
     * Remove uma lista de reprodução do banco de dados.
     *
     * <p>Só remove se a lista pertencer ao usuário correto. As associações em
     * {@code lista_video} são removidas em cascata pelo banco.</p>
     *
     * @param lista objeto com o id da lista a excluir
     * @return {@code true} se excluído; {@code false} se a lista não foi encontrada
     * @throws SQLException se ocorrer erro no banco de dados
     */
    boolean excluir(ListaReproducao lista) throws SQLException;

    /**
     * Busca todas as listas de reprodução de um usuário, já com os vídeos carregados.
     *
     * @param usuarioId id do usuário
     * @return lista de {@link ListaReproducao}; lista vazia se o usuário não tiver listas
     * @throws SQLException se ocorrer erro no banco de dados
     */
    List<ListaReproducao> buscarPorUsuario(int usuarioId) throws SQLException;

    /**
     * Associa um vídeo a uma lista de reprodução (tabela {@code lista_video}).
     *
     * <p>Utiliza {@code ON CONFLICT DO NOTHING} para evitar duplicatas silenciosamente.</p>
     *
     * @param listaId id da lista
     * @param videoId id do vídeo a adicionar
     * @return {@code true} se adicionado; {@code false} se o vídeo já estava na lista
     * @throws SQLException se ocorrer erro no banco de dados
     */
    boolean adicionarVideo(int listaId, int videoId) throws SQLException;

    /**
     * Remove a associação de um vídeo com uma lista de reprodução.
     *
     * @param listaId id da lista
     * @param videoId id do vídeo a remover
     * @return {@code true} se removido; {@code false} se a associação não existia
     * @throws SQLException se ocorrer erro no banco de dados
     */
    boolean removerVideo(int listaId, int videoId) throws SQLException;

    /**
     * Carrega e popula os vídeos de uma lista diretamente no objeto {@link ListaReproducao}.
     *
     * <p>Realiza JOIN entre {@code lista_video}, {@code video}, {@code filme} e {@code serie}
     * para retornar objetos polimórficos corretamente tipados.</p>
     *
     * @param lista objeto cuja lista de vídeos será populada
     * @throws SQLException se ocorrer erro no banco de dados
     */
    void carregarVideos(ListaReproducao lista) throws SQLException;
}
