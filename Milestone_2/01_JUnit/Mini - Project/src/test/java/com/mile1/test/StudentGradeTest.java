package com.mile1.test;

import com.mile1.exception.NullMarksArrayException;
import com.mile1.exception.NullNameException;
import com.mile1.exception.NullStudentException;
import com.mile1.model.GradeCalculator;
import com.mile1.model.Student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test suite for the Student Grade Calculation system.
 *
 * Test cases covered:
 *
 *  GRADE CALCULATION FOR VALID OBJECTS
 *  ─────────────────────────────────────
 *  TC1 – calculateGrade() returns "A" for average >= 90
 *  TC2 – calculateGrade() returns "D" for average in [50, 59]
 *  TC3 – calculateGrade() returns "F" for average < 50
 *
 *  THROW ERROR MESSAGE FOR INVALID OBJECTS
 *  ──────────────────────────────────────────
 *  TC4 – validate() throws NullStudentException when student is null
 *  TC5 – validate() throws NullNameException when name is null
 *  TC6 – validate() throws NullMarksArrayException when marks array is null
 *
 *  COUNTING THE NULLS
 *  ────────────────────
 *  TC7 – findNumberOfNullName() returns correct count
 *  TC8 – findNumberOfNullObjects() returns correct count
 *  TC9 – findNumberOfNullMarks() returns correct count
 */
public class StudentGradeTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    // =========================================================================
    // GRADE CALCULATION FOR VALID OBJECTS
    // =========================================================================

    /**
     * TC1 – Check for A grade computation.
     * Average of {95, 92, 90} = 92.33 → "A"
     */
    @Test
    @DisplayName("TC1: Valid student with average >= 90 should receive grade A")
    void testCalculateGrade_AGrade() {
        Student student = new Student("Alice", new int[]{95, 92, 90});
        String grade = calculator.calculateGrade(student);
        assertEquals("A", grade, "Expected grade A for average >= 90");
    }

    /**
     * TC2 – Check for D grade computation.
     * Average of {55, 52, 58} = 55.0 → "D"
     */
    @Test
    @DisplayName("TC2: Valid student with average in [50, 59] should receive grade D")
    void testCalculateGrade_DGrade() {
        Student student = new Student("Bob", new int[]{55, 52, 58});
        String grade = calculator.calculateGrade(student);
        assertEquals("D", grade, "Expected grade D for average in range [50, 59]");
    }

    /**
     * TC3 – Check for F grade computation.
     * Average of {30, 40, 35} = 35.0 → "F"
     */
    @Test
    @DisplayName("TC3: Valid student with average < 50 should receive grade F")
    void testCalculateGrade_FGrade() {
        Student student = new Student("Charlie", new int[]{30, 40, 35});
        String grade = calculator.calculateGrade(student);
        assertEquals("F", grade, "Expected grade F for average < 50");
    }

    // =========================================================================
    // THROW ERROR MESSAGE FOR INVALID OBJECTS
    // =========================================================================

    /**
     * TC4 – If the Object is null, validate() must throw NullStudentException.
     */
    @Test
    @DisplayName("TC4: validate() should throw NullStudentException when student is null")
    void testValidate_NullStudent_ThrowsNullStudentException() {
        assertThrows(
            NullStudentException.class,
            () -> calculator.validate(null),
            "Expected NullStudentException when student object is null"
        );
    }

    /**
     * TC5 – If the Name is null, validate() must throw NullNameException.
     */
    @Test
    @DisplayName("TC5: validate() should throw NullNameException when student name is null")
    void testValidate_NullName_ThrowsNullNameException() {
        Student student = new Student(null, new int[]{80, 85, 90});
        assertThrows(
            NullNameException.class,
            () -> calculator.validate(student),
            "Expected NullNameException when student name is null"
        );
    }

    /**
     * TC6 – If the Marks array is null, validate() must throw NullMarksArrayException.
     */
    @Test
    @DisplayName("TC6: validate() should throw NullMarksArrayException when marks array is null")
    void testValidate_NullMarksArray_ThrowsNullMarksArrayException() {
        Student student = new Student("Dave", null);
        assertThrows(
            NullMarksArrayException.class,
            () -> calculator.validate(student),
            "Expected NullMarksArrayException when marks array is null"
        );
    }

    // =========================================================================
    // COUNTING THE NULLS
    // =========================================================================

    /**
     * TC7 – Test findNumberOfNullName().
     *
     * Array contains 5 students:
     *   - 2 students with null name
     *   - 1 null Student object (should NOT be counted as null name)
     *   - 2 valid students
     * Expected result: 2
     */
    @Test
    @DisplayName("TC7: findNumberOfNullName() should correctly count students with null name")
    void testFindNumberOfNullName() {
        Student s1 = new Student(null, new int[]{70, 80});       // null name → counted
        Student s2 = new Student("Eve", new int[]{85, 90});      // valid
        Student s3 = new Student(null, new int[]{60, 65});       // null name → counted
        Student s4 = null;                                         // null object → NOT counted
        Student s5 = new Student("Frank", new int[]{75, 80});    // valid

        Student[] students = {s1, s2, s3, s4, s5};

        int result = calculator.findNumberOfNullName(students);
        assertEquals(2, result, "Expected 2 students with null name");
    }

    /**
     * TC8 – Test findNumberOfNullObjects().
     *
     * Array contains 5 elements, 3 of which are null Student references.
     * Expected result: 3
     */
    @Test
    @DisplayName("TC8: findNumberOfNullObjects() should correctly count null Student references")
    void testFindNumberOfNullObjects() {
        Student s1 = new Student("Grace", new int[]{88, 92});   // valid
        Student s2 = null;                                        // null → counted
        Student s3 = null;                                        // null → counted
        Student s4 = new Student("Hank", new int[]{70, 75});    // valid
        Student s5 = null;                                        // null → counted

        Student[] students = {s1, s2, s3, s4, s5};

        int result = calculator.findNumberOfNullObjects(students);
        assertEquals(3, result, "Expected 3 null Student objects in the array");
    }

    /**
     * TC9 – Test findNumberOfNullMarks().
     *
     * Array contains 5 students:
     *   - 2 students with null marks array
     *   - 1 null Student object (should NOT be counted)
     *   - 2 valid students
     * Expected result: 2
     */
    @Test
    @DisplayName("TC9: findNumberOfNullMarks() should correctly count students with null marks array")
    void testFindNumberOfNullMarks() {
        Student s1 = new Student("Ivy", null);                   // null marks → counted
        Student s2 = new Student("Jack", new int[]{60, 70});    // valid
        Student s3 = null;                                        // null object → NOT counted
        Student s4 = new Student("Karen", null);                 // null marks → counted
        Student s5 = new Student("Leo", new int[]{80, 85});     // valid

        Student[] students = {s1, s2, s3, s4, s5};

        int result = calculator.findNumberOfNullMarks(students);
        assertEquals(2, result, "Expected 2 students with null marks array");
    }
}
