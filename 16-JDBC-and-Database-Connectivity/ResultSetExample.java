import java.sql.*;

public class ResultSetExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        String query = "SELECT * FROM employees";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            Statement st = con.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY
            );

            ResultSet rs = st.executeQuery(query)
        ) {

            rs.last();

            System.out.println("Total rows: " + rs.getRow());

            rs.beforeFirst();

            while (rs.next()) {
                System.out.println(rs.getString("name"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
