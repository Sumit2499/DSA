package Arrays.BinarySearch;

public class KokoEatingBananas {
    public static void main(String[] args) {

        int[] piles = {3, 6, 7, 11};
        int h = 8;

        System.out.println(practice(piles, h));

    }

    static int practice(int[] piles, int h) {
        // Your implementation

        int max = 0;
        for (int elem : piles) {
            max = Math.max(elem, max);
        }

        int left = 1;
        int right = max;


        while (left < right) {

            int mid = left + (right - left) / 2;  // here is mid is speed between 1 to 11; where we apply the binmary search to find speed of koko

            int hours = 0;

            for (int pile : piles) {
                hours += (pile + mid - 1) / mid;
            }

            if (hours > h) { // koko taking too much time need to increase the speed;
                left = mid + 1;
            } else { // hours<=k // Koko can eat these bananas in time but we can find way faster if any !
                right = mid; // because mid can be minimum speed
            }
        }

        return left;
    }
}
