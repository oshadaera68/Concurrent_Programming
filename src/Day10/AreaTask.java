package Day10;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class AreaTask implements Runnable {
    private final Square s;

    public AreaTask(Square s) {
        this.s = s;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + "going to start area calculation");
        int areaCalculated = s.area();
        System.out.println(Thread.currentThread().getName() + "calculated area is " + areaCalculated);
    }
}
