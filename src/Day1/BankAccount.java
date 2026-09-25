package Day1;

import java.math.BigDecimal;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class BankAccount {
    private String accountNumber;
    private BigDecimal balance;

    public BankAccount(String accountNumber, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public synchronized BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void withdraw(BigDecimal amount) {
        System.out.println(Thread.currentThread().getName() + " withdraw is:" + amount);
        if (balance.compareTo(amount) > 0) {
            System.out.println(Thread.currentThread().getName() + " Balance is:" + balance);
            this.balance = this.balance.subtract(amount);
            System.out.println(Thread.currentThread().getName() + " Amount Withdrawn is:" + amount);
        } else {
            System.out.println("Insufficient Amount");
        }


    }
}
