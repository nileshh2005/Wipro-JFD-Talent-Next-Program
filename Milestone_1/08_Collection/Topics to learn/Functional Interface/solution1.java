import java.util.ArrayList;
import java.util.function.Function;
import java.util.stream.Collectors;

// Employee class
class Employee {
    int id;
    String name;
    String location;
    double salary;

    public Employee(int id, String name, String location, double salary) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', location='" + location + "', salary=" + salary + "}";
    }
}

public class solution1 {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice",   "Pune",    55000));
        employees.add(new Employee(102, "Bob",     "Mumbai",  62000));
        employees.add(new Employee(103, "Charlie", "Delhi",   48000));
        employees.add(new Employee(104, "Diana",   "Chennai", 71000));
        employees.add(new Employee(105, "Edward",  "Pune",    59000));

        System.out.println("All Employees:");
        employees.forEach(System.out::println);

        // Function: Employee -> location (String)
        Function<Employee, String> getLocation = emp -> emp.location;

        // Extract locations into a new ArrayList
        ArrayList<String> locations = employees.stream()
                .map(getLocation)
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println("\nExtracted Locations: " + locations);
    }
}
