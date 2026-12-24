public class OrderList {
    // node for linked list
    private static class Node {
        Order data;
        Node next;

        Node(Order data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node head;

    public OrderList() {
        this.head = null;
    }

    public void addOrder(Order o) {
        Node newNode = new Node(o);

        // if list is empty
        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public boolean removeOrder(int id) {
        if (head == null) {
            System.out.println("List is empty nothing to remove.");
            return false;
        }


        if (head.data.getOrderId() == id) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null && current.next.data.getOrderId() != id) {
            current = current.next;
        }


        if (current.next != null) {
            current.next = current.next.next;
            return true;
        }

        System.out.println("Order with ID " + id + " not found.");
        return false;
    }


    public Order findOrder(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.getOrderId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }


    public void printList() {
        if (head == null) {
            System.out.println("No active orders.");
            return;
        }

        Node current = head;
        System.out.println(" Active Orders ");
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
        System.out.println("-----");
    }
    // aktif siparisleri dizi olarak dondur

    public Order[] getOrders() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        Order[] result = new Order[count];
        current = head;
        int i = 0;
        while (current != null) {
            result[i] = current.data;
            current = current.next;
            i++;
        }

        return result;
    }
    }

