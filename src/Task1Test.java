public class Task1Test {
    public static void main(String[] args) {
        OrderList orderList = new OrderList();
// adding 5 orders
        long now = System.currentTimeMillis();
        orderList.addOrder(new  Order(101, "Ahmet", 3, 2, now));
        orderList.addOrder(new Order(102, "Ayşe", 5, 4, now + 1000));
        orderList.addOrder(new Order(103, "Yunus", 1, 1, now + 2000));
        orderList.addOrder(new Order(104, "Emre", 7, 3, now + 3000));
        orderList.addOrder(new Order(105, "Defne", 2, 5, now + 4000));

        System.out.println("Initial List");
        orderList.printList();
// delete 103
        System.out.println("\nRemoving order 103");
        orderList.removeOrder(103);
// search 104
        System.out.println("\nSearching order 104");
        Order found = orderList.findOrder(104);
        if (found != null) {
            System.out.println("Found " + found.toString());
        }   else {
            System.out.println("Order not found");
        }

        System.out.println("\nFinal List");
        orderList.printList();
    }
}
