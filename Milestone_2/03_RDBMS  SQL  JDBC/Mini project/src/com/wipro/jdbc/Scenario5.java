package com.wipro.jdbc;

/**
 * Scenario5.java
 *
 * Method: String changeName(String id, String name)
 *   a) Obtain the Connection Object by calling getConnection().
 *   b) Update the Name for the given ID.
 *        - On success → "Success"
 *        - On fail    → "Failed"
 *   c) main() calls changeName() and prints the value.
 *   d) Verify change in SQL*Plus using: SELECT * FROM UserDetails WHERE UserID = '<id>';
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Scenario5 {

    /**
     * Changes the Name field for the specified UserID.
     *
     * @param id   the UserID whose name will be updated
     * @param name the new name to set
     * @return "Success" if the update affected at least one row, "Failed" otherwise
     */
    public String changeName(String id, String name) {
        String result;
        String sql = "UPDATE UserDetails SET Name = ? WHERE UserID = ?";

        try {
            // a) Obtain Connection
            Connection con = DBConnection.getConnection();

            // b) Perform the update
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, id);
            int rowsUpdated = pst.executeUpdate();

            // Commit changes
            con.commit();

            result = (rowsUpdated > 0) ? "Success" : "Failed";

            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
            result = "Failed";
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            result = "Failed";
        }

        return result;
    }

    // c) main method
    public static void main(String[] args) {
        Scenario5 obj = new Scenario5();

        System.out.println("=== Scenario 5: changeName ===");
        // Change name for RS1003
        System.out.println("Change name for RS1003 to 'Suresh' : " + obj.changeName("RS1003", "Suresh"));
        // Attempt with non-existent ID
        System.out.println("Change name for XXXX              : " + obj.changeName("XXXX", "Unknown"));

        // d) Verify in SQL*Plus:
        //    SELECT * FROM UserDetails WHERE UserID = 'RS1003';
        System.out.println("\n[Verify] Run in SQL*Plus: SELECT * FROM UserDetails WHERE UserID = 'RS1003';");
    }
}
