package Arrays.TwoPointer;

public class Stock {
    public static void main(String[] args) {
        int []arr= {7,1,5,3,6,4};
        System.out.println(maxProfit(arr));

    }
    private static int maxProfit(int[] prices) {

        int max=Integer.MIN_VALUE;
        int left=0;

        for(int right=0; right<prices.length; right++ ){

            int res = prices[right] - prices[left];

            if(res < 0){
                left=right;
            }else{
                if(res>max){
                    max=res;
                }
            }
        }

        return max;

    }
}
