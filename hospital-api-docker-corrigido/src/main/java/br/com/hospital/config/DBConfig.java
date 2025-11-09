package br.com.hospital.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfig {

    // Configuração para Oracle DB (Valores default para teste local)
    // ATENÇÃO: Estes valores serão usados se as variáveis de ambiente não forem definidas.
    // Para produção (Render), use as variáveis de ambiente.
    private static final String DEFAULT_DB_URL = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl";
    private static final String DEFAULT_DB_USER = "rm562917";
    private static final String DEFAULT_DB_PASSWORD = "180906";

    public static Connection getConnection() throws SQLException {
        // Carrega o driver Oracle
        try {
            // A classe do driver pode variar (ex: oracle.jdbc.OracleDriver)
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do Oracle não encontrado. Certifique-se de que o JAR (ojdbcX.jar) está instalado no seu repositório Maven local e a dependência está no pom.xml.", e);
        }

        // Tenta ler as variáveis de ambiente, usando os defaults se não existirem
        String dbUrl = System.getenv("DB_URL") != null ? System.getenv("DB_URL") : DEFAULT_DB_URL;
        String dbUser = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : DEFAULT_DB_USER;
        String dbPassword = System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : DEFAULT_DB_PASSWORD;

        // Tenta estabelecer a conexão
        return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
    }
}
