
public class Problem3 {
    static class Node {
        int id, priority;
        String name, date;
        Node next;

        Node(int i, String n, int p, String d) {
            id = i;
            name = n;
            priority = p;
            date = d;
        }
    }

    static Node head, current;

    static void insert(int id, String name, int p, String date, int pos) {
        Node temp = new Node(id, name, p, date);

        if (head == null) {
            head = temp;
            temp.next = head;
            current = head;
            return;
        }

        if (pos <= 1) {
            Node last = head;
            while (last.next != head)
                last = last.next;

            temp.next = head;
            last.next = temp;
            head = temp;
            return;
        }

        Node curr = head;
        int i = 1;

        while (i < pos - 1 && curr.next != head) {
            curr = curr.next;
            i++;
        }

        temp.next = curr.next;
        curr.next = temp;
    }

    static void delete(int id) {
        if (head == null) return;

        Node curr = head, prev = null;

        do {
            if (curr.id == id) {
                if (curr == head && curr.next == head) {
                    head = current = null;
                    return;
                }

                if (prev == null) {
                    Node last = head;
                    while (last.next != head)
                        last = last.next;

                    head = head.next;
                    last.next = head;
                } else {
                    prev.next = curr.next;
                }

                if (current == curr)
                    current = curr.next;

                return;
            }

            prev = curr;
            curr = curr.next;
        } while (curr != head);
    }

    static void viewCurrent() {
        if (current == null) return;

        System.out.println("Current Task: " + current.name);
        current = current.next;
    }

    static void display() {
        if (head == null) return;

        Node curr = head;
        do {
            System.out.println(curr.id + " " + curr.name + " " +
                    curr.priority + " " + curr.date);
            curr = curr.next;
        } while (curr != head);
    }

    static void search(int p) {
        if (head == null) return;

        Node curr = head;
        do {
            if (curr.priority == p)
                System.out.println(curr.name);
            curr = curr.next;
        } while (curr != head);
    }

    public static void main(String[] args) {
        insert(1, "Assignment", 1, "10-12-2026", 1);
        insert(2, "Project", 2, "15-12-2026", 2);
        insert(3, "Study", 3, "20-12-2026", 3);

        display();
        viewCurrent();
        viewCurrent();
        search(1);
        delete(2);

        System.out.println("After deletion:");
        display();
    }
}
