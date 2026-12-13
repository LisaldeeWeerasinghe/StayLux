
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/hotel_management";

    private static final String USER = "hotel_app";

    public static Connection getConnection()
            throws SQLException {

        String password = System.getenv("HOTEL_DB_PASSWORD");

        if (password == null) {
            throw new SQLException(
                "Database password is not configured!"
            );
        }

        return DriverManager.getConnection(
            URL, USER, password
        );
    }

    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            System.out.println(
                "Database Connected Successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                "Database Connection Failed!"
            );

            System.out.println(e.getMessage());
        }
    }
}
