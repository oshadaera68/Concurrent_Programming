package Day4;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class FoodManager {
    ReentrantLock lock = new ReentrantLock(true);
    Condition condition = lock.newCondition();
    private boolean available = false;
    private int slot;

    public void put(int value) {
        lock.lock();
        try {
            while (available) {
                condition.await();
            }
            this.slot = value;
            this.available = true;
            condition.signal();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    public int get(int value) {
        lock.lock();
        try {
            while (!available) {
                condition.await();
            }
            value = slot;
            this.available = false;
            condition.signal();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
        return 0;
    }

}
