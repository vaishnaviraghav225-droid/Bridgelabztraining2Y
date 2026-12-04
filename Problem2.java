
import java.util.*;

public class Problem2 {

    public static boolean checkPair(int arr[], int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            int rem = target - num;

            if (map.containsKey(rem)) {
                System.out.println("Pair: " + rem + ", " + num);
                return true;
            }

            map.put(num, 1);
        }

        return false;
    }

    public static void main(String[] args) {
        int arr[] = {10, 15, 3, 7};
        int target = 17;

        System.out.println(checkPair(arr, target));
    }
}
