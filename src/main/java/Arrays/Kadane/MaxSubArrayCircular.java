package Arrays.Kadane;

public class MaxSubArrayCircular {

    public static void main(String[] args) {

        int[] arr = {1, -2, 3, -2};

//        System.out.println(find(arr));


        int[] brr = {2, 3, -2, 4};
        System.out.println(find(brr));
        System.out.println(practice(brr));


    }

    static int maxProduct(int[] nums) {

        int max = Integer.MIN_VALUE;
        int curMax = 1;


        for (int right : nums) {

            curMax = Math.max(curMax, curMax * right);
            max = Math.max(max, curMax);


        }

        return max;

    }

    static int find(int[] arr) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        int curmax = 0;
        int curMin = 0;
        int total = 0;
        int res = 0;
        int circularMax = 0;

        for (int right : arr) {

            curmax = Math.max(right, curmax + right);
            max = Math.max(max, curmax);

            curMin = Math.min(right, right + curMin);
            min = Math.min(min, curMin);

            total += right;


        }

        if (max < 0) {
            return max;
        }

        circularMax = total - min;
        res = Math.max(max, circularMax);


        return res;


    }

    static int practice(int[] arr) {

        int maxSub = 0;
        int minSub = 0;
        int total = 0;

        int circular = 0;

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            total += arr[i];

            minSub += arr[i];
            maxSub += arr[i];

            minSub = Math.min(minSub, arr[i]);
            min = Math.min(min, minSub);

            maxSub = Math.max(maxSub, arr[i]);
            max = Math.max(max, maxSub);


        }
        circular = total - min;
        if (max < 0) {
            return max;
        }


        return Math.max(circular, max);

    }
}
