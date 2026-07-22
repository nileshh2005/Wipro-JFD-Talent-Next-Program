import java.sql.*;

public class EmployeeNetSalary {

    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "system";

        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        CallableStatement cstmt = null;

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(url, user, password);

            stmt = con.createStatement();

            rs = stmt.executeQuery("SELECT EMPNO, ENAME FROM EMP");

            System.out.println("--------------------------------------------");
            System.out.println("Emp No\tEmployee Name\tNet Salary");
            System.out.println("--------------------------------------------");

            while (rs.next()) {

                int empno = rs.getInt("EMPNO");
                String ename = rs.getString("ENAME");

                cstmt = con.prepareCall("{call CALCULATE_NETSAL(?,?)}");

                cstmt.setInt(1, empno);

                cstmt.registerOutParameter(2, Types.NUMERIC);

                cstmt.execute();

                double netSalary = cstmt.getDouble(2);

                System.out.println(empno + "\t" + ename + "\t\t" + netSalary);

                cstmt.close();
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}