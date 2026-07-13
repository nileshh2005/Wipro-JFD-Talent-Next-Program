import java.util.ArrayList;
import java.util.Random;

public class solution1 {
    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();
        Random rand = new Random();

        // Add 25 random numbers (between 1 and 100)
        for (int i = 0; i < 25; i++) {
            al.add(rand.nextInt(100) + 1);
        }

        System.out.println("ArrayList: " + al);
        System.out.println("\nPrime numbers in the ArrayList:");

        // Lambda expression to print prime numbers
        al.forEach(num -> {
            if (num > 1) {
                boolean isPrime = true;
                for (int i = 2; i <= Math.sqrt(num); i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.print(num + " ");
                }
            }
        });

        System.out.println();
    }
}
