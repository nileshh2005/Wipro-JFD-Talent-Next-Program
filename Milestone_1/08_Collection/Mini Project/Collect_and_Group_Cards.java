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

public class Collect_and_Group_Cards {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cards: ");
        int n = sc.nextInt();

        ArrayList<Card> list = new ArrayList<>();
        TreeSet<Character> symbols = new TreeSet<>();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter card " + i + ":");
            char symbol = sc.next().charAt(0);
            int number = sc.nextInt();

            Card card = new Card(symbol, number);
            list.add(card);
            symbols.add(symbol);
        }

        System.out.println("Distinct Symbols are :");
        for (char ch : symbols) {
            System.out.print(ch + " ");
        }
        System.out.println();

        for (char ch : symbols) {
            int count = 0;
            int sum = 0;

            System.out.println("Cards in " + ch + " Symbol");

            for (Card card : list) {
                if (card.getSymbol() == ch) {
                    System.out.println(card.getSymbol() + " " + card.getNumber());
                    count++;
                    sum += card.getNumber();
                }
            }

            System.out.println("Number of cards : " + count);
            System.out.println("Sum of Numbers : " + sum);
        }

        sc.close();
    }
}