package Patrick.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/SRMS";
    private static final String USER = "root";
    private static final String PASSWORD = "10028Kim#";

    public static Connection getConnection() {

        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database connected successfully");

        } catch (ClassNotFoundException e) {

            System.out.println("JDBC Driver not found");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database connection failed");
            e.printStackTrace();
        }

        return conn;
    }

    // ENTRY POINT INSERTED HERE
    public static void main(String[] args) {

        Connection conn = getConnection();

        if (conn != null) {
            System.out.println("Connection SUCCESS");
        } else {
            System.out.println("Connection FAILED");
        }

    }
}
