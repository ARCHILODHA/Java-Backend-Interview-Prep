import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateData {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        String query =
                "UPDATE employees SET salary = ? WHERE id = ?";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setDouble(1, 60000);
            ps.setInt(2, 1);

            int rows = ps.executeUpdate();

            System.out.println(rows + " record updated.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
