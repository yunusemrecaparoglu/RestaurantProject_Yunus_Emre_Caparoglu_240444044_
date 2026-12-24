public class CompletedOrderRecord {
    // tamamlanan sipariş bilgileri
    private int orderId;
    private String customerName;
    private int tableNumber;
    private int totalItems;
    private long completionTime;

    public CompletedOrderRecord(int orderId, String customerName, int tableNumber, int totalItems, long completionTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.totalItems = totalItems;
        this.completionTime = completionTime;
    }

    // değerleri okumak için getterlar
    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public long getCompletionTime() {
        return completionTime;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
                " | Customer: " + customerName +
                " | Table: " + tableNumber +
                " | Items: " + totalItems +
                " | Completed: " + completionTime;
    }
}