package com.feitv.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utilitário de conexão com o banco de dados PostgreSQL.
 *
 * <p>Centraliza as configurações de acesso ao banco de dados da aplicação FEItv,
 * encapsulando URL, usuário e senha. Todos os DAOs obtêm conexões exclusivamente
 * por meio desta classe, garantindo um único ponto de configuração.</p>
 *
 * <p><strong>Atenção:</strong> As credenciais devem ser ajustadas conforme o ambiente
 * antes de executar a aplicação.</p>
 *
 * <p>Exemplo de uso:</p>
 * <pre>{@code
 * try (Connection con = ConexaoBanco.getConexao()) {
 *     PreparedStatement ps = con.prepareStatement("SELECT * FROM usuario");
 *     ResultSet rs = ps.executeQuery();
 * }
 * }</pre>
 *
 * @author Tiago Bernardo de Andrade
 * @version 1.0
 * @since 2025
 */
public class ConexaoBanco {

    /** URL de conexão JDBC com o banco PostgreSQL. */
    private static final String URL = "jdbc:postgresql://localhost:5432/feitv";

    /** Nome do usuário do banco de dados. */
    private static final String USUARIO = "postgres";

    /** Senha do usuário do banco de dados. */
    private static final String SENHA = "13alfa13";

    /**
     * Construtor privado — impede instanciação desta classe utilitária.
     */
    private ConexaoBanco() {}

    /**
     * Retorna uma nova conexão JDBC com o banco de dados PostgreSQL.
     *
     * <p>Cada chamada abre uma nova conexão. Recomenda-se utilizar
     * try-with-resources para garantir o fechamento automático da conexão.</p>
     *
     * @return uma {@link Connection} ativa com o banco de dados
     * @throws SQLException se não for possível estabelecer a conexão
     *                      (credenciais inválidas, banco indisponível, etc.)
     */
    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
