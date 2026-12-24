public class Task3Test {
    public static void main(String[] args) {
        CompletedOrderStack stack = new CompletedOrderStack();

        // test için 4 kayıt ekle
        long now = System.currentTimeMillis();
        stack.push(new CompletedOrderRecord(101, "Ahmet", 3, 2, now));
        stack.push(new CompletedOrderRecord(102, "Ayse", 5, 4, now + 1000));
        stack.push(new CompletedOrderRecord(104, "Emre", 7, 3, now + 2000));
        stack.push(new CompletedOrderRecord(105, "Defne", 2, 5, now + 3000));

        System.out.println("Initial Stack");
        stack.printStack();

        // en son tamamlanana bak
        System.out.println("\nLast completed order");
        CompletedOrderRecord last = stack.peek();
        if (last != null) {
            System.out.println(last.toString());
        }

        // son kaydı geri al / çıkar
        System.out.println("\nPopping last order");
        CompletedOrderRecord popped = stack.pop();
        if (popped != null) {
            System.out.println("Removed: " + popped.toString());
        }

        // son halini yazdır
        System.out.println("\nFinal Stack");
        stack.printStack();
        System.out.println("Remaining size: " + stack.getSize());
    }
}