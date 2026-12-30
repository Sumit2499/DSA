package Arrays.TwoPointer;

import java.util.Arrays;

public class MoveZero {
    public static void main(String[] args) {
        int[] nums = {1, 0, 1, 0, 1};

//        move(nums);
//        System.out.println(Arrays.toString(nums));

//        chatgpt(nums);
//        System.out.println(Arrays.toString(nums));
        practice(nums);


    }

    private static void move(int[] arr) {
        int slow = 0;
        int fast = slow + 1;

        for (int i = 0; i < arr.length; i++) {

            while (slow < arr.length - 1 && arr[slow] != 0) {
                slow++;
                fast = slow + 1;
            }

            while (fast < arr.length - 1 && arr[fast] == 0) {
                fast++;
            }

            if (fast < arr.length && arr[slow] == 0 && arr[fast] != 0) {
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;

                slow++;
                fast++;
            }


        }


    }


    private static void chatgpt(int[] arr) {

        int slow = 0;


        for (int fast = 0; fast < arr.length; fast++) {

            if (arr[fast] != 0) {
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;

                slow++;
            }

        }
    }

    static void practice(int[] arr) {
        int slow = 0;

        for (int fast = 0; fast < arr.length; fast++) {

            if (arr[fast] != 0) {
                swap(arr, slow, fast);
                slow++;
            }
        }
    }

    static void swap(int[] arr, int x, int y) {
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;

    }
}
