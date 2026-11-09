package Day6;

import java.math.BigDecimal;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class DriverProgramRW {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("acc1", new BigDecimal(10000));
        Thread[] readers = new Thread[10];
        for (int i = 0; i < readers.length; i++) {
            String threadName = "Reader" + (i + 1);
            readers[i] = new Thread(threadName) {
                @Override
                public void run() {
                    bankAccount.getBalance();
                }

            };
        }
        Thread[] depositers = new Thread[10];
        for (int i = 0; i < depositers.length; i++) {
            depositers[i] = new Thread(() -> {
                bankAccount.deposit(new BigDecimal(1000));
            }, "Depositers");

        }

        Thread[] withdrawers = new Thread[10];
        for (int i = 0; i < withdrawers.length; i++) {
            withdrawers[i] = new Thread(() -> {
                bankAccount.withdraw(new BigDecimal(1000));
            }, "Withdrawers");
        }

        for (Thread r : readers) {
            r.start();
        }

        for (Thread d : depositers) {
            d.start();
        }

        for (Thread w : withdrawers) {
            w.start();
        }

        for (Thread r : readers) {
            try {
                r.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        for (Thread d : depositers) {
            try {
                d.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        for (Thread w : withdrawers) {
            try {
                w.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("Final Balance: " +bankAccount.getBalance());

    }
}
