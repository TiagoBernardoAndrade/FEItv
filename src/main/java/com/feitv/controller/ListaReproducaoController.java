package com.feitv.controller;

import com.feitv.dao.ListaReproducaoDAO;
import com.feitv.dao.ListaReproducaoDAOImpl;
import com.feitv.dao.VideoDAO;
import com.feitv.dao.VideoDAOImpl;
import com.feitv.model.ListaReproducao;
import com.feitv.model.Usuario;
import com.feitv.model.Video;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

/**
 * Controller responsável pela lógica de negócio relacionada a {@link ListaReproducao}.
 *
 * <p>Coordena operações de CRUD sobre listas de reprodução e gerenciamento
 * de seus vídeos, sempre delegando a persistência ao {@link ListaReproducaoDAO}.
 * Garante que todas as operações sejam restritas ao usuário logado.</p>
 *
 * <p>Suporta injeção de dependência via construtor para facilitar testes unitários.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see ListaReproducaoDAO
 * @see ListaReproducaoDAOImpl
 */
public class ListaReproducaoController {

    /** DAO utilizado para persistência de listas de reprodução. */
    private final ListaReproducaoDAO listaDAO;

    /** DAO utilizado para buscas de vídeos ao adicionar à lista. */
    private final VideoDAO videoDAO;

    /**
     * Construtor padrão — instancia as implementações concretas dos DAOs.
     */
    public ListaReproducaoController() {
        this.listaDAO = new ListaReproducaoDAOImpl();
        this.videoDAO = new VideoDAOImpl();
    }

    /**
     * Construtor com injeção de dependência.
     *
     * @param listaDAO implementação de {@link ListaReproducaoDAO}
     * @param videoDAO implementação de {@link VideoDAO}
     */
    public ListaReproducaoController(ListaReproducaoDAO listaDAO, VideoDAO videoDAO) {
        this.listaDAO = listaDAO;
        this.videoDAO = videoDAO;
    }

    /**
     * Retorna todas as listas do usuário logado, já com os vídeos carregados.
     *
     * @return lista de {@link ListaReproducao}; lista vazia se não houver usuário logado ou em caso de erro
     */
    public List<ListaReproducao> listarMinhasListas() {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null) return Collections.emptyList();
        try { return listaDAO.buscarPorUsuario(u.getId()); }
        catch (SQLException e) { return Collections.emptyList(); }
    }

    /**
     * Cria uma nova lista de reprodução para o usuário logado.
     *
     * @param nome      nome da lista (obrigatório)
     * @param descricao descrição opcional
     * @return {@code null} se criado com sucesso; mensagem de erro caso contrário
     */
    public String criar(String nome, String descricao) {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null)                      return "Faça login primeiro.";
        if (nome == null || nome.isBlank()) return "Nome é obrigatório.";
        try {
            ListaReproducao l = new ListaReproducao(0, nome.trim(), descricao, u.getId());
            return listaDAO.salvar(l) ? null : "Erro ao criar lista.";
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /**
     * Edita o nome e a descrição de uma lista existente.
     *
     * @param lista     lista a ser editada
     * @param novoNome  novo nome (obrigatório)
     * @param novaDesc  nova descrição (pode ser vazia)
     * @return {@code null} se editado com sucesso; mensagem de erro caso contrário
     */
    public String editar(ListaReproducao lista, String novoNome, String novaDesc) {
        if (novoNome == null || novoNome.isBlank()) return "Nome não pode ser vazio.";
        lista.setNome(novoNome.trim());
        lista.setDescricao(novaDesc);
        try { return listaDAO.atualizar(lista) ? null : "Erro ao editar."; }
        catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /**
     * Exclui uma lista de reprodução.
     *
     * @param lista lista a ser excluída
     * @return {@code null} se excluído com sucesso; mensagem de erro caso contrário
     */
    public String excluir(ListaReproducao lista) {
        try { return listaDAO.excluir(lista) ? null : "Lista não encontrada."; }
        catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /**
     * Busca vídeos pelo nome para uso no diálogo de adição de vídeo à lista.
     *
     * <p>Utilizado pela View para popular o diálogo de seleção de vídeos,
     * sem que a View precise acessar o {@link VideoDAO} diretamente.</p>
     *
     * @param termo termo de busca
     * @return lista de {@link Video}s correspondentes; lista vazia se nenhum for encontrado
     */
    public List<Video> buscarVideosPorNome(String termo) {
        if (termo == null || termo.isBlank()) return Collections.emptyList();
        try { return videoDAO.buscarPorNome(termo.trim()); }
        catch (SQLException e) { return Collections.emptyList(); }
    }

    /**
     * Prepara os dados necessários para o diálogo de seleção de vídeo na View.
     *
     * <p>Encapsula a criação do array de rótulos e a associação com os objetos
     * {@link Video} correspondentes, evitando que a View manipule índices e listas.</p>
     *
     * @param termo termo de busca pelo nome do vídeo
     * @return array de Object onde [0] é {@code String[]} com os rótulos para exibição
     *         e [1] é {@code List<Video>} com os objetos na mesma ordem;
     *         ambos {@code null} se não houver resultados
     */
    public Object[] prepararOpcoesVideo(String termo) {
        List<Video> resultados = buscarVideosPorNome(termo);
        if (resultados.isEmpty()) return new Object[]{null, null};
        String[] opcoes = resultados.stream()
                .map(v -> v.getTitulo() + " (" + v.getTipo() + ")")
                .toArray(String[]::new);
        return new Object[]{opcoes, resultados};
    }

    /**
     * Adiciona um vídeo à lista e recarrega os vídeos da lista em memória.
     *
     * @param lista   lista à qual o vídeo será adicionado
     * @param videoId id do vídeo a adicionar
     * @return {@code null} se adicionado com sucesso; mensagem de erro caso contrário
     */
    public String adicionarVideo(ListaReproducao lista, int videoId) {
        try {
            boolean ok = listaDAO.adicionarVideo(lista.getId(), videoId);
            if (!ok) return "Vídeo já está na lista.";
            listaDAO.carregarVideos(lista);
            return null;
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /**
     * Remove um vídeo da lista e recarrega os vídeos da lista em memória.
     *
     * @param lista   lista da qual o vídeo será removido
     * @param videoId id do vídeo a remover
     * @return {@code null} se removido com sucesso; mensagem de erro caso contrário
     */
    public String removerVideo(ListaReproducao lista, int videoId) {
        try {
            boolean ok = listaDAO.removerVideo(lista.getId(), videoId);
            if (!ok) return "Vídeo não encontrado.";
            listaDAO.carregarVideos(lista);
            return null;
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /**
     * Recarrega os vídeos de uma lista diretamente do banco de dados.
     *
     * <p>Pode ser chamado pela View após operações externas que alterem o conteúdo da lista.</p>
     *
     * @param lista lista cujos vídeos serão recarregados
     */
    public void recarregarVideos(ListaReproducao lista) {
        try { listaDAO.carregarVideos(lista); }
        catch (SQLException e) { System.err.println("Erro ao recarregar vídeos: " + e.getMessage()); }
    }
}
