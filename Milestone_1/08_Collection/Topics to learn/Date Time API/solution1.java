import java.time.LocalDate;

public class solution1 {
    public static void main(String[] args) {

        // Today's date
        LocalDate today = LocalDate.now();

        // Date after 10 days
        LocalDate afterTenDays = today.plusDays(10);

        System.out.println("Today's Date       : " + today);
        System.out.println("Date after 10 Days : " + afterTenDays);
    }
}
