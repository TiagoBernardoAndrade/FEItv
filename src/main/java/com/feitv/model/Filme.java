package com.feitv.model;

public class Filme extends Video {

    private int duracaoMinutos;
    private String diretor;

    public Filme() {}

    public Filme(int id, String titulo, String descricao, int ano, String genero,
                 int curtidas, int duracaoMinutos, String diretor) {
        super(id, titulo, descricao, ano, genero, curtidas);
        this.duracaoMinutos = duracaoMinutos;
        this.diretor = diretor;
    }

    @Override
    public String getTipo() { return "FILME"; }

    public int getDuracaoMinutos() { return duracaoMinutos; }
    public void setDuracaoMinutos(int duracaoMinutos) { this.duracaoMinutos = duracaoMinutos; }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }
}
