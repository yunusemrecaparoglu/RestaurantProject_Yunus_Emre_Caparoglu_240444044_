public class RestaurantSystem {

    private OrderList orderList;
    private FoodQueue foodQueue;
    private CompletedOrderStack completedStack;

    public RestaurantSystem() {
        orderList = new OrderList();
        foodQueue = new FoodQueue();
        completedStack = new CompletedOrderStack();
    }

    // yeni sipariş ekle
    public void addOrder(Order order) {
        orderList.addOrder(order);
    }

    // yemek hazırlama isteği ekle
    public void addFoodRequest(FoodRequest request) {
        foodQueue.enqueue(request);
    }

    // tamamlanan sipariş kaydını ekle
    public void addCompletedOrder(CompletedOrderRecord record) {
        completedStack.push(record);
    }

    // siradaki yemek isteğini isle
    public void processFoodRequest() {
        FoodRequest request = foodQueue.dequeue();

        if (request == null) {
            System.out.println("There are no food requests.");
        } else {
            System.out.println("Processed food  request  " + request);
        }
    }

    // tum sistemin son durumunu yazdır
    public void printSystemState() {

        System.out.println("\n-- ACTIVE ORDERS ---");
        orderList.printList();

        System.out.println("\n--- FOOD QUEUE --");
        foodQueue.printQueue();

        System.out.println("\n-- COMPLETED ORDERS ---");
        completedStack.printStack();

        System.out.println("\nRemaining food requests: " + foodQueue.getSize());
    }

    // siparişleri bekleme süresine göre bubble sort ile sırala
    public void sortOrdersByWaitingTime() {

        Order[] orders = orderList.getOrders();

        for (int i = 0; i < orders.length - 1; i++) {

            for (int j = 0; j < orders.length - i - 1; j++) {

                long time1 = System.currentTimeMillis()
                        - orders[j].getOrderTime();

                long time2 = System.currentTimeMillis()
                        - orders[j + 1].getOrderTime();

                if (time1 > time2) {

                    Order temp = orders[j];
                    orders[j] = orders[j + 1];
                    orders[j + 1] = temp;
                }
            }
        }

        System.out.println("\n--- ORDERS SORTED BY WAITING TIME ---");

        for (int i = 0; i < orders.length; i++) {

            long waitingTime = System.currentTimeMillis()
                    - orders[i].getOrderTime();

            System.out.println(orders[i]);

            System.out.println("Waiting Time: "
                    + waitingTime / 1000 + " seconds");
        }
    }
}