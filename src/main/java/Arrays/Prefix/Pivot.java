package Arrays.Prefix;

public class Pivot {
    public static void main(String[] args) {

    }

    static int find(int[] arr) {
        if (arr.length == 1) {
            return 0;
        }
        int[] prefix = new int[arr.length];
        int[] suffix = new int[arr.length];


        prefix[0] = arr[0];
        suffix[arr.length - 1] = arr[arr.length - 1];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        for (int i = arr.length - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            int left = 0;
            int right = 0;

            if (i != 0) {
                left = prefix[i - 1];
            }
            if (i != arr.length - 1) {
                right = suffix[i + 1];
            }


            if (left == right) {
                return i;
            }


        }

        return -1;
    }

    static int optimize(int arr[]) {

        if (arr.length == 1) {
            return 0;
        }
        int totalSum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }
        int leftToPivot = 0;
        int rightToPivot = 0;

        for (int i = 0; i < arr.length; i++) {

            rightToPivot = totalSum - leftToPivot - arr[i];


            if (rightToPivot == leftToPivot) {
                return i;
            }
            leftToPivot = leftToPivot + arr[i];

        }

        return -1;
    }
}
