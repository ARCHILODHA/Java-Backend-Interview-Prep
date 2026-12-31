import java.sql.*;

public class CallableStatementExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/java_jdbc_db";
        String username = "root";
        String password = "your_password";

        try (
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            CallableStatement cs =
                    con.prepareCall("{CALL getEmployees()}");

            ResultSet rs = cs.executeQuery()
        ) {

            while (rs.next()) {

                System.out.println(
                        rs.getString("name")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
