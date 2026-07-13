import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Employee class with private variables, getters, setters, and constructor
class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId()          { return id; }
    public String getName()     { return name; }
    public double getSalary()   { return salary; }

    public void setId(int id)           { this.id = id; }
    public void setName(String name)    { this.name = name; }
    public void setSalary(double salary){ this.salary = salary; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class solution4 {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice",   12000));
        employees.add(new Employee(102, "Bob",      8500));
        employees.add(new Employee(103, "Charlie", 15000));
        employees.add(new Employee(104, "Diana",    9200));
        employees.add(new Employee(105, "Edward",   7800));
        employees.add(new Employee(106, "Fiona",   11000));
        employees.add(new Employee(107, "George",   6500));

        System.out.println("All Employees:");
        employees.forEach(System.out::println);

        // Predicate: salary less than 10000
        Predicate<Employee> salaryBelow10k = emp -> emp.getSalary() < 10000;

        System.out.println("\nEmployees with salary less than 10000:");
        employees.stream()
                .filter(salaryBelow10k)
                .map(Employee::getName)
                .forEach(System.out::println);
    }
}
