package Arrays.FixedWindow;

public class FindMaxAverage_FixedWindow {
    public static void main(String[] args) {

        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;
        System.out.println(findMaxAverage(nums, k));
    }

    private static double findMaxAverage(int[] arr, int k) {


        int left = 0;
        double res = Double.NEGATIVE_INFINITY;
        double sum = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            if ((right - left) + 1 == k) {
                double ans = sum / k;
                if (ans > res) {
                    res = ans;
                }
                sum -= arr[left];
                left++;
            }

        }

        return res;

    }
}
