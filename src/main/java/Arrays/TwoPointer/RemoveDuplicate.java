package Arrays.TwoPointer;

import java.util.Arrays;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3, 3, 4};
        System.out.println(removeDuplicates(nums));

//        String s = ".,";
//        System.out.println(isPalindrome(s));

    }

    private static int removeDuplicates(int[] nums) {
        int slow = 0;

        for (int fast = 1; fast < nums.length; fast++) {

            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast];
            }


        }

        System.out.println(Arrays.toString(nums));

        return slow + 1;

    }


    public static boolean isPalindrome(String string) {

        String s = string.toLowerCase();
        int left = 0;
        int right = s.length() - 1;

        while (left <= right) {

            while (!Character.isLetterOrDigit(s.charAt(left)) && left < right) {
                left++;
            }

            while (!Character.isLetterOrDigit(s.charAt(right)) && left < right) {
                right--;
            }


            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return false;
            }


        }

        return true;

    }


}
