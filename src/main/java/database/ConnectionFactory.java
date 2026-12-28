package database;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnectionFactory {

    public static Connection getConnection() {
        try (InputStream arquivo = ConnectionFactory.class.getClassLoader().getResourceAsStream("db.properties")) {
            Properties props = new Properties();
            props.load(arquivo); // carrega as 3 linhas do arquivo

            return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
            );
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar com o banco de dados.", e);
        }
    }
}
