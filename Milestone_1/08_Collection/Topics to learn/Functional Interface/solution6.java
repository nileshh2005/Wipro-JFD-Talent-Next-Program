import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;

public class solution6 {
    public static void main(String[] args) {

        ArrayList<String> words = new ArrayList<>(Arrays.asList(
                "Apple", "Banana", "Cherry", "Dragon", "Elephant",
                "Forest", "Galaxy", "Horizon", "Island", "Journey"
        ));

        System.out.println("Original ArrayList: " + words);

        // Consumer: reverses each word and updates it in the ArrayList
        Consumer<ArrayList<String>> reverseWords = list -> {
            list.replaceAll(word -> new StringBuilder(word).reverse().toString());
        };

        reverseWords.accept(words);

        System.out.println("Updated ArrayList (Reversed Words): " + words);
    }
}
