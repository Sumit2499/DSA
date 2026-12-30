package Arrays.Kadane;

public class maxAbsoluteSum {
    public static void main(String[] args) {

    }

public int maxAbsoluteSum(int[] nums) {

        int maxSubarray = 0;
        int max =Integer.MIN_VALUE;
        int min =Integer.MAX_VALUE;
        int minSubarray =0;



        for(int i : nums){

           maxSubarray += i;

           maxSubarray = Math.max(maxSubarray,i);

           max = Math.max(max,maxSubarray);

           minSubarray+=i;
           minSubarray= Math.min(minSubarray,i);

            min = Math.min(minSubarray,min);
        }

        return Math.max(Math.abs(max),Math.abs(min));



    }
}
