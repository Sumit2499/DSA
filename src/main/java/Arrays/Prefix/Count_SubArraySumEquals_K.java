package Arrays.Prefix;

import java.util.HashMap;
import java.util.Map;

public class Count_SubArraySumEquals_K {
    public static void main(String[] args) {

        int[] arr = {1, -1, 2, -2, 3};
        int target = 3;
        System.out.println(find(arr, target));
        System.out.println(count(arr, target));
//        practice();
        System.out.println(practice2(arr,target));

    }

    public static int find(int[] arr, int target) {

        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int currPrefix = 0;

        for (int right = 0; right < arr.length; right++) {

            currPrefix += arr[right];

            int needed = currPrefix - target;

            if (map.containsKey(needed)) {
                count += map.get(needed);
            }

            map.put(currPrefix, map.getOrDefault(currPrefix, 0) + 1);

        }

        return count;
    }


    static int count(int[] arr, int k) {
        int count = 0;

        int currentPrefix = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);


        for (int i = 0; i < arr.length; i++) {

            currentPrefix += arr[i];

            int needed = currentPrefix - k;

            if (map.containsKey(needed)) {
                count += map.get(needed);
            }

            map.put(currentPrefix, map.getOrDefault(currentPrefix, 0) + 1);

        }
        return count;
    }

    static void practice() {
        int[] arr = {3, 1, -1, 2, 3, -2, 2};
        int k = 5;

        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int currentPrefix = 0;
        for (int i = 0; i < arr.length; i++) {

            currentPrefix += arr[i];
            System.out.print(currentPrefix + ",");

            int needed = currentPrefix - k;

            if (map.containsKey(needed)) {
                count += map.get(needed);
            }

            map.put(currentPrefix, map.getOrDefault(currentPrefix, 0) + 1);

        }
        System.out.println();
        System.out.println(count);


    }


    static int practice2(int[] arr, int k) {

        int currentPrefix = 0;
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);


        for (int i = 0; i < arr.length; i++) {

            currentPrefix += arr[i];

            int needed = currentPrefix - k;

            if (map.containsKey(needed)) {
                count += map.get(needed);
            }

            map.put(currentPrefix, map.getOrDefault(currentPrefix, 0) + 1);
        }

        return count;
    }

}
