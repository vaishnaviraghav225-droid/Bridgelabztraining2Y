
import java.util.Stack;

public class Problem2 {

    public static void sortStack(Stack<Integer> s) {
        if (s.isEmpty()) {
            return;
        }

        int temp = s.pop();

        sortStack(s);

        insertSorted(s, temp);
    }

    public static void insertSorted(Stack<Integer> s, int value) {
        if (s.isEmpty() || s.peek() <= value) {
            s.push(value);
            return;
        }

        int temp = s.pop();

        insertSorted(s, value);

        s.push(temp);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();

        s.push(30);
        s.push(10);
        s.push(50);
        s.push(20);
        s.push(40);

        sortStack(s);

        System.out.println("Sorted Stack: " + s);
    }
}
