import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class solution6 {
    public static void main(String[] args) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Current time
        LocalTime currentTime = LocalTime.now();

        // Time before 5 hours and 30 minutes
        LocalTime timeBefore = currentTime.minusHours(5).minusMinutes(30);

        System.out.println("Current Time                        : " + currentTime.format(formatter));
        System.out.println("Time before 5 hours and 30 minutes  : " + timeBefore.format(formatter));
    }
}
