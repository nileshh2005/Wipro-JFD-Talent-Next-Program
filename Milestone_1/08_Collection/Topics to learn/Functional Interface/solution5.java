import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class solution5 {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(
                4, 7, 16, 18, 25, 36, 11, 49, 3, 64
        ));

        System.out.println("ArrayList: " + numbers);

        // Predicate: checks if a number is a perfect square
        Predicate<Integer> isPerfectSquare = n -> {
            if (n < 0) return false;
            int sqrt = (int) Math.sqrt(n);
            return sqrt * sqrt == n;
        };

        List<Integer> perfectSquares = numbers.stream()
                .filter(isPerfectSquare)
                .collect(Collectors.toList());

        System.out.println("Perfect Square Numbers: " + perfectSquares);
    }
}
