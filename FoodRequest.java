public class FoodRequest {

    private int orderId;
    private int foodRequestCount;
    private long requestTime;

    public FoodRequest(int orderId, int foodRequestCount) {
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = System.currentTimeMillis();
    }
    public int getOrderId() {
        return orderId;
    }

    public int getFoodRequestCount() {
        return foodRequestCount;
    }

    public long getRequestTime() {
        return requestTime;
    }

}
