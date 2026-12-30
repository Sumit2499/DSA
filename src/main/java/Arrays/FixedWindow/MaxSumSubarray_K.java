package Arrays.FixedWindow;

public class MaxSumSubarray_K {

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(find(nums, k));

    }

    static int find(int[] arr, int k) {

        int sum = 0;
        int start = 0;
        int result = Integer.MIN_VALUE;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];



            if (end - start + 1 > k) {
                sum -= arr[start];
                start++;
            }

            if (end - start + 1 == k) {

                result = Math.max(sum, result);

            }
        }

        return result;
    }
}
