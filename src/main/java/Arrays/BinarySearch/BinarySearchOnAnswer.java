package Arrays.BinarySearch;


/*
Koko loves to eat bananas. There are n piles of bananas, the ith pile has piles[i] bananas. The guards have gone and will come back in h hours.

Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas and eats k bananas from that pile. If the pile has less than k bananas, she eats all of them instead and will not eat any more bananas during this hour.

Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.

Return the minimum integer k such that she can eat all the bananas within h hours.



Example 1:

Input: piles = [3,6,7,11], h = 8
Output: 4

 */

public class BinarySearchOnAnswer {
    public static void main(String[] args) {
        int[] arr = {3, 6, 7, 11};
        int h = 8;

        System.out.println(minEatingSpeed(arr,h));

    }


    static int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        int right = 0;

        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left < right) {

            int mid = left + (right - left) / 2;  // here is mid is speed between 1 to 11; where we apply the binmary search to find speed of koko

            int hours = 0;

            for (int pile : piles) {
                hours += (pile + mid - 1) / mid;
            }

            if (hours > h) { // koko taking to muh time need to increase the speed;
                left = mid + 1;
            } else { // hours<=k // Koko can eat these bananas in time but we can find way faster if any !
              right = mid; // because mid can be minimum speed
            }
        }
        return left;

    }
}
