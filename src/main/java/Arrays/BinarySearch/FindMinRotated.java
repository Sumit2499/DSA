package Arrays.BinarySearch;

public class FindMinRotated {
    public static void main(String[] args) {

        int[] arr = {3, 4, 5, 1, 2};


        System.out.println(findMin(arr));
        System.out.println(practice(arr));

    }

    static int findMin(int[] arr) {


        int i = 0;
        int j = arr.length - 1;


        while (i < j) {

            int mid = i + (j - i) / 2;

            if (arr[mid] > arr[j]) { // right is sorted
                i = mid + 1;

            } else { // left sorted
                j = mid;
            }
        }
        return arr[i];
    }

    static int practice(int[] arr) {

        // Your implementation


        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
          int  mid = left + (right - left) / 2;


            if (arr[mid] > arr[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }

        }

        return arr[left];
    }


}
