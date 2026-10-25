package Day5;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgram {
    public static void main(String[] args) {
        FoodManager foodManager = new FoodManager(5);
        int noOfProducers = 10;
        int noOfConsumers = 10;
        int noToProduce = 20;
        Thread[] producer = new Thread[noOfProducers];
        Thread[] consumer = new Thread[noOfConsumers];
        for (int i = 0; i < producer.length; i++) {
            final int foodItem = i;
            producer[i] = new Thread(() -> {
                for (int j = 1; j < noToProduce; j++) {
                    final int foodId = foodItem * 100 + j;
                    foodManager.put("Food" + j);
                }
            }, "Producer" + (i + 1));
        }

        int noToEat = noOfProducers * noToProduce / noOfConsumers;
        for (int i = 0; i < consumer.length; i++) {
            consumer[i] = new Thread(() -> {
                for (int j = 1; j <= noToEat; j++) {
                    foodManager.get();
                }
            }, "Consumer " + (i + 1));
        }

        for (Thread t : producer) {
            t.start();
        }

        for (Thread t : consumer) {
            t.start();
        }
    }
}
