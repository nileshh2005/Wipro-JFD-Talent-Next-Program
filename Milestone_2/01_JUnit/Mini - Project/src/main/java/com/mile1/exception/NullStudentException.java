package com.mile1.exception;

/**
 * Custom unchecked exception thrown when a Student object is null.
 * TC4: validate() must throw this when the Student reference is null.
 */
public class NullStudentException extends RuntimeException {

    public NullStudentException() {
        super("Student object cannot be null.");
    }

    public NullStudentException(String message) {
        super(message);
    }
}
