package com.feitv.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma lista de reprodução personalizada de um usuário no FEItv.
 *
 * <p>Cada lista pertence a um único {@link Usuario} e pode conter múltiplos
 * {@link Video}s. No banco de dados, o relacionamento N:N entre lista e vídeo
 * é gerenciado pela tabela {@code lista_video}.</p>
 *
 * <p>Toda lógica de persistência está em {@link com.feitv.dao.ListaReproducaoDAOImpl}
 * e a lógica de negócio está em {@link com.feitv.controller.ListaReproducaoController}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see Video
 * @see Usuario
 */
public class ListaReproducao {

    /** Identificador único da lista no banco de dados. */
    private int id;

    /** Nome da lista de reprodução. */
    private String nome;

    /** Descrição opcional da lista. */
    private String descricao;

    /** Identificador do usuário dono da lista (FK para tabela {@code usuario}). */
    private int usuarioId;

    /** Lista de vídeos contidos nesta playlist. Carregada pelo DAO. */
    private List<Video> videos = new ArrayList<>();

    /**
     * Construtor padrão sem argumentos.
     */
    public ListaReproducao() {}

    /**
     * Construtor completo para criação de uma lista com todos os atributos.
     *
     * @param id         identificador único
     * @param nome       nome da lista
     * @param descricao  descrição opcional
     * @param usuarioId  id do usuário dono da lista
     */
    public ListaReproducao(int id, String nome, String descricao, int usuarioId) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.usuarioId = usuarioId;
    }

    /**
     * Retorna o identificador único da lista.
     *
     * @return id da lista
     */
    public int getId() { return id; }

    /**
     * Define o identificador único da lista.
     *
     * @param id novo id
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retorna o nome da lista de reprodução.
     *
     * @return nome da lista
     */
    public String getNome() { return nome; }

    /**
     * Define o nome da lista de reprodução.
     *
     * @param nome novo nome
     */
    public void setNome(String nome) { this.nome = nome; }

    /**
     * Retorna a descrição da lista.
     *
     * @return descrição, ou {@code null} se não informada
     */
    public String getDescricao() { return descricao; }

    /**
     * Define a descrição da lista.
     *
     * @param descricao nova descrição
     */
    public void setDescricao(String descricao) { this.descricao = descricao; }

    /**
     * Retorna o identificador do usuário dono da lista.
     *
     * @return id do usuário
     */
    public int getUsuarioId() { return usuarioId; }

    /**
     * Define o identificador do usuário dono da lista.
     *
     * @param usuarioId id do usuário
     */
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    /**
     * Retorna os vídeos associados a esta lista.
     *
     * <p>A lista é populada pelo {@link com.feitv.dao.ListaReproducaoDAOImpl}
     * ao buscar as listas do usuário.</p>
     *
     * @return lista de {@link Video}s, nunca {@code null}
     */
    public List<Video> getVideos() { return videos; }

    /**
     * Define os vídeos associados a esta lista.
     *
     * @param videos nova lista de vídeos
     */
    public void setVideos(List<Video> videos) { this.videos = videos; }

    /**
     * Retorna o nome da lista como representação textual.
     *
     * @return nome da lista
     */
    @Override
    public String toString() { return nome; }
}
