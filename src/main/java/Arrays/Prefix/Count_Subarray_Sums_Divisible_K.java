package Arrays.Prefix;

import java.util.HashMap;
import java.util.Map;

public class Count_Subarray_Sums_Divisible_K {
    public static void main(String[] args) {

        int[] arr = {4, 5, 0, -2, -3, 1};
        int k = 5;
        System.out.println(find(arr, k));
        System.out.println(practice(arr,k));


    }

    static int find(int[] arr, int target) {


        int count = 0;
        int curPrefix = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);


        for (int right = 0; right < arr.length; right++) {

            curPrefix += arr[right];

            int needed = ((curPrefix % target) + target) % target;

            if (map.containsKey(needed)) {
                count += map.get(needed);
            }

            map.put(needed, map.getOrDefault(needed, 0) + 1);


        }

        return count;
    }

    static int practice(int[] arr, int k) {

        int count = 0;
        int currentPrefix = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            currentPrefix += arr[i];

            int remainder = currentPrefix % k;

            if (remainder<0){
                remainder+=k;
            }

            if (map.containsKey(remainder)) {
                count += map.get(remainder);
            }

            map.put(remainder, map.getOrDefault(remainder, 0) + 1);
        }
        return count;
    }
}
