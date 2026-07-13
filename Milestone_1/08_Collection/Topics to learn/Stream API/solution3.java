import java.util.ArrayList;

// Student class
class Student {
    int rollNo;
    String name;
    int mark;

    public Student(int rollNo, String name, int mark) {
        this.rollNo = rollNo;
        this.name = name;
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Student{rollNo=" + rollNo + ", name='" + name + "', mark=" + mark + "}";
    }
}

public class solution3 {
    public static void main(String[] args) {

        // Add five Student objects into an ArrayList
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(1, "Alice",   72));
        students.add(new Student(2, "Bob",     45));
        students.add(new Student(3, "Charlie", 58));
        students.add(new Student(4, "Diana",   38));
        students.add(new Student(5, "Edward",  91));

        System.out.println("All Students:");
        students.forEach(System.out::println);

        // Filter students who scored >= 50, count them
        long clearedCount = students.stream()
                .filter(s -> s.mark >= 50)
                .count();

        System.out.println("\nMinimum passing mark: 50");
        System.out.println("Number of students who cleared the test: " + clearedCount);
    }
}
