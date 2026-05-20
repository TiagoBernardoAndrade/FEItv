package com.feitv.dao;

import com.feitv.model.Usuario;

import java.sql.SQLException;

/**
 * Interface DAO (Data Access Object) para operações de persistência de {@link Usuario}.
 *
 * <p>Define o contrato de acesso ao banco de dados para a entidade {@link Usuario},
 * cobrindo cadastro, autenticação e verificação de unicidade de e-mail.
 * A implementação concreta está em {@link UsuarioDAOImpl}.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see UsuarioDAOImpl
 */
public interface UsuarioDAO {

    /**
     * Persiste um novo usuário no banco de dados.
     *
     * <p>Após a inserção bem-sucedida, o id gerado pelo banco é atribuído
     * ao objeto {@link Usuario} via {@link Usuario#setId(int)}.</p>
     *
     * @param usuario objeto {@link Usuario} a ser salvo (id será preenchido após inserção)
     * @return {@code true} se inserido com sucesso; {@code false} caso contrário
     * @throws SQLException se ocorrer erro no banco (ex: e-mail duplicado)
     */
    boolean salvar(Usuario usuario) throws SQLException;

    /**
     * Busca um usuário pelas credenciais de login (e-mail e senha).
     *
     * @param email e-mail do usuário
     * @param senha senha do usuário
     * @return o {@link Usuario} encontrado, ou {@code null} se as credenciais forem inválidas
     * @throws SQLException se ocorrer erro no acesso ao banco de dados
     */
    Usuario buscarPorLogin(String email, String senha) throws SQLException;

    /**
     * Verifica se um e-mail já está cadastrado no sistema.
     *
     * @param email e-mail a verificar
     * @return {@code true} se o e-mail já existir; {@code false} caso contrário
     * @throws SQLException se ocorrer erro no acesso ao banco de dados
     */
    boolean emailExiste(String email) throws SQLException;
}
