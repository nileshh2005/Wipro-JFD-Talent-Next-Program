import java.util.ArrayList;

public class solution3 {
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

        System.out.println("ArrayList: " + al);
        System.out.println("\nStrings with Odd Length:");

        // Lambda expression to print strings whose length is odd
        al.forEach(word -> {
            if (word.length() % 2 != 0) {
                System.out.println(word + " (length = " + word.length() + ")");
            }
        });
    }
}
