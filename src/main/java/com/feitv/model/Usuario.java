package com.feitv.model;

/**
 * Representa um usuário cadastrado no sistema FEItv.
 *
 * <p>Contém os dados de identificação e autenticação do usuário.
 * Toda a lógica de persistência está em {@link com.feitv.dao.UsuarioDAOImpl}
 * e a lógica de negócio (validações, autenticação) está em
 * {@link com.feitv.controller.UsuarioController}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 */
public class Usuario {

    /** Identificador único do usuário no banco de dados. */
    private int id;

    /** Nome completo do usuário. */
    private String nome;

    /** Endereço de e-mail do usuário (único no sistema). */
    private String email;

    /** Senha de acesso do usuário. */
    private String senha;

    /**
     * Construtor padrão sem argumentos.
     */
    public Usuario() {}

    /**
     * Construtor completo para criação de um usuário com todos os atributos.
     *
     * @param id    identificador único
     * @param nome  nome completo
     * @param email e-mail (deve ser único no sistema)
     * @param senha senha de acesso
     */
    public Usuario(int id, String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    /**
     * Retorna o identificador único do usuário.
     *
     * @return id do usuário
     */
    public int getId() { return id; }

    /**
     * Define o identificador único do usuário.
     *
     * @param id novo id
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retorna o nome completo do usuário.
     *
     * @return nome do usuário
     */
    public String getNome() { return nome; }

    /**
     * Define o nome completo do usuário.
     *
     * @param nome novo nome
     */
    public void setNome(String nome) { this.nome = nome; }

    /**
     * Retorna o e-mail do usuário.
     *
     * @return e-mail
     */
    public String getEmail() { return email; }

    /**
     * Define o e-mail do usuário.
     *
     * @param email novo e-mail
     */
    public void setEmail(String email) { this.email = email; }

    /**
     * Retorna a senha do usuário.
     *
     * @return senha
     */
    public String getSenha() { return senha; }

    /**
     * Define a senha do usuário.
     *
     * @param senha nova senha
     */
    public void setSenha(String senha) { this.senha = senha; }

    /**
     * Retorna o nome do usuário como representação textual.
     *
     * @return nome do usuário
     */
    @Override
    public String toString() { return nome; }
}
