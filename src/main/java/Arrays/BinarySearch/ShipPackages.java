package Arrays.BinarySearch;

/*A conveyor belt has packages that must be shipped from one port to another within days days.

The ith package on the conveyor belt has a weight of weights[i]. Each day, we load the ship with packages on the conveyor belt (in the order given by weights). We may not load more weight than the maximum weight capacity of the ship.

Return the least weight capacity of the ship that will result in all the packages on the conveyor belt being shipped within days days.



Example 1:

Input: weights = [1,2,3,4,5,6,7,8,9,10], days = 5
Output: 15
Explanation: A ship capacity of 15 is the minimum to ship all the packages in 5 days like this:
1st day: 1, 2, 3, 4, 5
2nd day: 6, 7
3rd day: 8
4th day: 9
5th day: 10

Note that the cargo must be shipped in the order given, so using a ship of capacity 14 and splitting the packages into parts like (2, 3, 4, 5), (1, 6, 7), (8), (9), (10) is not allowed.

 */
public class ShipPackages {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5; // find the capacit of ship required to transfer all the weights in 5 days

        System.out.println(shipWithinDays(arr,days));
        System.out.println(practice(arr,days));


    }

    static int shipWithinDays(int[] weights, int days) {

        int left = 0;
        int right = 0;
        for (int weight : weights) {
            left = Math.max(left, weight);// max package wight ship reuired to cary 1 by one
            right += weight; //will be max weight capacity of ship we can carry in one day
        }

        while (left < right) {

            int mid = left + (right - left) / 2;

            int curretLoad = 0;
            int requiredDays = 1;

            for (int wight : weights) {
                curretLoad += wight;

                if (curretLoad > mid) {
                    requiredDays++;
                    curretLoad = wight;
                }
            }

            if (requiredDays > days) {
                left = mid + 1;   // capacity too small  we can add more weight
            } else {
                right = mid;      // capacity works, try smaller
            }


        }
        return left;


    }

    static int practice(int[] weights, int days) {
        // Your implementation


        int left = 0;
        int right = 0;

        for (int i : weights) {
            left = Math.max(left, i);
            right += i;
        }


        while (left < right) {

            int mid = left + (right - left) / 2;

            int currentWeight = 0;
            int requiredDays = 1;

            for (int weight : weights) {

                if (currentWeight + weight > mid) {
                    requiredDays++;
                    currentWeight = weight;
                } else {
                    currentWeight += weight;
                }
            }

            if (requiredDays > days) {
                left = mid + 1;
            } else {
                right = mid;
            }


        }
        return left;
    }
}
