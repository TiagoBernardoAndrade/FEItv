package com.feitv.model;

/**
 * Classe abstrata que representa um conteúdo de vídeo no catálogo FEItv.
 *
 * <p>É a superclasse da hierarquia de conteúdos do sistema. Define os atributos
 * comuns a todos os tipos de vídeo (filmes e séries) e declara o método abstrato
 * {@link #getTipo()}, que cada subclasse deve implementar para identificar seu tipo.</p>
 *
 * <p>Esta classe contém apenas atributos, getters e setters.
 * Toda a lógica de persistência está em {@link com.feitv.dao.VideoDAOImpl}.</p>
 *
 * <p>Hierarquia:</p>
 * <pre>
 *   Video (abstrata)
 *   ├── Filme
 *   └── Serie
 * </pre>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see Filme
 * @see Serie
 */
public abstract class Video {

    /** Identificador único do vídeo no banco de dados. */
    private int id;

    /** Título do vídeo. */
    private String titulo;

    /** Descrição ou sinopse do conteúdo. */
    private String descricao;

    /** Ano de lançamento do conteúdo. */
    private int anoLancamento;

    /** Gênero do conteúdo (ex: Ação, Drama, Comédia). */
    private String genero;

    /** Número total de curtidas recebidas pelo vídeo. */
    private int curtidas;

    /**
     * Construtor padrão sem argumentos.
     */
    public Video() {}

    /**
     * Construtor completo para criação de um vídeo com todos os atributos base.
     *
     * @param id             identificador único
     * @param titulo         título do conteúdo
     * @param descricao      sinopse ou descrição
     * @param anoLancamento  ano de lançamento
     * @param genero         gênero do conteúdo
     * @param curtidas       número de curtidas
     */
    public Video(int id, String titulo, String descricao,
                 int anoLancamento, String genero, int curtidas) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
        this.curtidas = curtidas;
    }

    /**
     * Retorna o tipo do conteúdo como string.
     *
     * <p>Deve ser implementado pelas subclasses para identificar o tipo:
     * {@code "FILME"} ou {@code "SERIE"}.</p>
     *
     * @return string representando o tipo do vídeo
     */
    public abstract String getTipo();

    /**
     * Retorna o identificador único do vídeo.
     *
     * @return id do vídeo
     */
    public int getId() { return id; }

    /**
     * Define o identificador único do vídeo.
     *
     * @param id novo id
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retorna o título do vídeo.
     *
     * @return título
     */
    public String getTitulo() { return titulo; }

    /**
     * Define o título do vídeo.
     *
     * @param titulo novo título
     */
    public void setTitulo(String titulo) { this.titulo = titulo; }

    /**
     * Retorna a descrição ou sinopse do vídeo.
     *
     * @return descrição
     */
    public String getDescricao() { return descricao; }

    /**
     * Define a descrição ou sinopse do vídeo.
     *
     * @param descricao nova descrição
     */
    public void setDescricao(String descricao) { this.descricao = descricao; }

    /**
     * Retorna o ano de lançamento do vídeo.
     *
     * @return ano de lançamento
     */
    public int getAnoLancamento() { return anoLancamento; }

    /**
     * Define o ano de lançamento do vídeo.
     *
     * @param anoLancamento novo ano de lançamento
     */
    public void setAnoLancamento(int anoLancamento) { this.anoLancamento = anoLancamento; }

    /**
     * Retorna o gênero do vídeo.
     *
     * @return gênero
     */
    public String getGenero() { return genero; }

    /**
     * Define o gênero do vídeo.
     *
     * @param genero novo gênero
     */
    public void setGenero(String genero) { this.genero = genero; }

    /**
     * Retorna o número de curtidas do vídeo.
     *
     * @return número de curtidas
     */
    public int getCurtidas() { return curtidas; }

    /**
     * Define o número de curtidas do vídeo.
     *
     * @param curtidas novo número de curtidas
     */
    public void setCurtidas(int curtidas) { this.curtidas = curtidas; }

    /**
     * Retorna uma representação textual do vídeo no formato {@code "Título (Ano)"}.
     *
     * @return string com título e ano de lançamento
     */
    @Override
    public String toString() { return titulo + " (" + anoLancamento + ")"; }
}
