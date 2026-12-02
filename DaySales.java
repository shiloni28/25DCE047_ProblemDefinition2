package kitchen.model;

public class DaySales {
    private int billCount;
    private int totalAmount;
    public synchronized int issueBill(int amount) {
        billCount++;
        totalAmount += amount;
        return billCount;
    }
    public synchronized int getBillCount() {
        return billCount;
    }
    public synchronized int getTotal() {
        return totalAmount;
    }
}
