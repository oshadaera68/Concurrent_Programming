package Day8;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class ElecBillCal implements Runnable{

    private final Customer customer;

    public ElecBillCal(Customer customer) {
        this.customer = customer;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + "Bill Calculation started for" + customer.getCustomerName());
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        double calculatedBill = customer.getUnitsConsumed() * customer.getCostPerUnit();
        customer.setElectricityBill(calculatedBill);
        System.out.println(Thread.currentThread().getName() + "Bill Calculation finished for" + customer.getCustomerName() + "is" + customer.getElectricityBill());
    }
}
