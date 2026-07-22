package com.wipro.jdbc;

/**
 * Scenario2.java
 *
 * Method: String getIncorrectAttempts(String userID)
 *   a) Obtain the Connection Object by calling getConnection().
 *   b) Retrieve IncorrectAttempts for the given userID.
 *        - If 0 → "No Incorrect Attempt"
 *        - If 1 → "One Time"
 *        - else  → "Incorrect Attempt Exceeded"
 *   c) main() calls getIncorrectAttempts() and prints the value.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Scenario2 {

    /**
     * Returns a human-readable message based on the IncorrectAttempts count.
     *
     * @param userID the user ID to look up
     * @return descriptive attempt status string
     */
    public String getIncorrectAttempts(String userID) {
        String result = null;
        String sql = "SELECT IncorrectAttempts FROM UserDetails WHERE UserID = ?";

        try {
            // a) Obtain Connection
            Connection con = DBConnection.getConnection();

            // b) Retrieve IncorrectAttempts value
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, userID);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int attempts = rs.getInt("IncorrectAttempts");

                if (attempts == 0) {
                    result = "No Incorrect Attempt";
                } else if (attempts == 1) {
                    result = "One Time";
                } else {
                    result = "Incorrect Attempt Exceeded";
                }
            }

            rs.close();
            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }

        return result;
    }

    // c) main method
    public static void main(String[] args) {
        Scenario2 obj = new Scenario2();

        System.out.println("=== Scenario 2: getIncorrectAttempts ===");
        System.out.println("AB1001 : " + obj.getIncorrectAttempts("AB1001"));
        System.out.println("TA1002 : " + obj.getIncorrectAttempts("TA1002"));
        System.out.println("RS1003 : " + obj.getIncorrectAttempts("RS1003"));
    }
}
