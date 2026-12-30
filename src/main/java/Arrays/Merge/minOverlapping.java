package Arrays.Merge;

import java.util.Arrays;

public class minOverlapping {

    public static void main(String[] args) {

    }


    static int remove(int[][] intervals) {
        int count = 0;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1])); // sort by end point

        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];

            if (current[1] > next[0]) {  //overlapping
                count++;
            }else {
                current = next;
            }


        }


        return count;
    }
}
