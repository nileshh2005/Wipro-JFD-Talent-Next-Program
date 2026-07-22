import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class DisplayEmpSalary {
    public static void main(String[] args) {

        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Load Oracle Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Establish Connection
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "system",
                    "password");

            // Create Statement
            stmt = con.createStatement();

            // Execute Query
            String query = "SELECT ename, job, sal, comm FROM emp WHERE sal > 1000 AND sal < 2000";
            rs = stmt.executeQuery(query);

            System.out.println("ENAME\tJOB\tSAL\tCOMM");

            while (rs.next()) {
                System.out.println(
                        rs.getString("ename") + "\t" +
                        rs.getString("job") + "\t" +
                        rs.getDouble("sal") + "\t" +
                        rs.getString("comm"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}