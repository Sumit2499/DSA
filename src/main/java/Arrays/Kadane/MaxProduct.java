package Arrays.Kadane;

public class MaxProduct {

    public static void main(String[] args) {

        int[] arr = {2, 3, -2, 4};

        System.out.println(find(arr));


    }

    static int find(int[] arr) {

        int res = Integer.MIN_VALUE;
        int currentMax = 1;
        int currentMin = 1;


        for (int i = 0; i < arr.length; i++) {

            int maxTemp = currentMax;
            int minTemp = currentMin;

            currentMax = Math.max(arr[i],
                    Math.max(arr[i] * maxTemp,
                            arr[i] * minTemp));

            currentMin = Math.min(arr[i],
                    Math.min(arr[i] * maxTemp,
                            arr[i] * minTemp));

            res = Math.max(res, currentMax);


        }


        return res;


    }
}
