
import java.util.*;

public class Problem1 {
    static class Node {
        int roll, age;
        String name, grade;
        Node next;

        Node(int r, String n, int a, String g) {
            roll = r;
            name = n;
            age = a;
            grade = g;
        }
    }

    static Node head;

    static void insert(int r, String n, int a, String g, int pos) {
        Node temp = new Node(r, n, a, g);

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

    static void delete(int roll) {
        if (head == null) return;

        if (head.roll == roll) {
            head = head.next;
            return;
        }

        Node curr = head;
        while (curr.next != null && curr.next.roll != roll)
            curr = curr.next;

        if (curr.next != null)
            curr.next = curr.next.next;
    }

    static void search(int roll) {
        Node curr = head;

        while (curr != null) {
            if (curr.roll == roll) {
                System.out.println(curr.name + " " + curr.age + " " + curr.grade);
                return;
            }
            curr = curr.next;
        }
        System.out.println("Student not found");
    }

    static void update(int roll, String grade) {
        Node curr = head;

        while (curr != null) {
            if (curr.roll == roll) {
                curr.grade = grade;
                return;
            }
            curr = curr.next;
        }
        System.out.println("Student not found");
    }

    static void display() {
        Node curr = head;

        while (curr != null) {
            System.out.println(curr.roll + " " + curr.name + " " +
                    curr.age + " " + curr.grade);
            curr = curr.next;
        }
    }

    public static void main(String[] args) {
        insert(101, "Aman", 20, "A", 1);
        insert(102, "Riya", 19, "B", 2);
        insert(103, "Rahul", 21, "A", 3);

        display();

        search(102);
        update(102, "A+");
        delete(101);

        System.out.println("After operations:");
        display();
    }
}
