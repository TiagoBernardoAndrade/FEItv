package com.feitv.controller;

import com.feitv.dao.UsuarioDAO;
import com.feitv.dao.UsuarioDAOImpl;
import com.feitv.model.Usuario;

import java.sql.SQLException;

/**
 * Controller responsável pela lógica de negócio relacionada a {@link Usuario}.
 *
 * <p>Gerencia autenticação, cadastro e sessão do usuário logado.
 * O usuário autenticado é mantido em um campo estático ({@link #usuarioLogado})
 * e acessível globalmente via {@link #getUsuarioLogado()}, permitindo que outros
 * controllers identifiquem o contexto do usuário atual.</p>
 *
 * <p>Suporta injeção de dependência via construtor para facilitar testes unitários.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see UsuarioDAO
 * @see UsuarioDAOImpl
 */
public class UsuarioController {

    /** DAO utilizado para persistência de usuários. */
    private final UsuarioDAO usuarioDAO;

    /** Usuário atualmente autenticado no sistema. {@code null} se nenhum estiver logado. */
    private static Usuario usuarioLogado = null;

    /**
     * Construtor padrão — instancia o {@link UsuarioDAOImpl} como implementação.
     */
    public UsuarioController() {
        this.usuarioDAO = new UsuarioDAOImpl();
    }

    /**
     * Construtor com injeção de dependência.
     *
     * @param usuarioDAO implementação de {@link UsuarioDAO} a ser utilizada
     */
    public UsuarioController(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    /**
     * Retorna o usuário atualmente autenticado na sessão.
     *
     * @return {@link Usuario} logado, ou {@code null} se nenhum estiver autenticado
     */
    public static Usuario getUsuarioLogado() { return usuarioLogado; }

    /**
     * Encerra a sessão do usuário atual, limpando o estado de autenticação.
     */
    public static void logout() { usuarioLogado = null; }

    /**
     * Realiza o login do usuário com as credenciais informadas.
     *
     * <p>Em caso de sucesso, o usuário é armazenado em {@link #usuarioLogado}
     * e pode ser recuperado via {@link #getUsuarioLogado()}.</p>
     *
     * @param email e-mail do usuário
     * @param senha senha do usuário
     * @return o {@link Usuario} autenticado, ou {@code null} se as credenciais forem inválidas
     *         ou os campos estiverem em branco
     */
    public Usuario login(String email, String senha) {
        if (email.isBlank() || senha.isBlank()) return null;
        try {
            usuarioLogado = usuarioDAO.buscarPorLogin(email.trim(), senha);
            return usuarioLogado;
        } catch (SQLException e) {
            System.err.println("Erro no login: " + e.getMessage());
            return null;
        }
    }

    /**
     * Cadastra um novo usuário após validar os dados informados.
     *
     * <p>Validações realizadas:</p>
     * <ul>
     *   <li>Nome não pode ser vazio</li>
     *   <li>E-mail deve conter {@code @}</li>
     *   <li>Senha deve ter pelo menos 4 caracteres</li>
     *   <li>Confirmação de senha deve ser igual à senha</li>
     *   <li>E-mail não pode já estar cadastrado</li>
     * </ul>
     *
     * @param nome     nome completo do novo usuário
     * @param email    e-mail (deve ser único)
     * @param senha    senha de acesso
     * @param confirma confirmação da senha
     * @return {@code null} se o cadastro foi bem-sucedido; mensagem de erro caso contrário
     */
    public String cadastrar(String nome, String email, String senha, String confirma) {
        if (nome.isBlank())           return "Nome é obrigatório.";
        if (!email.contains("@"))     return "E-mail inválido.";
        if (senha.length() < 4)       return "Senha deve ter pelo menos 4 caracteres.";
        if (!senha.equals(confirma))  return "Senhas não coincidem.";
        try {
            if (usuarioDAO.emailExiste(email.trim())) return "E-mail já cadastrado.";
            Usuario u = new Usuario(0, nome.trim(), email.trim(), senha);
            return usuarioDAO.salvar(u) ? null : "Erro ao cadastrar.";
        } catch (SQLException e) {
            return "Erro no banco: " + e.getMessage();
        }
    }
}
