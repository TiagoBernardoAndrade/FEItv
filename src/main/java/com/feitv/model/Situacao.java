package com.feitv.model;

public interface Situacao {

    enum Status {
        EM_ANDAMENTO("Em Andamento"),
        ENCERRADA("Encerrada"),
        CANCELADA("Cancelada");

        private final String descricao;
        Status(String descricao) { this.descricao = descricao; }

        @Override
        public String toString() { return descricao; }
    }

    Situacao.Status getSituacao();
    void setSituacao(Situacao.Status situacao);
}
