package Day2;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class SingleSlot {
    private String food;
    private boolean available;

    public SingleSlot() {
        this.food = null;
        this.available = false;
    }

    public synchronized void produce(String food) {
        try {
            wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.food = food;
        notifyAll();
        this.available = true;
    }

    public String consume() {
        this.available = false;
        notifyAll();
        return food;
    }
}