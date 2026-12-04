
import java.util.*;

public class Problem1 {

    public static void findSubarrays(int arr[]) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == 0) {
                System.out.println("Subarray: 0 to " + i);
            }

            if (map.containsKey(sum)) {
                for (int index : map.get(sum)) {
                    System.out.println("Subarray: " + (index + 1) + " to " + i);
                }
            }

            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, -3, 3, -1, -2};

        findSubarrays(arr);
    }
}
