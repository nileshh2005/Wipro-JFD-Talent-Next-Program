// Custom class with a static method digitCount
class NumberUtil {
    public static int digitCount(int n) {
        // Handle negative numbers
        n = Math.abs(n);
        if (n == 0)
            return 1;
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }
}

// Custom Functional Interface
@FunctionalInterface
interface DigitCounter {
    int count(int n);
}

public class solution2 {
    public static void main(String[] args) {

        // Static Method Reference: NumberUtil::digitCount
        DigitCounter dc = NumberUtil::digitCount;

        // Invoke to get digit count results
        int[] numbers = {0, 5, 42, 100, 9999, -786, 1234567};

        System.out.println("Digit Count Results using Static Method Reference:");
        System.out.println("---------------------------------------------------");
        for (int n : numbers) {
            System.out.println("digitCount(" + n + ") = " + dc.count(n));
        }
    }
}
