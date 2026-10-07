package Day3;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Mother implements Runnable {

    private final Plate plate;

    public Mother(Plate plate) {
        this.plate = plate;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            plate.Put("Food: " + i);
            System.out.println(Thread.currentThread().getName() + " Cooked " + i);
        }

    }
}
