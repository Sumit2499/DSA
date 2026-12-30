package Arrays.VariableWindow;
//nums = [1, 2, 1, 1, 2, 2, 1]
//k = 2  ans =5


public class MaxSubArrayWithK_Odd {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 1, 2, 2, 1};
        int k = 2;

        System.out.println(maxSubArray(arr,k));

    }


    private static int maxSubArray(int[] arr, int k) {

        int left = 0;
        int res = Integer.MIN_VALUE;
        int count = 0;


        for (int right = 0; right < arr.length; right++) {

            if (arr[right] % 2 != 0) {
                count++;
            }

            while (count > k) {
                if (arr[left] % 2 != 0) {
                    count--;
                }
                left++;
            }

            int ans = right - left + 1;

            if (ans > res) {
                res = ans;
            }

        }
        return res == Integer.MIN_VALUE ? 0 : res;
    }
}
