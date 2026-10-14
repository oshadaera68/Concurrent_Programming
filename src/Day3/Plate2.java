package Day3;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Plate2 {
    BlockingQueue<Integer> BQ = new ArrayBlockingQueue<>(1);
    public void Put(int value){
       try {
           BQ.put(value);
       } catch (InterruptedException e) {
           e.printStackTrace();
       }
    }

    public int Get(){
        int value=0;
        try {
            value = BQ.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return value;
    }
}
