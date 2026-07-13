// Custom class with parameterized constructor that checks Prime
class PrimeChecker {
    public PrimeChecker(int n) {
        boolean isPrime = false;

        if (n > 1) {
            isPrime = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime)
            System.out.println(n + " --> Prime");
        else
            System.out.println(n + " --> Not Prime");
    }
}

// Custom Functional Interface for Constructor Reference
@FunctionalInterface
interface PrimeFactory {
    PrimeChecker create(int n);
}

public class solution3 {
    public static void main(String[] args) {

        // Constructor Reference: PrimeChecker::new
        PrimeFactory pf = PrimeChecker::new;

        // Invoke to check prime for various numbers
        int[] numbers = {1, 2, 3, 4, 7, 10, 13, 17, 20, 29, 50};

        System.out.println("Prime Check using Constructor Reference:");
        System.out.println("-----------------------------------------");
        for (int n : numbers) {
            pf.create(n);
        }
    }
}
