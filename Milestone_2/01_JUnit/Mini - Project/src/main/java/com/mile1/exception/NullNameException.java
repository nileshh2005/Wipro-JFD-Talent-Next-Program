package com.mile1.exception;

/**
 * Custom unchecked exception thrown when a Student's name is null.
 * TC5: validate() must throw this when student.getName() returns null.
 */
public class NullNameException extends RuntimeException {

    public NullNameException() {
        super("Student name cannot be null.");
    }

    public NullNameException(String message) {
        super(message);
    }
}
