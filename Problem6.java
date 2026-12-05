
import java.util.*;

public class Problem6 {
    static class Node {
        int id, burst, remaining, priority;
        Node next;

        Node(int i, int b, int p) {
            id = i;
            burst = remaining = b;
            priority = p;
        }
    }

    static Node head, tail;

    static void add(int id, int burst, int priority) {
        Node temp = new Node(id, burst, priority);

        if (head == null) {
            head = tail = temp;
            temp.next = head;
        } else {
            tail.next = temp;
            tail = temp;
            tail.next = head;
        }
    }

    static void display() {
        if (head == null) {
            System.out.println("No processes");
            return;
        }

        Node curr = head;
        do {
            System.out.println("P" + curr.id + " Remaining: " +
                    curr.remaining);
            curr = curr.next;
        } while (curr != head);
    }

    static void schedule(int quantum) {
        if (head == null || quantum <= 0) return;

        Map<Integer, Integer> completion = new HashMap<>();
        int time = 0;

        while (head != null) {
            Node curr = head;
            int execution = Math.min(quantum, curr.remaining);

            curr.remaining -= execution;
            time += execution;

            if (curr.remaining == 0) {
                completion.put(curr.id, time);
                remove(curr.id);
            } else {
                head = curr.next;
            }

            System.out.println("After round:");
            display();
        }

        int count = completion.size();
        double waiting = 0, turnaround = 0;

        for (Map.Entry<Integer, Integer> entry : completion.entrySet()) {
            NodeInfo info = processes.get(entry.getKey());
            int tat = entry.getValue();
            int wt = tat - info.burst;

            waiting += wt;
            turnaround += tat;
        }

        System.out.println("Average Waiting Time: " + waiting / count);
        System.out.println("Average Turnaround Time: " + turnaround / count);
    }

    static class NodeInfo {
        int burst;
        NodeInfo(int b) {
            burst = b;
        }
    }

    static Map<Integer, NodeInfo> processes = new HashMap<>();

    static void remove(int id) {
        if (head == null) return;

        if (head == tail && head.id == id) {
            head = tail = null;
            return;
        }

        Node prev = tail;
        Node curr = head;

        do {
            if (curr.id == id) {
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

    public static void main(String[] args) {
        add(1, 10, 1);
        processes.put(1, new NodeInfo(10));

        add(2, 5, 2);
        processes.put(2, new NodeInfo(5));

        add(3, 8, 1);
        processes.put(3, new NodeInfo(8));

        System.out.println("Initial Processes:");
        display();

        schedule(2);
    }
}
