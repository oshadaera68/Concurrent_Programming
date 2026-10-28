package Day6;

import java.math.BigDecimal;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class BankAccount {
    private String accNo;
    private BigDecimal balance;
    private ReadWriteLock rwLock = new ReentrantReadWriteLock(true);
    private Lock readerLock = rwLock.readLock();
    private Lock writerLock = rwLock.writeLock();

    public BankAccount(String accNo, BigDecimal balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        try{
            System.out.println(Thread.currentThread().getName() + "Starting Reading");
            readerLock.lock();
            System.out.println(Thread.currentThread().getName() + "Ending Reading");
            return balance;
        } finally {
            readerLock.unlock();
        }
    }

    public void deposit(BigDecimal amount) {
        try {
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Negative Value . ");
            }
            this.balance = balance.add(amount);
            System.out.println(Thread.currentThread().getName() + " Deposited");
        } finally {
            writerLock.unlock();
        }
    }

    public void withdraw(BigDecimal value) {
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Negative Value . ");
        }

        if (balance.compareTo(value) >= 0) {
            System.out.println(Thread.currentThread().getName() + " trying to withdraw " + value);
        } else {
            this.balance = balance.subtract(value);

        }
    }
}
