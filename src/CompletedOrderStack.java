public class CompletedOrderStack {
    // stack icindeki her bir dugum
    private static class Node {
        CompletedOrderRecord data;
        Node next;

        Node(CompletedOrderRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int size;

    public CompletedOrderStack() {
        this.top = null;
        this.size = 0;
    }

    // stack boş mu diye bak
    public boolean isEmpty() {
        return top == null;
    }

    // en üste yeni kayıt ekle
    public void push(CompletedOrderRecord record) {
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // en üsttekini çıkar ve döndür
    public CompletedOrderRecord pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }

        CompletedOrderRecord removed = top.data;
        top = top.next;
        size--;
        return removed;
    }

    // silmeden sadece enn üsttekine bak
    public CompletedOrderRecord peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    public int getSize() {
        return size;
    }

    // tüm tamamlanan siparişleri yazdır
    public void printStack() {
        if (isEmpty()) {
            System.out.println("No completed orders");
            return;
        }

        Node current = top;
        System.out.println("Completed Orders Stack");
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}