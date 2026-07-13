import java.time.LocalDate;
import java.time.Year;

public class solution4 {
    public static void main(String[] args) {

        // Get the current year
        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();

        // Check if the current year is a leap year
        boolean isLeap = Year.of(currentYear).isLeap();

        System.out.println("Current Year : " + currentYear);
        if (isLeap) {
            System.out.println(currentYear + " is a Leap Year.");
        } else {
            System.out.println(currentYear + " is NOT a Leap Year.");
        }
    }
}
