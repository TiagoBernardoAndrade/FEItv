package com.feitv.controller;

import com.feitv.dao.VideoDAO;
import com.feitv.dao.VideoDAOImpl;
import com.feitv.model.Filme;
import com.feitv.model.Serie;
import com.feitv.model.Usuario;
import com.feitv.model.Video;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

/**
 * Controller responsável pela lógica de negócio relacionada a {@link Video}.
 *
 * <p>Atua como intermediário entre a camada View e a camada DAO ({@link VideoDAO}),
 * tratando validações, regras de negócio e convertendo resultados do DAO
 * em mensagens prontas para exibição na interface.</p>
 *
 * <p>Suporta injeção de dependência via construtor para facilitar testes unitários.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see VideoDAO
 * @see VideoDAOImpl
 */
public class VideoController {

    /** DAO utilizado para persistência de vídeos. */
    private final VideoDAO videoDAO;

    /**
     * Construtor padrão — instancia o {@link VideoDAOImpl} como implementação.
     */
    public VideoController() {
        this.videoDAO = new VideoDAOImpl();
    }

    /**
     * Construtor com injeção de dependência.
     *
     * @param videoDAO implementação de {@link VideoDAO} a ser utilizada
     */
    public VideoController(VideoDAO videoDAO) {
        this.videoDAO = videoDAO;
    }

    /**
     * Retorna todos os vídeos do catálogo.
     *
     * @return lista de {@link Video}s; lista vazia em caso de erro
     */
    public List<Video> listarTodos() {
        try { return videoDAO.listarTodos(); }
        catch (SQLException e) { return Collections.emptyList(); }
    }

    /**
     * Busca vídeos por nome. Se o termo for vazio ou nulo, retorna todos os vídeos.
     *
     * @param nome termo de busca (parcial ou completo)
     * @return lista de {@link Video}s correspondentes; lista vazia em caso de erro
     */
    public List<Video> buscarPorNome(String nome) {
        try {
            if (nome == null || nome.isBlank()) return videoDAO.listarTodos();
            return videoDAO.buscarPorNome(nome.trim());
        } catch (SQLException e) {
            System.err.println("Erro ao buscar: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Registra uma curtida do usuário logado no vídeo informado.
     *
     * @param video vídeo a ser curtido
     * @return mensagem de feedback para exibição na View
     */
    public String curtir(Video video) {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null) return "Faça login para curtir.";
        try {
            return videoDAO.curtir(video.getId(), u.getId())
                    ? "Curtido!" : "Você já curtiu este vídeo.";
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /**
     * Remove a curtida do usuário logado do vídeo informado.
     *
     * @param video vídeo a ser descurtido
     * @return mensagem de feedback para exibição na View
     */
    public String descurtir(Video video) {
        Usuario u = UsuarioController.getUsuarioLogado();
        if (u == null) return "Faça login para descurtir.";
        try {
            return videoDAO.descurtir(video.getId(), u.getId())
                    ? "Curtida removida." : "Você não curtiu este vídeo.";
        } catch (SQLException e) { return "Erro: " + e.getMessage(); }
    }

    /**
     * Busca vídeos por nome e retorna um par com a lista e mensagem de feedback.
     *
     * <p>Encapsula a decisão de exibir aviso de "nenhum resultado" no Controller,
     * evitando lógica condicional baseada no tamanho da lista na View.</p>
     *
     * @param nome termo de busca
     * @return array de Object onde [0] é {@code List<Video>} e [1] é {@code String} de feedback
     *         (null se houver resultados, mensagem de aviso se a lista estiver vazia)
     */
    public Object[] buscarPorNomeComFeedback(String nome) {
        List<Video> videos = buscarPorNome(nome);
        String feedback = videos.isEmpty()
                ? "Nenhum vídeo encontrado para \"" + nome + "\"."
                : null;
        return new Object[]{videos, feedback};
    }

    /**
     * Retorna o total de curtidas atual de um vídeo.
     *
     * <p>Permite que a View atualize contadores sem acessar o modelo diretamente.</p>
     *
     * @param video vídeo consultado
     * @return número de curtidas
     */
    public int getCurtidas(Video video) {
        return video.getCurtidas();
    }

    /**
     * Retorna os detalhes específicos de um vídeo formatados para exibição na View.
     *
     * <p>Evita que a View precise conhecer as subclasses ({@link Filme} ou {@link Serie})
     * diretamente, respeitando o princípio de encapsulamento do MVC.</p>
     *
     * <p>Retorna um array de exatamente 3 Strings:</p>
     * <ul>
     *   <li>Para {@link Filme}: diretor, duração em minutos, string vazia</li>
     *   <li>Para {@link Serie}: número de temporadas, número de episódios, situação</li>
     * </ul>
     *
     * @param video vídeo cujos detalhes específicos serão formatados
     * @return array de 3 Strings prontas para exibição; strings vazias se o tipo for desconhecido
     */
    public String[] getDetalhesEspecificos(Video video) {
        if (video instanceof Filme filme) {
            return new String[]{
                "Diretor: " + (filme.getDiretor() != null ? filme.getDiretor() : "-"),
                "Duração: " + filme.getDuracaoMinutos() + " min",
                ""
            };
        } else if (video instanceof Serie serie) {
            return new String[]{
                "Temporadas: " + serie.getNumeroTemporadas(),
                "Episódios: "  + serie.getNumeroEpisodios(),
                "Situação: "   + (serie.getSituacao() != null
                        ? serie.getSituacao().name().replace("_", " ") : "-")
            };
        }
        return new String[]{"", "", ""};
    }
}
