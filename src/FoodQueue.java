public class FoodQueue {
    // kuyruktaki her bir düğüm
    private static class Node {
        FoodRequest data;
        Node next;

        Node(FoodRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public FoodQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // kuyruk boş mu diye bak
    public boolean isEmpty() {
        return front == null;
    }

    // sona yeni istek ekle
    public void enqueue(FoodRequest request) {
        Node newNode = new Node(request);

// kuyruk boşsa basa ve sona aynı düğümü koy
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // baştakini çıkar ve döndur
    public FoodRequest dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }

        FoodRequest removed = front.data;
        front = front.next;

// cikarinca bosaldiysa reari de sifirla
        if (front == null) {
            rear = null;
        }
        size--;
        return removed;
    }

    // silmeden sadece bastakine bak
    public FoodRequest peek() {
        if (isEmpty()) {
            return null;
        }
        return front.data;
    }

    public int getSize() {
        return size;
    }

    // kuyruktaki her seyi yazdir
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("No food requests in queue");
            return;
        }

        Node current = front;
        System.out.println("Food Queue");
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}