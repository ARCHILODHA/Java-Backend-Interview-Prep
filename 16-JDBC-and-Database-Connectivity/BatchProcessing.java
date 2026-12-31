import java.sql.*;

public class BatchProcessing {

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

            ps.setString(1, "Riya");
            ps.setString(2, "riya@gmail.com");
            ps.setDouble(3, 35000);
            ps.addBatch();

            ps.setString(1, "Karan");
            ps.setString(2, "karan@gmail.com");
            ps.setDouble(3, 40000);
            ps.addBatch();

            int[] results = ps.executeBatch();

            System.out.println(
                    "Batch executed. Results: " + results.length
            );

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
