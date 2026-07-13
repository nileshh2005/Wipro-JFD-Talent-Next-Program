import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class solution1 {
    public static void main(String[] args) {

        // Original ArrayList with mixed numbers
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(
                -12, 7, -4, 15, -9, -6, 22, -18, 3, -2, 10, -14, -7, 8, -20
        ));

        System.out.println("Original ArrayList: " + al);

        // Filter: negative even numbers, collect into new ArrayList
        ArrayList<Integer> negativeEvens = al.stream()
                .filter(n -> n < 0 && n % 2 == 0)
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println("\nNegative Even Numbers: " + negativeEvens);
    }
}
