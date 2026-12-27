public class RestaurantSystem {
    private OrderList orderList;
    private FoodQueue foodQueue;
    private  CompletedOrderStack completedStack;

    public RestaurantSystem() {
        orderList = new OrderList();
        foodQueue = new FoodQueue();
        completedStack = new CompletedOrderStack();
    }

    public void addOrder ( Order order) {
        orderList.addOrder(order);
    }
    public void addFoodRequest(FoodRequest request) {
        foodQueue.enqueue(request);
    }
    public void addCompletedOrder(CompletedOrderRecord record) {
        completedStack.push(record);  //LIFO mantığı en son tamamlanan sipariş ilk görüntülencek
    }

    public void processFoodRequest() {
        FoodRequest request = foodQueue.dequeue();

        if (request == null) {
            System.out.println("No food requests to process.");
        } else {
            System.out.println("Processing Order ID: " + request.getOrderId());
        }
    }

    public void printSystemState() {
        System.out.println("\n===== ACTIVE ORDERS =====");
        orderList.printList();

        System.out.println("\n===== FOOD REQUEST QUEUE =====");
        foodQueue.printQueue();

        System.out.println("\n===== COMPLETED ORDER STACK =====");
        completedStack.printStack();
    }

    public void sortOrdersByWaitingTime() {
        orderList.sortByWaitingTime();
    }




}
