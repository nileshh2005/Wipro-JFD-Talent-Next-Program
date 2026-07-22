package com.wipro.jdbc;

/**
 * Scenario1.java
 *
 * Method: String getUserType(String userID)
 *   a) Obtain the Connection Object by calling getConnection().
 *   b) Retrieve the UserType for the given userID and return it.
 *   c) main() calls getUserType() and prints the value.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Scenario1 {

    /**
     * Retrieves the UserType for the specified userID from the UserDetails table.
     *
     * @param userID the user ID to look up
     * @return the UserType string, or null if not found
     */
    public String getUserType(String userID) {
        String userType = null;
        String sql = "SELECT UserType FROM UserDetails WHERE UserID = ?";

        try {
            // a) Obtain Connection using getConnection()
            Connection con = DBConnection.getConnection();

            // b) Query for UserType
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, userID);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                userType = rs.getString("UserType");
            }

            rs.close();
            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }

        return userType;
    }

    // c) main method
    public static void main(String[] args) {
        Scenario1 obj = new Scenario1();

        // Test with each userID
        System.out.println("=== Scenario 1: getUserType ===");
        System.out.println("UserType for AB1001 : " + obj.getUserType("AB1001"));
        System.out.println("UserType for TA1002 : " + obj.getUserType("TA1002"));
        System.out.println("UserType for RS1003 : " + obj.getUserType("RS1003"));
    }
}
