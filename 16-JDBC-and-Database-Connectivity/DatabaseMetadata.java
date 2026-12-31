import java.sql.*;

public class DatabaseMetadata {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            )
        ) {

            DatabaseMetaData meta = con.getMetaData();

            System.out.println(
                    "Database: " + meta.getDatabaseProductName()
            );

            System.out.println(
                    "Version: " + meta.getDatabaseProductVersion()
            );

            System.out.println(
                    "Driver: " + meta.getDriverName()
            );

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
