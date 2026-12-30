package Arrays.Kadane;

public class MaxSubArray {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println(find(arr));
        System.out.println(practice(arr));
    }

    static int find(int[] arr) {
        int curSum = 0;
        int max = Integer.MIN_VALUE;

        for (int i : arr) {

            curSum = Math.max(i, curSum + i);
            max = Math.max(max, curSum);
        }
        return max;

    }


    static int practice(int[] arr) {
        int max = 0;
        int currentSUm = 0;


        for (int i = 0; i < arr.length; i++) {

            currentSUm += arr[i];

            currentSUm = Math.max(currentSUm,arr[i]);

            max = Math.max(currentSUm,max);


        }


        return max;
    }
}
