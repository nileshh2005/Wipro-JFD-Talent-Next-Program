// Functional Interface
@FunctionalInterface
interface WordCount {
    int count(String str);
}

public class solution4 {
    public static void main(String[] args) {

        // Implementing WordCount using Lambda expression
        WordCount wc = str -> {
            if (str == null || str.trim().isEmpty()) {
                return 0;
            }
            // Split by one or more whitespace characters and count parts
            String[] words = str.trim().split("\\s+");
            return words.length;
        };

        // Test strings
        String s1 = "Hello World";
        String s2 = "Lambda expressions are powerful in Java";
        String s3 = "Java is an object oriented programming language";
        String s4 = "One";
        String s5 = "";

        System.out.println("String: \"" + s1 + "\"  --> Word Count: " + wc.count(s1));
        System.out.println("String: \"" + s2 + "\"  --> Word Count: " + wc.count(s2));
        System.out.println("String: \"" + s3 + "\"  --> Word Count: " + wc.count(s3));
        System.out.println("String: \"" + s4 + "\"  --> Word Count: " + wc.count(s4));
        System.out.println("String: \"" + s5 + "\"  --> Word Count: " + wc.count(s5));
    }
}
