public class Task4Test {

    public static void main(String[] args) {

        RestaurantSystem restaurant = new RestaurantSystem();

        long now = System.currentTimeMillis();

        // 10 tane örnek sipariş ekle
        restaurant.addOrder(new Order(101, "Ahmet", 3, 2, now - 10000));
        restaurant.addOrder(new Order(102, "Ayse", 5, 4, now - 20000));
        restaurant.addOrder(new Order(103, "Yunus", 1, 1, now - 15000));
        restaurant.addOrder(new Order(104, "Emre", 7, 3, now - 5000));
        restaurant.addOrder(new Order(105, "Defne", 2, 5, now - 30000));
        restaurant.addOrder(new Order(106, "Ali", 4, 2, now - 12000));
        restaurant.addOrder(new Order(107, "Zeynep", 6, 3, now - 8000));
        restaurant.addOrder(new Order(108, "Can", 8, 1, now - 25000));
        restaurant.addOrder(new Order(109, "Ece", 9, 4, now - 18000));
        restaurant.addOrder(new Order(110, "Mert", 10, 2, now - 22000));

        // 5 tane yemek isteği ekle
        restaurant.addFoodRequest(new FoodRequest(1, 101, "Burger", 2, now));
        restaurant.addFoodRequest(new FoodRequest(2, 102, "Pizza", 4, now + 1000));
        restaurant.addFoodRequest(new FoodRequest(3, 103, "Pasta", 1, now + 2000));
        restaurant.addFoodRequest(new FoodRequest(4, 104, "Salad", 3, now + 3000));
        restaurant.addFoodRequest(new FoodRequest(5, 105, "Soup", 5, now + 4000));

        // 2 tane tamamlanan sipariş ekle
        restaurant.addCompletedOrder(
                new CompletedOrderRecord(90, "Mehmet", 1, 2, now - 5000));

        restaurant.addCompletedOrder(
                new CompletedOrderRecord(91, "Fatma", 4, 3, now - 3000));

        // 4 tane yemek isteğini sırayla işle
        System.out.println("--- PROCESSING FOOD REQUESTS ---");

        for (int i = 0; i < 4; i++) {
            restaurant.processFoodRequest();
        }

        // sistemin su anki durumunu yazdır
        restaurant.printSystemState();

        // siparisleri bekleme suresine gore sirala
        restaurant.sortOrdersByWaitingTime();
    }
}