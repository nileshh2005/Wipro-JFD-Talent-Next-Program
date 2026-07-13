import java.util.ArrayList;
import java.util.function.Supplier;

public class solution8 {
    public static void main(String[] args) {

        // Supplier: generates and returns an ArrayList of first 10 prime numbers
        Supplier<ArrayList<Integer>> primeSupplier = () -> {
            ArrayList<Integer> primes = new ArrayList<>();
            int num = 2;

            while (primes.size() < 10) {
                boolean isPrime = true;
                for (int i = 2; i <= Math.sqrt(num); i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    primes.add(num);
                }
                num++;
            }
            return primes;
        };

        // Invoke Supplier to get the list
        ArrayList<Integer> first10Primes = primeSupplier.get();

        System.out.println("First 10 Prime Numbers (using Supplier):");
        System.out.println(first10Primes);
    }
}
