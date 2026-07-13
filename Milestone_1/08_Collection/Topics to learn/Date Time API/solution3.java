import java.time.LocalDate;
import java.time.Period;

public class solution3 {
    public static void main(String[] args) {

        // Date of joining Wipro (change this to your actual joining date)
        LocalDate joiningDate = LocalDate.of(2023, 7, 10);

        // Today's date
        LocalDate today = LocalDate.now();

        // Calculate experience using Period
        Period experience = Period.between(joiningDate, today);

        System.out.println("Wipro Joining Date : " + joiningDate);
        System.out.println("Today's Date       : " + today);
        System.out.println("\n--- Experience in Wipro ---");
        System.out.println("Years  : " + experience.getYears());
        System.out.println("Months : " + experience.getMonths());
        System.out.println("Days   : " + experience.getDays());
        System.out.printf("Total Experience   : %d year(s), %d month(s), %d day(s)%n",
                experience.getYears(), experience.getMonths(), experience.getDays());
    }
}
