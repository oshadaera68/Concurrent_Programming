package Day8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgramSingle {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Customer c1 = new Customer(1, "Trump", 40, 40);
        Customer c2 = new Customer(2, "Gihan", 20, 20);
        Customer c3 = new Customer(3, "Saad", 300, 30);
        Customer c4 = new Customer(4, "Bhathiya", 40, 40);
        Customer c5 = new Customer(5, "Trump", 40, 40);

        List<Customer> custList = new ArrayList<>(Arrays.asList(
                c1, c2, c3, c4, c5
        ));

        for(Customer c : custList){
            executorService.execute(new ElecBillCal(c));
        }
        executorService.shutdown();
        try {
            executorService.awaitTermination(1, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
