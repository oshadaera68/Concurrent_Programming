package Day5;

import java.math.BigDecimal;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class BankAccount {
    private final String accNo;
    private BigDecimal balance;
    private final ReadWriteLock rwLock = new ReentrantReadWriteLock(true);

    public BankAccount(String accNo, BigDecimal balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        rwLock.readLock().lock();
        return balance;
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Negative Value . ");
        }
        this.balance = balance.add(amount);
        System.out.println(Thread.currentThread().getName() + " Deposited");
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
