public class CompletedOrderRecord {

    private int orderId;
    private String customerName;
    private long completionTime;

    public CompletedOrderRecord(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = System.currentTimeMillis();

    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getCompletionTime() {
        return completionTime;
    }
}


