package Arrays.BinarySearch;

public class SearchRotated {
    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 1, 2};
        int target = 4;

        System.out.println(find(arr, target));


    }


    static int find(int[] arr, int target) {


        int i = 0;
        int j = arr.length - 1;

        while (i <= j) {

            int mid = i + (j - i) / 2;
            if (arr[mid] == target) {
                return mid;
            }


            if (arr[i] <= arr[mid]) { //left is sorted

                if (arr[i] <= target && target < arr[mid]) {
                    j = mid - 1;

                } else {
                    i = mid + 1;
                }


            } else { // right is sorted
                if (arr[mid] < target && target <= arr[j]) {
                    i = mid + 1;

                } else {
                    j = mid - 1;
                }
            }
        }
        return -1;
    }


    static int practice(int[] arr, int target) {
        // Your implementation


        int res = -1;

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[left] <= arr[mid]) {
                //left half is sorted


                if (arr[left] <= target && target < arr[mid]) {

                    right = mid - 1;

                } else {
                    left = mid + 1;

                }


            } else {
                 //right half is sorted

                if (arr[mid] < target && target <= arr[right]) {

                    left = mid + 1;

                } else {
                    right = mid - 1;
                }

            }
        }
        return res;

    }


}
