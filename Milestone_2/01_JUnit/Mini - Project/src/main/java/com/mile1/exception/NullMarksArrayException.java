package com.mile1.exception;

/**
 * Custom unchecked exception thrown when a Student's marks array is null.
 * TC6: validate() must throw this when student.getMarks() returns null.
 */
public class NullMarksArrayException extends RuntimeException {

    public NullMarksArrayException() {
        super("Student marks array cannot be null.");
    }

    public NullMarksArrayException(String message) {
        super(message);
    }
}
