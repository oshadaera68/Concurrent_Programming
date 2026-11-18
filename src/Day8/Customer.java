package Day8;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Customer {
    private int customerID;
    private String customerName;
    private int unitsConsumed;
    private int costPerUnit;
    private double electricityBill;

    public Customer(int customerID, String customerName, int unitsConsumed, int costPerUnit) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.unitsConsumed = unitsConsumed;
        this.costPerUnit = costPerUnit;
    }

    public void setCustomerID(int customerID){
        this.customerID = customerID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public void setUnitsConsumed(int unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }

    public int getCostPerUnit() {
        return costPerUnit;
    }

    public void setCostPerUnit(int costPerUnit) {
        this.costPerUnit = costPerUnit;
    }

    public double getElectricityBill() {
        return electricityBill;
    }

    public void setElectricityBill(double electricityBill) {
        this.electricityBill = electricityBill;
    }
}
