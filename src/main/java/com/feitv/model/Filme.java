package com.feitv.model;

/**
 * Representa um filme no catálogo do FEItv.
 *
 * <p>Especializa {@link Video} adicionando os atributos específicos de um filme:
 * duração em minutos e nome do diretor.</p>
 *
 * <p>No banco de dados, os dados desta classe são armazenados na tabela {@code filme},
 * que possui uma chave estrangeira para a tabela {@code video} (estratégia Table Per Class).</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see Video
 */
public class Filme extends Video {

    /** Duração do filme em minutos. */
    private int duracaoMinutos;

    /** Nome do diretor do filme. */
    private String diretor;

    /**
     * Construtor padrão sem argumentos.
     */
    public Filme() {}

    /**
     * Construtor completo para criação de um filme com todos os atributos.
     *
     * @param id              identificador único
     * @param titulo          título do filme
     * @param descricao       sinopse
     * @param anoLancamento   ano de lançamento
     * @param genero          gênero (ex: Ação, Drama)
     * @param curtidas        número de curtidas
     * @param duracaoMinutos  duração em minutos
     * @param diretor         nome do diretor
     */
    public Filme(int id, String titulo, String descricao, int anoLancamento,
                 String genero, int curtidas, int duracaoMinutos, String diretor) {
        super(id, titulo, descricao, anoLancamento, genero, curtidas);
        this.duracaoMinutos = duracaoMinutos;
        this.diretor = diretor;
    }

    /**
     * Retorna o tipo do conteúdo como {@code "FILME"}.
     *
     * @return string {@code "FILME"}
     */
    @Override
    public String getTipo() { return "FILME"; }

    /**
     * Retorna a duração do filme em minutos.
     *
     * @return duração em minutos
     */
    public int getDuracaoMinutos() { return duracaoMinutos; }

    /**
     * Define a duração do filme em minutos.
     *
     * @param duracaoMinutos nova duração em minutos
     */
    public void setDuracaoMinutos(int duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }

    /**
     * Retorna o nome do diretor do filme.
     *
     * @return nome do diretor, ou {@code null} se não informado
     */
    public String getDiretor() { return diretor; }

    /**
     * Define o nome do diretor do filme.
     *
     * @param diretor nome do diretor
     */
    public void setDiretor(String diretor) { this.diretor = diretor; }
}
