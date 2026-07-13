import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Function;

public class solution2 {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(
                10, 25, 3, 47, 8, 16, 99, 34, 52, 6
        ));

        System.out.println("ArrayList: " + numbers);

        // Function: List<Integer> -> Integer (sum)
        Function<ArrayList<Integer>, Integer> sumFunction = list -> {
            int sum = 0;
            for (int n : list) {
                sum += n;
            }
            return sum;
        };

        int totalSum = sumFunction.apply(numbers);
        System.out.println("Sum of all elements: " + totalSum);
    }
}
