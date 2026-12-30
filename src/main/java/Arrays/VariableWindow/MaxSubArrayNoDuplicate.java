package Arrays.VariableWindow;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

//nums = [1, 2, 3, 1, 2, 3, 4]
// 4
public class MaxSubArrayNoDuplicate {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1, 2, 3, 4};

        System.out.println(longestDistinct(arr));


    }


    private static int longestDistinct(int[] arr) {

        Map<Integer, Integer> map = new HashMap<>();
        int left = 0;
        int res = Integer.MIN_VALUE;


        for (int right = 0; right < arr.length; right++) {

            if (map.containsKey(arr[right])) {
                map.put(arr[right], map.get(arr[right]) + 1);
            } else {
                map.put(arr[right], 1);
            }


            while (map.get(arr[right]) > 1) {


                map.put(arr[left], map.get(arr[left]) - 1); // removing left from lap and window
                left++;
            }

            int len = right - left + 1;
            if (len > res) {
                res = len;
            }

        }

        System.out.println(Arrays.toString(arr));

        return res == Integer.MIN_VALUE ? 0 : res;
    }
}
