package com.feitv.model;

/**
 * Representa uma série no catálogo do FEItv.
 *
 * <p>Especializa {@link Video} e implementa {@link Situacao}, adicionando
 * os atributos específicos de uma série: número de temporadas, número de
 * episódios e situação de exibição.</p>
 *
 * <p>No banco de dados, os dados desta classe são armazenados na tabela {@code serie},
 * que possui uma chave estrangeira para a tabela {@code video} (estratégia Table Per Class).</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see Video
 * @see Situacao
 */
public class Serie extends Video implements Situacao {

    /** Número de temporadas da série. */
    private int numeroTemporadas;

    /** Número total de episódios da série. */
    private int numeroEpisodios;

    /** Situação atual de exibição da série. */
    private Situacao.Status situacao;

    /**
     * Construtor padrão sem argumentos.
     */
    public Serie() {}

    /**
     * Construtor completo para criação de uma série com todos os atributos.
     *
     * @param id                identificador único
     * @param titulo            título da série
     * @param descricao         sinopse
     * @param anoLancamento     ano de lançamento
     * @param genero            gênero (ex: Drama, Suspense)
     * @param curtidas          número de curtidas
     * @param numeroTemporadas  número de temporadas
     * @param numeroEpisodios   número total de episódios
     * @param situacao          situação atual de exibição
     */
    public Serie(int id, String titulo, String descricao, int anoLancamento,
                 String genero, int curtidas, int numeroTemporadas,
                 int numeroEpisodios, Situacao.Status situacao) {
        super(id, titulo, descricao, anoLancamento, genero, curtidas);
        this.numeroTemporadas = numeroTemporadas;
        this.numeroEpisodios = numeroEpisodios;
        this.situacao = situacao;
    }

    /**
     * Retorna o tipo do conteúdo como {@code "SERIE"}.
     *
     * @return string {@code "SERIE"}
     */
    @Override
    public String getTipo() { return "SERIE"; }

    /**
     * Retorna a situação atual de exibição da série.
     *
     * @return {@link Situacao.Status} atual
     */
    @Override
    public Situacao.Status getSituacao() { return situacao; }

    /**
     * Define a situação de exibição da série.
     *
     * @param situacao novo {@link Situacao.Status}
     */
    @Override
    public void setSituacao(Situacao.Status situacao) { this.situacao = situacao; }

    /**
     * Retorna o número de temporadas da série.
     *
     * @return número de temporadas
     */
    public int getNumeroTemporadas() { return numeroTemporadas; }

    /**
     * Define o número de temporadas da série.
     *
     * @param numeroTemporadas novo número de temporadas
     */
    public void setNumeroTemporadas(int numeroTemporadas) { this.numeroTemporadas = numeroTemporadas; }

    /**
     * Retorna o número total de episódios da série.
     *
     * @return número de episódios
     */
    public int getNumeroEpisodios() { return numeroEpisodios; }

    /**
     * Define o número total de episódios da série.
     *
     * @param numeroEpisodios novo número de episódios
     */
    public void setNumeroEpisodios(int numeroEpisodios) { this.numeroEpisodios = numeroEpisodios; }
}
