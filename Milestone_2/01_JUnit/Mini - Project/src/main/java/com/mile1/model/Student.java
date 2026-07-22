package com.mile1.model;

/**
 * POJO representing a Student with a name and an array of integer marks.
 */
public class Student {

    private String name;
    private int[] marks;

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    public Student() {
    }

    public Student(String name, int[] marks) {
        this.name  = name;
        this.marks = marks;
    }

    // -------------------------------------------------------------------------
    // Getters & Setters
    // -------------------------------------------------------------------------

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }

    // -------------------------------------------------------------------------
    // toString
    // -------------------------------------------------------------------------

    @Override
    public String toString() {
        return "Student{name='" + name + "'}";
    }
}
