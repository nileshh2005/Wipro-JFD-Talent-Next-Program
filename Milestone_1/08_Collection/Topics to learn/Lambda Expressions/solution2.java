import java.util.ArrayList;

public class solution2 {
    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<>();

        // Add 10 different words
        al.add("Apple");
        al.add("Banana");
        al.add("Cherry");
        al.add("Dragon");
        al.add("Elephant");
        al.add("Forest");
        al.add("Galaxy");
        al.add("Horizon");
        al.add("Island");
        al.add("Journey");

        System.out.println("Original ArrayList: " + al);
        System.out.println("\nStrings in Reverse Order:");

        // Lambda expression to print all strings in reverse order
        for (int i = al.size() - 1; i >= 0; i--) {
            String word = al.get(i);
            // Lambda to print each word reversed
            Runnable r = () -> System.out.println(new StringBuilder(word).reverse().toString());
            r.run();
        }
    }
}
