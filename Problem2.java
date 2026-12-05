
public class Problem2 {
    static class Node {
        String title, director;
        int year;
        double rating;
        Node prev, next;

        Node(String t, String d, int y, double r) {
            title = t;
            director = d;
            year = y;
            rating = r;
        }
    }

    static Node head, tail;

    static void insert(String t, String d, int y, double r, int pos) {
        Node temp = new Node(t, d, y, r);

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

    static void delete(String title) {
        Node curr = head;

        while (curr != null && !curr.title.equalsIgnoreCase(title))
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
            if (curr.director.equalsIgnoreCase(value) ||
                    String.valueOf(curr.rating).equals(value)) {
                System.out.println(curr.title + " " + curr.rating);
            }
            curr = curr.next;
        }
    }

    static void update(String title, double rating) {
        Node curr = head;

        while (curr != null) {
            if (curr.title.equalsIgnoreCase(title)) {
                curr.rating = rating;
                return;
            }
            curr = curr.next;
        }
    }

    static void forward() {
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.title + " " + curr.director +
                    " " + curr.year + " " + curr.rating);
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

    public static void main(String[] args) {
        insert("Avatar", "James Cameron", 2009, 8.5, 1);
        insert("Inception", "Christopher Nolan", 2010, 9.0, 2);
        insert("Titanic", "James Cameron", 1997, 8.0, 3);

        forward();
        System.out.println("Reverse:");
        reverse();

        update("Avatar", 9.0);
        delete("Titanic");
        search("James Cameron");
    }
}
