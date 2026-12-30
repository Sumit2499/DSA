package Arrays.FixedWindow;

import java.lang.reflect.Array;
import java.util.*;

public class FirstNegative_SizeK {

    public static void main(String[] args) {
        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;
        System.out.println(Arrays.toString(findNegative(arr, k)));
    }

    static int[] findNegative(int[] arr, int k) {

        List<Integer> list = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();


        int i = 0;

        for (int j = 0; j < arr.length; j++) {

            if (arr[j] < 0) {
                queue.add(arr[j]);
            }

            if (j - i + 1 > k) {
                if (arr[i] < 0) {
                    queue.poll();
                }
                i++;

            }

            if (j - i + 1 == k) {
                if (queue.isEmpty()) {
                    list.add(0);
                } else {
                    list.add(queue.peek());
                }
            }

        }

        return list.stream().mapToInt(num -> num).toArray();
    }

}
