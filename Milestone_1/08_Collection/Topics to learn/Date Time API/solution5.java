import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class solution5 {
    public static void main(String[] args) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Current time
        LocalTime currentTime = LocalTime.now();

        // Time after 25 minutes
        LocalTime timeAfter25Min = currentTime.plusMinutes(25);

        System.out.println("Current Time           : " + currentTime.format(formatter));
        System.out.println("Time after 25 Minutes  : " + timeAfter25Min.format(formatter));
    }
}
