import java.util.*;

class Card {
    private char symbol;
    private int number;

    public Card(char symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }

    public char getSymbol() {
        return symbol;
    }

    public int getNumber() {
        return number;
    }
}

public class Collect_Unique_Symbols_From_Set_of_Cards {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Stores first occurrence of each symbol in alphabetical order
        TreeMap<Character, Card> map = new TreeMap<>();

        int count = 0;

        while (map.size() < 4) {
            System.out.println("Enter a card :");
            char symbol = sc.next().charAt(0);
            int number = sc.nextInt();
            count++;

            // Store only the first occurrence of each symbol
            if (!map.containsKey(symbol)) {
                map.put(symbol, new Card(symbol, number));
            }
        }

        System.out.println("Four symbols gathered in " + count + " cards.");
        System.out.println("Cards in Set are :");

        for (Card card : map.values()) {
            System.out.println(card.getSymbol() + " " + card.getNumber());
        }

        sc.close();
    }
}