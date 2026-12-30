package Arrays.Prefix;


import java.util.HashMap;
import java.util.Map;

/**
 * 525. Contiguous Array
 * <p>
 * Given a binary array nums, return the maximum length of a contiguous subarray with an equal number of 0 and 1.
 * Example 1:
 * <p>
 * Input: nums = [0,1]
 * Output: 2
 * Explanation: [0, 1] is the longest contiguous subarray with an equal number of 0 and 1.
 * Example 2:
 * <p>
 * Input: nums = [0,1,0]
 * Output: 2
 * Explanation: [0, 1] (or [1, 0]) is a longest contiguous subarray with equal number of 0 and 1.
 * Example 3:
 * <p>
 * Input: nums = [0,1,1,1,1,1,0,0,0]
 * Output: 6
 * Explanation: [1,1,1,0,0,0] is the longest contiguous subarray with equal number of 0 and 1.
 */

public class MaxLengthOfEqual_0s_1s {

    public static void main(String[] args) {

        int[] arr = {0, 1, 1, 1, 1, 1, 0, 0, 0};
        System.out.println(find(arr));
        System.out.println(practice(arr));

    }

    private static int find(int[] arr) {

        int max = 0;
        int currPrefix = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);


        for (int right = 0; right < arr.length; right++) {

            if (arr[right] == 0) {
                currPrefix -= 1;
            } else {
                currPrefix += arr[right];
            }


            int needed = currPrefix - 0;

            if (map.containsKey(needed)) {
                int length = right - map.get(needed);
                max = Math.max(max, length);
            }

            if (!map.containsKey(currPrefix)) {
                map.put(currPrefix, right);
            }


        }

        return max;

    }

    static int practice(int[] arr) {


        int max = 0;
        int currentPrefix = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 0) {
                currentPrefix -= 1;
            } else {
                currentPrefix += arr[i];
            }

            if (map.containsKey(currentPrefix)) {
                int length = i - map.get(currentPrefix);
                max = Integer.max(max, length);
            }

            map.put(currentPrefix, map.getOrDefault(currentPrefix, i));

        }
        return max;

    }
}
