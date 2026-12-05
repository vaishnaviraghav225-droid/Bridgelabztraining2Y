
import java.util.*;

public class Problem7 {
    static class Node {
        int id, age;
        String name;
        ArrayList<Integer> friends = new ArrayList<>();
        Node next;

        Node(int i, String n, int a) {
            id = i;
            name = n;
            age = a;
        }
    }

    static Node head;

    static void addUser(int id, String name, int age) {
        Node temp = new Node(id, name, age);
        temp.next = head;
        head = temp;
    }

    static Node find(int id) {
        Node curr = head;

        while (curr != null) {
            if (curr.id == id)
                return curr;
            curr = curr.next;
        }

        return null;
    }

    static void addFriend(int id1, int id2) {
        Node u1 = find(id1);
        Node u2 = find(id2);

        if (u1 != null && u2 != null && id1 != id2) {
            if (!u1.friends.contains(id2))
                u1.friends.add(id2);

            if (!u2.friends.contains(id1))
                u2.friends.add(id1);
        }
    }

    static void removeFriend(int id1, int id2) {
        Node u1 = find(id1);
        Node u2 = find(id2);

        if (u1 != null && u2 != null) {
            u1.friends.remove(Integer.valueOf(id2));
            u2.friends.remove(Integer.valueOf(id1));
        }
    }

    static void mutualFriends(int id1, int id2) {
        Node u1 = find(id1);
        Node u2 = find(id2);

        if (u1 == null || u2 == null) return;

        for (int id : u1.friends) {
            if (u2.friends.contains(id))
                System.out.println("Mutual Friend ID: " + id);
        }
    }

    static void displayFriends(int id) {
        Node user = find(id);

        if (user != null)
            System.out.println(user.friends);
    }

    static void search(String name, int id) {
        Node curr = head;

        while (curr != null) {
            if (curr.id == id || curr.name.equalsIgnoreCase(name))
                System.out.println(curr.id + " " + curr.name + " " + curr.age);

            curr = curr.next;
        }
    }

    static void countFriends() {
        Node curr = head;

        while (curr != null) {
            System.out.println(curr.name + ": " + curr.friends.size());
            curr = curr.next;
        }
    }

    public static void main(String[] args) {
        addUser(1, "Aman", 20);
        addUser(2, "Riya", 19);
        addUser(3, "Rahul", 21);
        addUser(4, "Neha", 20);

        addFriend(1, 2);
        addFriend(1, 3);
        addFriend(2, 3);
        addFriend(2, 4);

        displayFriends(1);
        mutualFriends(1, 2);

        countFriends();
        search("Riya", -1);

        removeFriend(1, 3);
    }
}
