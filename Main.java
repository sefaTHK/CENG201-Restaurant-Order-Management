public class Main {

    public static void main(String[] args) throws InterruptedException {

        OrderList orderList = new OrderList();

        orderList.addOrder(new Order(101, "Sefa", 5, 3));
        orderList.addOrder(new Order(102, "Selim", 2, 2));
        orderList.addOrder(new Order(103, "Bartu", 4, 1));
        orderList.addOrder(new Order(104, "Gürkan", 1, 4));
        orderList.addOrder(new Order(105, "Eyüp", 3, 2));

        orderList.printList();

        orderList.removeOrder(103);               //Bartuyu sildik


        Order foundOrder = orderList.findOrder(102);
        if (foundOrder != null) {
            System.out.println("Found Order: " + foundOrder.getCustomerName());
        }
        orderList.printList();

        System.out.println("\n===== TASK 2: FOOD QUEUE =====");
        FoodQueue foodQueue = new FoodQueue();

        foodQueue.enqueue(new FoodRequest(101, 2));
        foodQueue.enqueue(new FoodRequest(102, 1));
        foodQueue.enqueue(new FoodRequest(103, 3));
        foodQueue.enqueue(new FoodRequest(104, 2));
        foodQueue.enqueue(new FoodRequest(105, 4));
        foodQueue.enqueue(new FoodRequest(106, 1));
        foodQueue.enqueue(new FoodRequest(107, 2));
        foodQueue.enqueue(new FoodRequest(108, 3));

        System.out.println("\nProcessing Food Request: ");

        for (int i = 0; i < 3; i++) {
            FoodRequest processed = foodQueue.dequeue();
            System.out.println(("Processed Order ID: " + processed.getOrderId()));
        }
        System.out.println("\nRemaining Food Queue:");
        foodQueue.printQueue();
        System.out.println("Remaining Queue Size:" + foodQueue.size());


        System.out.println("\n===== TASK 3: COMPLETED ORDER STACK ===== ");

        CompletedOrderStack completedStack = new CompletedOrderStack();

        completedStack.push(new CompletedOrderRecord(101, "Sefa"));
        completedStack.push(new CompletedOrderRecord(102, "Selim"));
        completedStack.push(new CompletedOrderRecord(103, "Bartu"));
        completedStack.push(new CompletedOrderRecord(104, "Gürkan"));
        completedStack.push(new CompletedOrderRecord(105, "Eyüp"));

        CompletedOrderRecord topOrder = completedStack.peek();

        System.out.println("Top Order: " + topOrder.getOrderId()
                + " - " + topOrder.getCustomerName());

        System.out.println("\nPopping two orders:");

        for (int i = 0; i < 2; i++) {
            CompletedOrderRecord removed = completedStack.pop(); // ilk 105 eyüp ü çıkardık ikinci çıkan gürkan 104 olur

            System.out.println("Removed Order: " + removed.getOrderId()
                    + " - " + removed.getCustomerName());

        }
        System.out.println("\nRemaining Completed Orders:");

        completedStack.printStack();

        System.out.println("\n===== TASK 4: RESTAURANT MANAGEMENT SYSTEM =====");

        RestaurantSystem restaurant = new RestaurantSystem();

        restaurant.addOrder(new Order(210, "Melis", 10, 3));
        Thread.sleep(10);
        restaurant.addOrder(new Order(209, "Kaan", 9, 2));
        Thread.sleep(10);
        restaurant.addOrder(new Order(208, "Dilan", 8, 1));
        Thread.sleep(10);
        restaurant.addOrder(new Order(207, "Ali", 7, 3));
        Thread.sleep(10);
        restaurant.addOrder(new Order(206, "Ceren", 6, 2));
        Thread.sleep(10);
        restaurant.addOrder(new Order(205, "Burak", 5, 4));
        Thread.sleep(10);
        restaurant.addOrder(new Order(204, "İrem", 4, 2));
        Thread.sleep(10);
        restaurant.addOrder(new Order(203, "Kerem", 3, 1));
        Thread.sleep(10);
        restaurant.addOrder(new Order(202, "Merve", 2, 3));
        Thread.sleep(10);
        restaurant.addOrder(new Order(201, "Ahmet", 1, 2));

        restaurant.addFoodRequest(new FoodRequest(201, 2));
        restaurant.addFoodRequest(new FoodRequest(202, 1));
        restaurant.addFoodRequest(new FoodRequest(203, 3));
        restaurant.addFoodRequest(new FoodRequest(204, 2));
        restaurant.addFoodRequest(new FoodRequest(205, 4));

        restaurant.addCompletedOrder(new CompletedOrderRecord(190, "Arda"));
        restaurant.addCompletedOrder(new CompletedOrderRecord(191, "Eylül"));

        System.out.println("\n===== PROCESSING FOOD REQUESTS =====");

        for (int i = 0; i < 4; i++) {
            restaurant.processFoodRequest();
        }

        System.out.println("\n===== FINAL SYSTEM STATE =====");
        restaurant.printSystemState();

        System.out.println("\n===== SORTING ORDERS BY WAITING TIME =====");

        restaurant.sortOrdersByWaitingTime();

        restaurant.printSystemState();

    }}


