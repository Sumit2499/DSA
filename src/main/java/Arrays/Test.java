package Arrays;


import java.util.HashMap;

public class Test {
    public static void main(String[] args) {

        int[] arr = {1, -1, 2, -2, 3};
        int target = 3;
        System.out.println(find(arr,target));
    }

    static private int find(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();


        map.put(0, 1);
        int count = 0;
        int currentSum = 0;

        for (int i = 0; i < arr.length; i++) {

            currentSum += arr[i];

            int needed = currentSum - target;

            if (map.containsKey(needed)) {
                count+=map.get(needed);
            }
            map.put(currentSum, map.getOrDefault(currentSum, 0) + 1);
        }

        return count;

    }
}
