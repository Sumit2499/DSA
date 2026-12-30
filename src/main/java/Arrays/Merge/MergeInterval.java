package Arrays.Merge;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval {
    public static void main(String[] args) {

        int[][] intervals = {{8, 10}, {1, 3}, {2, 6}};
        System.out.println(Arrays.deepToString(find(intervals)));

        System.out.println(Arrays.deepToString(practice(intervals)));

    }


    static int[][] find(int[][] intervals) {

        List<int[]> list = new ArrayList<>();

        int start = 0;
        int end = 1;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            int[] next = intervals[i];

            if (current[end] >= next[start]) {
                // overlap
                current[end] = Math.max(current[end], next[end]);

            } else {
                list.add(current);
                current = next;
            }

        }

        list.add(current);

        return list.toArray(new int[list.size()][]);

    }

    static int[][] findPractice(int[][] intervals) {

        List<int[]> list = new ArrayList<>();

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            int[] next = intervals[i];

            if (next[0] <= current[1]) {

                current[1] = Integer.max(current[1], next[1]);
            } else {
                list.add(current);
                current = next;
            }

        }
        list.add(current);

        return list.toArray(new int[list.size()][]);
    }

    static int[][] practice(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[] current = intervals[0];
        List<int[]> list = new ArrayList<>();

        for (int i = 1; i < intervals.length; i++) {

            int[] next = intervals[i];

            if (current[1] >= next[0]) {
                current[0] = Math.min(current[0], next[0]);
                current[1] = Math.max(current[1], next[1]);


            } else {
                list.add(current);
                current = next;

            }

        }
        list.add(current);

        return list.toArray(new int[list.size()][]);


    }
}
