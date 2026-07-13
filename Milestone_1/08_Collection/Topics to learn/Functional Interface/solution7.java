import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;

public class solution7 {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(
                2, 5, 8, 13, 20, 7, 14, 3, 11, 16
        ));

        System.out.println("ArrayList: " + numbers);
        System.out.println();

        // Consumer: prints the number and whether it is odd or even
        Consumer<Integer> printOddOrEven = n ->
                System.out.println(n + " " + (n % 2 == 0 ? "even" : "odd"));

        // Consumer: prints a label before each number (andThen chaining)
        Consumer<Integer> printLabel = n ->
                System.out.print("Number: ");

        // Using andThen() to chain two Consumers
        Consumer<Integer> combined = printLabel.andThen(printOddOrEven);

        System.out.println("Number   Type");
        System.out.println("-------------");
        numbers.forEach(combined);
    }
}
