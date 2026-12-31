import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertData {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        String query =
                "INSERT INTO employees (name, email, salary) VALUES (?, ?, ?)";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, "Neha");
            ps.setString(2, "neha@gmail.com");
            ps.setDouble(3, 50000);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record inserted.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
