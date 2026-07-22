import java.util.Random;

class ColourTask implements Runnable {

    @Override
    public void run() {

        String colours[] = {"white", "blue", "black", "green", "red", "yellow"};

        Random random = new Random();

        while (true) {

            int index = random.nextInt(colours.length);

            System.out.println(colours[index]);

            if (colours[index].equals("red")) {
                System.out.println("Red colour found. Thread stopped.");
                break;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class RandomColour {

    public static void main(String[] args) {

        Thread t = new Thread(new ColourTask());

        t.start();
    }
}