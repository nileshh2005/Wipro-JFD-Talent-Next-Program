package com.wipro.jdbc;

/**
 * UserBean.java
 * JavaBean (POJO) representing a row in the UserDetails table.
 * Used by Scenarios 7, 8, 9, 10, 11.
 */
public class UserBean {

    // Private instance variables matching table columns
    private String id;
    private String password;
    private String name;
    private int    incorrectAttempts;
    private int    lockStatus;
    private String userType;

    // ----------------------------------------------------------------
    // No-arg constructor
    // ----------------------------------------------------------------
    public UserBean() {}

    // ----------------------------------------------------------------
    // Parameterised constructor
    // ----------------------------------------------------------------
    public UserBean(String id, String password, String name,
                    int incorrectAttempts, int lockStatus, String userType) {
        this.id                = id;
        this.password          = password;
        this.name              = name;
        this.incorrectAttempts = incorrectAttempts;
        this.lockStatus        = lockStatus;
        this.userType          = userType;
    }

    // ----------------------------------------------------------------
    // Getters
    // ----------------------------------------------------------------
    public String getId()               { return id; }
    public String getPassword()         { return password; }
    public String getName()             { return name; }
    public int    getIncorrectAttempts(){ return incorrectAttempts; }
    public int    getLockStatus()       { return lockStatus; }
    public String getUserType()         { return userType; }

    // ----------------------------------------------------------------
    // Setters
    // ----------------------------------------------------------------
    public void setId(String id)                        { this.id = id; }
    public void setPassword(String password)            { this.password = password; }
    public void setName(String name)                    { this.name = name; }
    public void setIncorrectAttempts(int incorrectAttempts){ this.incorrectAttempts = incorrectAttempts; }
    public void setLockStatus(int lockStatus)           { this.lockStatus = lockStatus; }
    public void setUserType(String userType)            { this.userType = userType; }

    // ----------------------------------------------------------------
    // toString – useful for printing in Scenarios 9, 10, 11
    // ----------------------------------------------------------------
    @Override
    public String toString() {
        return "UserBean [id=" + id +
               ", password=" + password +
               ", name=" + name +
               ", incorrectAttempts=" + incorrectAttempts +
               ", lockStatus=" + lockStatus +
               ", userType=" + userType + "]";
    }
}
