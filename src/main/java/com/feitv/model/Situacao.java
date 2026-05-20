package com.feitv.model;

/**
 * Interface que define o contrato de situação de exibição para séries.
 *
 * <p>Qualquer classe que implemente esta interface deve fornecer um
 * {@link Status} representando o estado atual de exibição do conteúdo.</p>
 *
 * <p>O enum interno {@link Status} define os três estados possíveis de uma série:</p>
 * <ul>
 *   <li>{@link Status#EM_ANDAMENTO} — série ainda em produção/exibição</li>
 *   <li>{@link Status#ENCERRADA} — série concluída normalmente</li>
 *   <li>{@link Status#CANCELADA} — série cancelada antes do previsto</li>
 * </ul>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see Serie
 */
public interface Situacao {

    /**
     * Enum que representa os possíveis estados de exibição de uma série.
     */
    enum Status {

        /** Série ainda em produção ou exibição ativa. */
        EM_ANDAMENTO("Em Andamento"),

        /** Série que encerrou normalmente após todas as temporadas. */
        ENCERRADA("Encerrada"),

        /** Série cancelada antes de sua conclusão prevista. */
        CANCELADA("Cancelada");

        /** Descrição legível do status para exibição na interface. */
        private final String descricao;

        /**
         * Construtor do enum com descrição legível.
         *
         * @param descricao texto amigável para exibição
         */
        Status(String descricao) { this.descricao = descricao; }

        /**
         * Retorna a descrição legível do status.
         *
         * @return descrição do status
         */
        @Override
        public String toString() { return descricao; }
    }

    /**
     * Retorna a situação atual de exibição do conteúdo.
     *
     * @return {@link Status} atual
     */
    Situacao.Status getSituacao();

    /**
     * Define a situação de exibição do conteúdo.
     *
     * @param situacao novo {@link Status}
     */
    void setSituacao(Situacao.Status situacao);
}
