package Day5;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class FoodManager {
    private final List<String> order;
    private final int capacity;
    private final Lock lock = new ReentrantLock(true);
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public FoodManager(int capacity) {
        this.capacity = capacity;
        this.order = new ArrayList<>();
    }

    public void put(String food) {
        lock.tryLock();
        try {
            while (order.size() >= capacity) {
                try {
                    notFull.await();
                    System.out.println(Thread.currentThread().getName() + " Waiting to produce");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            this.order.add(food);
            notEmpty.signalAll();

        } catch (RuntimeException e) {

        } finally {
            lock.unlock();
        }
    }

    public void get() {
        String foodToEat;
        lock.lock();
        try {
            while (order.isEmpty()) {
                try {
                    notEmpty.await();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            foodToEat = order.remove(0);
            notFull.signalAll();
            System.out.println(Thread.currentThread().getName() + " Consumed " + foodToEat);
        } catch (RuntimeException e) {
            Thread.currentThread().getName();
        } finally {
            lock.unlock();
        }
    }
}
