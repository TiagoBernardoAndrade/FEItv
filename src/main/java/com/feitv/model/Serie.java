package com.feitv.model;

public class Serie extends Video implements Situacao {

    private int numeroTemporadas;
    private int numeroEpisodios;
    private Situacao.Status situacao;

    public Serie() {}

    public Serie(int id, String titulo, String descricao, int ano, String genero,
                 int curtidas, int numeroTemporadas, int numeroEpisodios, Situacao.Status situacao) {
        super(id, titulo, descricao, ano, genero, curtidas);
        this.numeroTemporadas = numeroTemporadas;
        this.numeroEpisodios = numeroEpisodios;
        this.situacao = situacao;
    }

    @Override
    public String getTipo() { return "SERIE"; }

    @Override
    public Situacao.Status getSituacao() { return situacao; }

    @Override
    public void setSituacao(Situacao.Status situacao) { this.situacao = situacao; }

    public int getNumeroTemporadas() { return numeroTemporadas; }
    public void setNumeroTemporadas(int n) { this.numeroTemporadas = n; }

    public int getNumeroEpisodios() { return numeroEpisodios; }
    public void setNumeroEpisodios(int n) { this.numeroEpisodios = n; }
}
