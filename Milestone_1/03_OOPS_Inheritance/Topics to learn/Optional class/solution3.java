/*Given an Employee object which may be initialized to null, 
use Optional class to check if it is null and to throw an user defined exception InvalidEmployeeException.*/


import java.util.Optional;

class InvalidEmployeeException extends Exception {
    public InvalidEmployeeException(String message) {
        super(message);
    }
}

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }
}

public class solution3 {
    public static void main(String[] args) {
        Employee emp = null;

        try {
            emp = Optional.ofNullable(emp)
                    .orElseThrow(() -> new InvalidEmployeeException("Invalid Employee"));

            System.out.println(emp.name);
        } catch (InvalidEmployeeException e) {
            System.out.println(e.getMessage());
        }
    }
}