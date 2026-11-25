package Day10;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Driver {
    public static void main(String[] args) {
        List<Square> list = new ArrayList<>(List.of(new Square(3), new Square(5), new Square(3), new Square(5), new Square(3), new Square(5), new Square(3), new Square(5)));
        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        for (Square s : list) {
            executor.submit(new AreaTask(s));
        }
        executor.shutdown();
//        try {
//            executor.awaitTermination(2, TimeUnit.MILLISECONDS);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
    }
}
