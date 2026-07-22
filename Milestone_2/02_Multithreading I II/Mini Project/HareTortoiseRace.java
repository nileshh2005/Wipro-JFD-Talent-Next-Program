public class HareTortoiseRace extends Thread {

    private static volatile boolean raceWon = false;

    public HareTortoiseRace(String name) {
        super(name);
    }

    @Override
    public void run() {

        for (int i = 1; i <= 100; i++) {

            // Stop if another thread has already won
            if (raceWon) {
                return;
            }

            System.out.println(getName() + " ran " + i + " meters");

            // Hare sleeps after running 60 meters
            if (getName().equals("Hare") && i == 60) {
                try {
                    System.out.println("Hare is sleeping for 1000 milliseconds...");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // Winner
            if (i == 100) {
                raceWon = true;
                System.out.println("\n" + getName() + " wins the race!");
            }

            try {
                Thread.sleep(20); // Makes output readable
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {

        HareTortoiseRace hare = new HareTortoiseRace("Hare");
        HareTortoiseRace tortoise = new HareTortoiseRace("Tortoise");

        // Set priorities
        hare.setPriority(Thread.MAX_PRIORITY);
        tortoise.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Race Started...\n");

        hare.start();
        tortoise.start();
    }
}