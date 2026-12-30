package Arrays.TwoPointer;

import java.util.HashMap;
import java.util.Map;

/*Example 1:

Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
Example 2:

Input: nums = [3,2,4], target = 6
Output: [1,2]**/


public class TwoSum_Unsorted {
    public static void main(String[] args) {

    }

    private static int[] twoSum(int[] nums, int target) {

        int[] res = new int[2];
        Map<Integer, Integer> map = new HashMap<>();


        int left = 0;


        for (int right = 0; right < nums.length; right++) {

            if (map.containsKey(nums[right])) {
                res[0] = map.get(nums[right]);
                res[1] = right;
            } else {
                int ans = target - nums[right];
                map.put(ans, right);
            }


        }
        return res;


    }

    static void find(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int sum = 0;

        while (left < right) {
            sum = arr[left] + arr[right];

            if (sum < target) {

                left++;
            } else if(sum>target) {
                right--;
            }else {
                System.out.println(arr[left]+" + "+arr[right]);
                break;
            }
        }
    }
}
