package Arrays.FixedWindow;

import java.util.HashSet;
import java.util.Set;

public class ContainsNearbyDuplicate {
    public static void main(String[] args) {

        int[] nums = {1, 0, 1, 1};
        int k = 1;
        System.out.println(containsNearbyDuplicate(nums, k));

    }

    private static boolean containsNearbyDuplicate(int[] arr, int k) {


        int left = 0;
        Set<Integer> set = new HashSet<>();

        for (int right = 0; right < arr.length; right++) {

            if(set.contains(arr[right])){
                return true;
            }

            set.add(arr[right]);

            if (right-left>=k){
                set.remove(arr[left]);
                left++;
            }

        }
      return false;
    }
}
