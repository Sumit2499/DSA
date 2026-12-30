package Arrays.VariableWindow;

public class LongestOnes {
    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 0, 0, 1};
        int k = 2;

        System.out.println(find(arr, k));

    }


    static int find(int[] arr, int k) {
        int res = 0;
        int countZero = 0;


        int i = 0;

        for (int j = 0; j < arr.length; j++) {

            if (arr[j] == 0) {
                countZero++;
            }

            while (countZero > k) {
                if (arr[i] == 0) {
                    countZero--;
                }
                i++;
            }

            res = Math.max(j - i + 1, res);


        }


        return res;
    }
}
