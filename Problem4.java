
public class Problem4 {
    static class Node {
        int id, quantity;
        String name;
        double price;
        Node next;

        Node(int i, String n, int q, double p) {
            id = i;
            name = n;
            quantity = q;
            price = p;
        }
    }

    static Node head;

    static void insert(int id, String name, int q, double p, int pos) {
        Node temp = new Node(id, name, q, p);

        if (pos <= 1 || head == null) {
            temp.next = head;
            head = temp;
            return;
        }

        Node curr = head;
        for (int i = 1; i < pos - 1 && curr.next != null; i++)
            curr = curr.next;

        temp.next = curr.next;
        curr.next = temp;
    }

    static void delete(int id) {
        if (head == null) return;

        if (head.id == id) {
            head = head.next;
            return;
        }

        Node curr = head;
        while (curr.next != null && curr.next.id != id)
            curr = curr.next;

        if (curr.next != null)
            curr.next = curr.next.next;
    }

    static void update(int id, int q) {
        Node curr = head;

        while (curr != null) {
            if (curr.id == id) {
                curr.quantity = q;
                return;
            }
            curr = curr.next;
        }
    }

    static void search(int id, String name) {
        Node curr = head;

        while (curr != null) {
            if (curr.id == id || curr.name.equalsIgnoreCase(name))
                System.out.println(curr.name + " " + curr.quantity);
            curr = curr.next;
        }
    }

    static void totalValue() {
        double total = 0;
        Node curr = head;

        while (curr != null) {
            total += curr.price * curr.quantity;
            curr = curr.next;
        }

        System.out.println("Total Inventory Value: " + total);
    }

    static void sort(boolean byPrice, boolean ascending) {
        for (Node i = head; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                int cmp = byPrice
                        ? Double.compare(i.price, j.price)
                        : i.name.compareToIgnoreCase(j.name);

                if ((!ascending && cmp < 0) || (ascending && cmp > 0)) {
                    int id = i.id;
                    i.id = j.id;
                    j.id = id;

                    String name = i.name;
                    i.name = j.name;
                    j.name = name;

                    int q = i.quantity;
                    i.quantity = j.quantity;
                    j.quantity = q;

                    double p = i.price;
                    i.price = j.price;
                    j.price = p;
                }
            }
        }
    }

    static void display() {
        Node curr = head;

        while (curr != null) {
            System.out.println(curr.id + " " + curr.name + " " +
                    curr.quantity + " " + curr.price);
            curr = curr.next;
        }
    }

    public static void main(String[] args) {
        insert(1, "Laptop", 5, 40000, 1);
        insert(2, "Mouse", 10, 500, 2);
        insert(3, "Keyboard", 7, 1000, 3);

        display();
        totalValue();

        update(2, 15);
        sort(true, true);

        System.out.println("Sorted Inventory:");
        display();

        delete(1);
        search(2, "");
        totalValue();
    }
}
