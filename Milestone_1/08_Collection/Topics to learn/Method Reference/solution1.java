// Custom class with instance method factorial
class MathHelper {
    public int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}

// Custom Functional Interface
@FunctionalInterface
interface FactorialFunction {
    int compute(int n);
}

public class solution1 {
    public static void main(String[] args) {

        MathHelper obj = new MathHelper();

        // Instance Method Reference: obj::factorial
        FactorialFunction ff = obj::factorial;

        // Invoke to get factorial results
        int[] numbers = {0, 1, 2, 3, 4, 5, 6, 7, 10};

        System.out.println("Factorial Results using Method Reference:");
        System.out.println("------------------------------------------");
        for (int n : numbers) {
            System.out.println("factorial(" + n + ") = " + ff.compute(n));
        }
    }
}
