import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReadData {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        String query = "SELECT * FROM employees";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Salary: " + rs.getDouble("salary"));

                System.out.println("----------------");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
