package Arrays.VariableWindow;

//Longest Subarray With Sum ≤ K
//nums = [2, 1, 1, 2, 1]
//k = 4  output =3

public class MaxSubArrayWithSum {

    public static void main(String[] args) {

        int[] arr = {2, 1, 1, 2, 1};

        System.out.println(maxSubArray(arr, 4));
    }

    private static int maxSubArray(int[] arr, int k) {

        int left = 0;
        int sum = 0;
        int res = Integer.MIN_VALUE;


        for (int right = 0; right < arr.length; right++) {


            sum += arr[right];

            while (sum > k) {

                sum -= arr[left];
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
