package main.java.connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {
    private static final String url = "jdbc:mysql://localhost:3306/extra?useSSL=false&serverTimezone=UTC";
    private static final String user = "root";
    private static final String pwd = "";

    public static Connection getConnexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL introuvable : " + e.getMessage(), e);
        }
        return DriverManager.getConnection(url, user, pwd);
    }
}