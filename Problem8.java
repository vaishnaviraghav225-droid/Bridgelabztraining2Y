
public class Problem8 {
    static class Node {
        String text;
        Node prev, next;

        Node(String t) {
            text = t;
        }
    }

    static Node head, tail, current;
    static int size = 0;
    static final int LIMIT = 10;

    static void addState(String text) {
        Node temp = new Node(text);

        if (current != null) {
            Node next = current.next;

            while (next != null) {
                Node delete = next;
                next = next.next;
                size--;
            }

            current.next = null;
            tail = current;
        }

        if (head == null) {
            head = tail = current = temp;
        } else {
            tail.next = temp;
            temp.prev = tail;
            tail = current = temp;
        }

        size++;

        while (size > LIMIT) {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    static void undo() {
        if (current != null && current.prev != null)
            current = current.prev;
        display();
    }

    static void redo() {
        if (current != null && current.next != null)
            current = current.next;
        display();
    }

    static void display() {
        if (current != null)
            System.out.println("Current Text: " + current.text);
    }

    public static void main(String[] args) {
        addState("Hello");
        addState("Hello World");
        addState("Hello World Java");

        display();

        System.out.println("Undo:");
        undo();

        System.out.println("Redo:");
        redo();

        addState("New Text");
        display();
    }
}
