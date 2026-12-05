
public class Problem9 {
    static class Node {
        int id, seat;
        String customer, movie, time;
        Node next;

        Node(int i, String c, String m, int s, String t) {
            id = i;
            customer = c;
            movie = m;
            seat = s;
            time = t;
        }
    }

    static Node head, tail;

    static void add(int id, String customer, String movie,
                    int seat, String time) {
        Node temp = new Node(id, customer, movie, seat, time);

        if (head == null) {
            head = tail = temp;
            temp.next = head;
        } else {
            tail.next = temp;
            tail = temp;
            tail.next = head;
        }
    }

    static void delete(int id) {
        if (head == null) return;

        Node curr = head, prev = tail;

        do {
            if (curr.id == id) {
                if (head == tail) {
                    head = tail = null;
                    return;
                }

                prev.next = curr.next;

                if (curr == head)
                    head = curr.next;

                if (curr == tail)
                    tail = prev;

                tail.next = head;
                return;
            }

            prev = curr;
            curr = curr.next;
        } while (curr != head);
    }

    static void search(String value) {
        if (head == null) return;

        Node curr = head;

        do {
            if (curr.customer.equalsIgnoreCase(value) ||
                    curr.movie.equalsIgnoreCase(value)) {
                System.out.println(curr.id + " " + curr.customer +
                        " " + curr.movie + " " + curr.seat);
            }

            curr = curr.next;
        } while (curr != head);
    }

    static void display() {
        if (head == null) {
            System.out.println("No tickets booked");
            return;
        }

        Node curr = head;

        do {
            System.out.println(curr.id + " " + curr.customer +
                    " " + curr.movie + " " + curr.seat + " " + curr.time);
            curr = curr.next;
        } while (curr != head);
    }

    static int count() {
        if (head == null) return 0;

        int c = 0;
        Node curr = head;

        do {
            c++;
            curr = curr.next;
        } while (curr != head);

        return c;
    }

    public static void main(String[] args) {
        add(101, "Aman", "Avengers", 10, "10:00 AM");
        add(102, "Riya", "Avatar", 11, "11:00 AM");
        add(103, "Rahul", "Avengers", 12, "12:00 PM");

        display();

        System.out.println("Search:");
        search("Avengers");

        delete(102);

        System.out.println("After deletion:");
        display();

        System.out.println("Total Tickets: " + count());
    }
}
