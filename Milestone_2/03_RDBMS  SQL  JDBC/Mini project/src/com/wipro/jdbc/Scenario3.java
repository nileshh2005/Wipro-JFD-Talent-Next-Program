package com.wipro.jdbc;

/**
 * Scenario3.java
 *
 * Method: String changeUserType(String userID)
 *   a) Obtain the Connection Object by calling getConnection().
 *   b) Update the UserType of the given userID to "Admin".
 *        - If rows updated > 0  → "Update Success"
 *        - else                 → "Update Failed"
 *   c) main() calls changeUserType() and prints the value.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Scenario3 {

    /**
     * Updates the UserType to "Admin" for the specified userID.
     *
     * @param userID the user ID whose UserType will be changed
     * @return "Update Success" if at least one row was updated, "Update Failed" otherwise
     */
    public String changeUserType(String userID) {
        String result;
        String sql = "UPDATE UserDetails SET UserType = 'Admin' WHERE UserID = ?";

        try {
            // a) Obtain Connection
            Connection con = DBConnection.getConnection();

            // b) Perform the update
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, userID);
            int rowsUpdated = pst.executeUpdate();

            // Commit changes
            con.commit();

            // More than one row updated → "Update Success"
            // (Note: per spec "more than one row" means rowsUpdated > 0 here,
            //  since we are updating by primary key. Adjust if bulk update intended.)
            if (rowsUpdated > 0) {
                result = "Update Success";
            } else {
                result = "Update Failed";
            }

            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
            result = "Update Failed";
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            result = "Update Failed";
        }

        return result;
    }

    // c) main method
    public static void main(String[] args) {
        Scenario3 obj = new Scenario3();

        System.out.println("=== Scenario 3: changeUserType ===");
        // Change TA1002 (Employee) to Admin
        System.out.println("Change UserType for TA1002 : " + obj.changeUserType("TA1002"));
        // Attempt with non-existent ID
        System.out.println("Change UserType for XXXX   : " + obj.changeUserType("XXXX"));
    }
}
