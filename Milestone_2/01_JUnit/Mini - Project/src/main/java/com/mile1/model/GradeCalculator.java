package com.mile1.model;

import com.mile1.exception.NullMarksArrayException;
import com.mile1.exception.NullNameException;
import com.mile1.exception.NullStudentException;

/**
 * Service class that handles grade calculation, input validation,
 * and counting null values within a Student array.
 *
 * Grade Scale:
 *   A  –  average >= 90
 *   B  –  average >= 70 and < 90
 *   C  –  average >= 60 and < 70
 *   D  –  average >= 50 and < 60
 *   F  –  average < 50
 */
public class GradeCalculator {

    // -------------------------------------------------------------------------
    // Grade Calculation
    // -------------------------------------------------------------------------

    /**
     * Calculates and returns the letter grade for a given Student.
     * Calls {@link #validate(Student)} before computing, so invalid
     * students will result in an appropriate exception being thrown.
     *
     * @param student the Student whose grade is to be calculated
     * @return letter grade: "A", "B", "C", "D", or "F"
     */
    public String calculateGrade(Student student) {
        validate(student);

        int[] marks = student.getMarks();
        double total = 0;
        for (int mark : marks) {
            total += mark;
        }
        double average = total / marks.length;

        if (average >= 90) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    // -------------------------------------------------------------------------
    // Validation
    // -------------------------------------------------------------------------

    /**
     * Validates a Student object by checking for null at each level.
     *
     * @param student the Student to validate
     * @throws NullStudentException    if student itself is null
     * @throws NullNameException       if student's name is null
     * @throws NullMarksArrayException if student's marks array is null
     */
    public void validate(Student student) {
        if (student == null) {
            throw new NullStudentException();
        }
        if (student.getName() == null) {
            throw new NullNameException();
        }
        if (student.getMarks() == null) {
            throw new NullMarksArrayException();
        }
    }

    // -------------------------------------------------------------------------
    // Null Counting Utilities
    // -------------------------------------------------------------------------

    /**
     * Counts the number of Student objects in the array whose name is null.
     * Null Student objects in the array are skipped (not counted).
     *
     * @param students array of Student objects (may contain nulls)
     * @return count of students with a null name
     */
    public int findNumberOfNullName(Student[] students) {
        int count = 0;
        for (Student s : students) {
            if (s != null && s.getName() == null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of null Student references in the array.
     *
     * @param students array of Student objects (may contain nulls)
     * @return count of null Student references
     */
    public int findNumberOfNullObjects(Student[] students) {
        int count = 0;
        for (Student s : students) {
            if (s == null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts the number of Student objects in the array whose marks array is null.
     * Null Student objects in the array are skipped (not counted).
     *
     * @param students array of Student objects (may contain nulls)
     * @return count of students with a null marks array
     */
    public int findNumberOfNullMarks(Student[] students) {
        int count = 0;
        for (Student s : students) {
            if (s != null && s.getMarks() == null) {
                count++;
            }
        }
        return count;
    }
}
