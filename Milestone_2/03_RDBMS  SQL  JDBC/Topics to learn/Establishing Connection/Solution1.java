import java.sql.Connection;
import java.sql.DriverManager;

public class OracleConnection {
    public static void main(String[] args) {

        Connection con = null;

        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Database URL, Username and Password
            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String username = "system";
            String password = "password";

            // Establish Connection
            con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Established successfully");

        } catch (Exception e) {
            System.out.println("Connection could not be established");
            System.out.println("Exception: " + e.getMessage());
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}