
public class Problem5 {
    static class Node {
        String title, author, genre;
        int id;
        boolean available;
        Node prev, next;

        Node(int i, String t, String a, String g, boolean av) {
            id = i;
            title = t;
            author = a;
            genre = g;
            available = av;
        }
    }

    static Node head, tail;

    static void insert(int id, String t, String a, String g,
                       boolean av, int pos) {
        Node temp = new Node(id, t, a, g, av);

        if (head == null) {
            head = tail = temp;
            return;
        }

        if (pos <= 1) {
            temp.next = head;
            head.prev = temp;
            head = temp;
            return;
        }

        Node curr = head;
        for (int i = 1; i < pos - 1 && curr.next != null; i++)
            curr = curr.next;

        temp.next = curr.next;
        temp.prev = curr;

        if (curr.next != null)
            curr.next.prev = temp;
        else
            tail = temp;

        curr.next = temp;
    }

    static void delete(int id) {
        Node curr = head;

        while (curr != null && curr.id != id)
            curr = curr.next;

        if (curr == null) return;

        if (curr.prev != null)
            curr.prev.next = curr.next;
        else
            head = curr.next;

        if (curr.next != null)
            curr.next.prev = curr.prev;
        else
            tail = curr.prev;
    }

    static void search(String value) {
        Node curr = head;

        while (curr != null) {
            if (curr.title.equalsIgnoreCase(value) ||
                    curr.author.equalsIgnoreCase(value))
                System.out.println(curr.title + " " + curr.author);

            curr = curr.next;
        }
    }

    static void update(int id, boolean status) {
        Node curr = head;

        while (curr != null) {
            if (curr.id == id) {
                curr.available = status;
                return;
            }
            curr = curr.next;
        }
    }

    static void forward() {
        Node curr = head;

        while (curr != null) {
            System.out.println(curr.id + " " + curr.title + " " +
                    curr.author + " " + curr.genre + " " + curr.available);
            curr = curr.next;
        }
    }

    static void reverse() {
        Node curr = tail;

        while (curr != null) {
            System.out.println(curr.title);
            curr = curr.prev;
        }
    }

    static int count() {
        int c = 0;
        Node curr = head;

        while (curr != null) {
            c++;
            curr = curr.next;
        }

        return c;
    }

    public static void main(String[] args) {
        insert(101, "Java", "James", "Programming", true, 1);
        insert(102, "Python", "Guido", "Programming", false, 2);
        insert(103, "DSA", "Mark", "Education", true, 3);

        forward();
        System.out.println("Total Books: " + count());

        search("James");
        update(102, true);
        delete(101);

        System.out.println("Reverse:");
        reverse();
    }
}
