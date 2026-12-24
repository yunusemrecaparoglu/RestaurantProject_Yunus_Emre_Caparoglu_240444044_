public class Main {

    public static void main(String[] args) {

        long now = System.currentTimeMillis();

        // ===== TASK 1: ORDER LIST =====
        System.out.println("===== TASK 1: ORDER LIST =====");
        OrderList orderList = new OrderList();

        orderList.addOrder(new Order(101, "Ahmet", 3, 2, now - 10000));
        orderList.addOrder(new Order(102, "Ayse", 5, 4, now - 20000));
        orderList.addOrder(new Order(103, "Yunus", 1, 1, now - 15000));
        orderList.addOrder(new Order(104, "Emre", 7, 3, now - 5000));
        orderList.addOrder(new Order(105, "Defne", 2, 5, now - 30000));

        System.out.println("Başlangıç listesi:");
        orderList.printList();

        // ===== TASK 2: FOOD QUEUE =====
        System.out.println("\n===== TASK 2: FOOD QUEUE =====");
        FoodQueue foodQueue = new FoodQueue();

        foodQueue.enqueue(new FoodRequest(1, 101, "Burger", 2, now));
        foodQueue.enqueue(new FoodRequest(2, 102, "Pizza", 4, now + 1000));
        foodQueue.enqueue(new FoodRequest(3, 103, "Pasta", 1, now + 2000));
        foodQueue.enqueue(new FoodRequest(4, 104, "Salad", 3, now + 3000));
        foodQueue.enqueue(new FoodRequest(5, 105, "Soup", 5, now + 4000));

        System.out.println("Kuyruktaki istek sayısı: " + foodQueue.getSize());
        System.out.println("Hazırlanan: " + foodQueue.dequeue());
        System.out.println("Hazırlanan: " + foodQueue.dequeue());

        System.out.println("\nKalan kuyruk (" + foodQueue.getSize() + " istek):");
        foodQueue.printQueue();

        // ===== TASK 3: COMPLETED ORDER STACK =====
        System.out.println("\n===== TASK 3: COMPLETED ORDER STACK =====");
        CompletedOrderStack stack = new CompletedOrderStack();

        stack.push(new CompletedOrderRecord(90, "Mehmet", 1, 2, now - 5000));
        stack.push(new CompletedOrderRecord(91, "Fatma", 4, 3, now - 3000));
        stack.push(new CompletedOrderRecord(92, "Ali", 2, 1, now - 1000));

        System.out.println("Tamamlanan siparişler:");
        stack.printStack();

        // ===== TASK 4: INTEGRATED RESTAURANT SYSTEM =====
        System.out.println("\n===== TASK 4: INTEGRATED RESTAURANT SYSTEM =====");
        task4();
    }

    // tüm sistemi bir arada çalıştıran metot
    static void task4() {
        RestaurantSystem restaurant = new RestaurantSystem();
        long now = System.currentTimeMillis();

        // siparişleri ekle
        restaurant.addOrder(new Order(101, "Ahmet", 3, 2, now - 10000));
        restaurant.addOrder(new Order(102, "Ayse", 5, 4, now - 20000));
        restaurant.addOrder(new Order(103, "Yunus", 1, 1, now - 15000));
        restaurant.addOrder(new Order(104, "Emre", 7, 3, now - 5000));
        restaurant.addOrder(new Order(105, "Defne", 2, 5, now - 30000));

        // yemek isteklerini ekle
        restaurant.addFoodRequest(new FoodRequest(1, 101, "Burger", 2, now));
        restaurant.addFoodRequest(new FoodRequest(2, 102, "Pizza", 4, now + 1000));
        restaurant.addFoodRequest(new FoodRequest(3, 103, "Pasta", 1, now + 2000));
        restaurant.addFoodRequest(new FoodRequest(4, 104, "Salad", 3, now + 3000));
        restaurant.addFoodRequest(new FoodRequest(5, 105, "Soup", 5, now + 4000));

        // tamamlanan siparişleri ekle
        restaurant.addCompletedOrder(new CompletedOrderRecord(90, "Mehmet", 1, 2, now - 5000));
        restaurant.addCompletedOrder(new CompletedOrderRecord(91, "Fatma", 4, 3, now - 3000));

        // sıradaki yemek isteklerini işle
        System.out.println("\n--- PROCESSING FOOD REQUESTS ---");
        restaurant.processFoodRequest();
        restaurant.processFoodRequest();
        restaurant.processFoodRequest();

        // sistemin son durumunu yazdır
        restaurant.printSystemState();

        // siparişleri bekleme süresine göre sırala
        restaurant.sortOrdersByWaitingTime();

        System.out.println("\n--- PROGRAM FINISHED ---");
    }
}