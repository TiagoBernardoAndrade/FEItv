package com.feitv.dao;

import com.feitv.model.Usuario;
import com.feitv.util.ConexaoBanco;

import java.sql.*;

/**
 * Implementação concreta de {@link UsuarioDAO} com acesso ao PostgreSQL via JDBC.
 *
 * <p>Centraliza todas as queries SQL relacionadas à entidade {@link Usuario},
 * utilizando {@code PreparedStatement} para prevenir SQL injection.</p>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 * @see UsuarioDAO
 * @see ConexaoBanco
 */
public class UsuarioDAOImpl implements UsuarioDAO {

    /** SQL para inserir um novo usuário. */
    private static final String SQL_INSERIR =
            "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";

    /** SQL para buscar usuário por e-mail e senha (autenticação). */
    private static final String SQL_BUSCAR_LOGIN =
            "SELECT * FROM usuario WHERE email = ? AND senha = ?";

    /** SQL para verificar se um e-mail já está cadastrado. */
    private static final String SQL_EMAIL_EXISTE =
            "SELECT COUNT(*) FROM usuario WHERE email = ?";

    /**
     * {@inheritDoc}
     *
     * <p>Usa {@link Statement#RETURN_GENERATED_KEYS} para capturar o id
     * gerado pelo banco e atribuí-lo ao objeto {@link Usuario}.</p>
     */
    @Override
    public boolean salvar(Usuario usuario) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_INSERIR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getSenha());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) usuario.setId(rs.getInt(1));
                return true;
            }
        }
        return false;
    }

    /** {@inheritDoc} */
    @Override
    public Usuario buscarPorLogin(String email, String senha) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_LOGIN)) {
            ps.setString(1, email);
            ps.setString(2, senha);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha")
                );
            }
        }
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public boolean emailExiste(String email) throws SQLException {
        try (Connection con = ConexaoBanco.getConexao();
             PreparedStatement ps = con.prepareStatement(SQL_EMAIL_EXISTE)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }
    }
}
