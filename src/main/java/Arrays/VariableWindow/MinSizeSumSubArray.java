package Arrays.VariableWindow;


//target = greater or equal to 7
//nums = [2,3,1,2,4,3]

public class MinSizeSumSubArray {
    public static void main(String[] args) {

        int target = 7;
        int[] arr = {2, 3, 1, 2, 4, 3};
    }

    private static int subArray(int[] arr, int target) {


        int left = 0;
        int sum = 0;
        int res = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];


            while (sum >= target) {


                int ans = right - left + 1;
                if (ans < res) {
                    res = ans;
                }
                sum -= arr[left];
                left++;
            }


        }
        return res == Integer.MAX_VALUE ? 0 : res;

    }
}
