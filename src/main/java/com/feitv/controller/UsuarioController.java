package com.feitv.controller;

import com.feitv.model.Usuario;

import java.sql.SQLException;


public class UsuarioController {

    // Usuário logado acessível de qualquer lugar do sistema
    private static Usuario usuarioLogado = null;

    public static Usuario getUsuarioLogado() { return usuarioLogado; }
    public static void logout() { usuarioLogado = null; }

    /**
     * Realiza login. Retorna o Usuario se ok, null se credenciais erradas.
     */
    public Usuario login(String email, String senha) {
        if (email.isBlank() || senha.isBlank()) return null;
        try {
            usuarioLogado = Usuario.buscarPorLogin(email.trim(), senha);
            return usuarioLogado;
        } catch (SQLException e) {
            System.err.println("Erro no login: " + e.getMessage());
            return null;
        }
    }

    /**
     * Cadastra novo usuário. Retorna null se ok, ou mensagem de erro.
     */
    public String cadastrar(String nome, String email, String senha, String confirma) {
        if (nome.isBlank())             return "Nome é obrigatório.";
        if (!email.contains("@"))       return "E-mail inválido.";
        if (senha.length() < 4)         return "Senha deve ter pelo menos 4 caracteres.";
        if (!senha.equals(confirma))    return "Senhas não coincidem.";
        try {
            if (Usuario.emailExiste(email.trim())) return "E-mail já cadastrado.";
            Usuario u = new Usuario(0, nome.trim(), email.trim(), senha);
            return u.salvar() ? null : "Erro ao cadastrar.";
        } catch (SQLException e) {
            return "Erro no banco: " + e.getMessage();
        }
    }
}
