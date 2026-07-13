import java.util.ArrayList;
import java.util.stream.Collectors;

// Employee class
class Employee {
    int empNo;
    String name;
    int age;
    String location;

    public Employee(int empNo, String name, int age, String location) {
        this.empNo = empNo;
        this.name = name;
        this.age = age;
        this.location = location;
    }

    @Override
    public String toString() {
        return "Employee{empNo=" + empNo + ", name='" + name + "', age=" + age + ", location='" + location + "'}";
    }
}

public class solution2 {
    public static void main(String[] args) {

        // Add five Employee objects into an ArrayList
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice",   30, "Pune"));
        employees.add(new Employee(102, "Bob",     25, "Mumbai"));
        employees.add(new Employee(103, "Charlie", 35, "Pune"));
        employees.add(new Employee(104, "Diana",   28, "Delhi"));
        employees.add(new Employee(105, "Edward",  32, "Pune"));

        System.out.println("All Employees:");
        employees.forEach(System.out::println);

        // Filter employees whose location is Pune, collect into new ArrayList
        ArrayList<Employee> puneEmployees = employees.stream()
                .filter(emp -> emp.location.equals("Pune"))
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println("\nEmployees from Pune:");
        puneEmployees.forEach(System.out::println);
    }
}
