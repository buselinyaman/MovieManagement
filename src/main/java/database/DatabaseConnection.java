package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/DB_NAME",
                "DB_USERNAME",
                "DB_PASSWORD"
        );
    }
}
