import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class solution3 {
    public static void main(String[] args) {

        ArrayList<String> words = new ArrayList<>(Arrays.asList(
                "level", "apple", "radar", "hello", "madam",
                "world", "civic", "java", "noon", "stream"
        ));

        System.out.println("Original Words: " + words);

        // Predicate: checks if a word is a palindrome
        Predicate<String> isPalindrome = word -> {
            String reversed = new StringBuilder(word).reverse().toString();
            return word.equalsIgnoreCase(reversed);
        };

        // Filter palindromes
        List<String> palindromes = words.stream()
                .filter(isPalindrome)
                .collect(Collectors.toList());

        System.out.println("Palindrome Words: " + palindromes);
    }
}
