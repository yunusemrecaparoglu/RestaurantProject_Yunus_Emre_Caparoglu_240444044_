public class FoodRequest {
    // yemek istegi bilgileri
    private int requestId;
    private int orderId;
    private String foodName;
    private int quantity;
    private long requestTime;

    public FoodRequest(int requestId, int orderId, String foodName, int quantity, long requestTime) {
        this.requestId = requestId;
        this.orderId = orderId;
        this.foodName = foodName;
        this.quantity = quantity;
        this.requestTime = requestTime;
    }

    // degerleri okumak icin getterlar
    public int getRequestId() {
        return requestId;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return "Request ID: " + requestId +
                " | Order ID: " + orderId +
                " | Food: " + foodName +
                " | Qty: " + quantity +
                " | Time: " + requestTime;
    }
}