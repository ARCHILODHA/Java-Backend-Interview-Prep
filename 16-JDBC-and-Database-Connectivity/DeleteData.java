import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteData {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        String query = "DELETE FROM employees WHERE id = ?";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, 3);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record deleted.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
