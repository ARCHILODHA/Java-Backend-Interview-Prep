import java.sql.*;

public class PreparedStatementExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        String query =
                "SELECT * FROM employees WHERE salary > ?";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setDouble(1, 40000);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    System.out.println(
                            rs.getString("name") + " - " +
                            rs.getDouble("salary")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
