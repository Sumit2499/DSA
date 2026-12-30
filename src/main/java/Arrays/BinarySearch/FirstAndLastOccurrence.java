package Arrays.BinarySearch;

import java.util.Arrays;

public class FirstAndLastOccurrence {

    public static void main(String[] args) {
        int[] arr = {2, 4, 4, 4, 4, 4, 7, 9};
        int target = 4;

        System.out.println(Arrays.toString(find(arr, target)));
    }

    static int[] find(int[] arr, int target) {
        // Your implementation

        int[] res = {-1, -1};

        int firstLeft = 0;
        int firstRight = arr.length - 1;

        int lastLeft=0;
        int lastRight = arr.length-1;


        while (firstLeft <= firstRight) {

            int mid = firstLeft + (firstRight - firstLeft) / 2;

            if (arr[mid] == target) {
                res[0] = mid;
                firstRight = mid - 1;
            } else if (target < arr[mid]) {
                firstRight = mid - 1;
            } else {
                firstLeft = mid + 1;
            }

        }

        while (lastLeft <= lastRight) {

            int mid = lastLeft + (lastRight - lastLeft) / 2;

            if (arr[mid] == target) {
                res[1] = mid;
                lastLeft = mid + 1;
            } else if (target < arr[mid]) {
                lastRight = mid-1;
            } else {
                lastLeft = mid + 1;
            }

        }

        return res;


    }
}
