import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.TemporalAdjusters;

public class solution2 {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        System.out.println("Today's Date : " + today);

        // First day of next month
        LocalDate firstDayNextMonth = today.with(TemporalAdjusters.firstDayOfNextMonth());

        // First Sunday of next month
        LocalDate firstSunday = firstDayNextMonth.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        // Second Sunday = first Sunday + 7 days
        LocalDate secondSunday = firstSunday.plusDays(7);

        System.out.println("Next Month         : " + firstDayNextMonth.getMonth());
        System.out.println("First Sunday       : " + firstSunday);
        System.out.println("Second Sunday      : " + secondSunday);
    }
}
