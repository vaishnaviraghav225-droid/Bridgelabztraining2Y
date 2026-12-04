
import java.util.*;

public class Problem4 {

    static class MyHashMap {
        LinkedList<int[]> map[];

        public MyHashMap() {
            map = new LinkedList[10];

            for (int i = 0; i < 10; i++) {
                map[i] = new LinkedList<>();
            }
        }

        public void put(int key, int value) {
            int index = key % 10;

            for (int pair[] : map[index]) {
                if (pair[0] == key) {
                    pair[1] = value;
                    return;
                }
            }

            map[index].add(new int[]{key, value});
        }

        public int get(int key) {
            int index = key % 10;

            for (int pair[] : map[index]) {
                if (pair[0] == key) {
                    return pair[1];
                }
            }

            return -1;
        }

        public void remove(int key) {
            int index = key % 10;

            for (int pair[] : map[index]) {
                if (pair[0] == key) {
                    map[index].remove(pair);
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        MyHashMap hm = new MyHashMap();

        hm.put(1, 100);
        hm.put(2, 200);
        hm.put(11, 300);

        System.out.println(hm.get(1));
        System.out.println(hm.get(2));
        System.out.println(hm.get(11));

        hm.remove(2);

        System.out.println(hm.get(2));
    }
}
