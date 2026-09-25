package Day1;

import java.math.BigDecimal;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Bank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("123456789", new BigDecimal(50000));
        Boy boy = new Boy(account);
        Girl girl = new Girl(account);
        new Thread(boy).start();
        new Thread(girl).start();
    }
}
