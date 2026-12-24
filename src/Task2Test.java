public class Task2Test {
    public static void main(String[] args) {
        FoodQueue queue = new FoodQueue();

// test icin 4 istek ekle
        long now = System.currentTimeMillis();
        queue.enqueue(new FoodRequest(1, 101, "Burger", 2, now));
        queue.enqueue(new FoodRequest(2, 102, "Pizza", 1, now + 1000));
        queue.enqueue(new FoodRequest(3, 104, "Pasta", 3, now + 2000));
        queue.enqueue(new FoodRequest(4, 105, "Salad", 1, now + 3000));

        System.out.println("Initial Queue");
        queue.printQueue();

// ilk sirada ne var bak
        System.out.println("\nNext to prepare");
        FoodRequest first = queue.peek();
        if (first != null) {
            System.out.println(first.toString());
        }

// ilk isteği hazirlayıp çıkar..
        System.out.println("\nProcessing first request ");
        FoodRequest done = queue.dequeue();
        if (done != null) {
            System.out.println("Done : " + done.toString());
        }

// son halini yazdır
        System.out.println("\nFinal Queue ");
        queue.printQueue();
        System.out.println("Remaining size " + queue.getSize());
    }
}