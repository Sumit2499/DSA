package Recursion;

public class CountSubsequences {

    public static void main(String[] args) {
        int[] arr = {1, 2, 1};
        int target = 2;

        System.out.println(count(arr, 0, 0, target));
    }

    private static int count(int[] arr, int index, int sum, int target) {
       if (index==arr.length){
           if (sum == target){
               return 1;
           }
           return 0 ;
       }



        int left = count(arr, index + 1, sum, target);    //dont take
        int right = count(arr, index + 1, sum+arr[index], target);    //take

        return left+right;
    }
}
