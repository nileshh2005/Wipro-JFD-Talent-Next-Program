package com.wipro.jdbc;

/**
 * Scenario6.java
 *
 * Method: String changePassword(String password)
 *   a) Obtain the Connection Object by calling getConnection().
 *   b) Change the Password to the parameterised value for ALL records with UserType = "Admin".
 *        - On success → "Changed"
 *        - On failure → "0"
 *   c) main() calls changePassword() and prints the value.
 *   d) Verify change in SQL*Plus using: SELECT * FROM UserDetails WHERE UserType = 'Admin';
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Scenario6 {

    /**
     * Changes the Password for every record whose UserType is "Admin".
     *
     * @param password the new password to set
     * @return "Changed" on success, "0" on failure
     */
    public String changePassword(String password) {
        String result;
        String sql = "UPDATE UserDetails SET Password = ? WHERE UserType = 'Admin'";

        try {
            // a) Obtain Connection
            Connection con = DBConnection.getConnection();

            // b) Perform bulk update for all Admin users
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, password);
            int rowsUpdated = pst.executeUpdate();

            // Commit changes
            con.commit();

            // On success (even 0 rows – no Admin exists is still a valid execution)
            // The spec says "On success return 'Changed', On Failure return 0"
            result = "Changed";

            System.out.println("Rows updated : " + rowsUpdated);

            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
            result = "0";
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            result = "0";
        }

        return result;
    }

    // c) main method
    public static void main(String[] args) {
        Scenario6 obj = new Scenario6();

        System.out.println("=== Scenario 6: changePassword ===");
        System.out.println("Result : " + obj.changePassword("NewAdmin@123"));

        // d) Verify in SQL*Plus:
        //    SELECT * FROM UserDetails WHERE UserType = 'Admin';
        System.out.println("\n[Verify] Run in SQL*Plus: SELECT * FROM UserDetails WHERE UserType = 'Admin';");
    }
}
