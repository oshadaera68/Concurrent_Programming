package Day3;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Plate {
    private String slot;
    private boolean available = false;

    public synchronized void Put(String food) {
        while (available) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.slot = food;
        this.available = true;
        notifyAll();
    }

    public synchronized String Get() {
        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        String value = slot;
        notifyAll();
        this.available = false;
        return slot;
    }
}
