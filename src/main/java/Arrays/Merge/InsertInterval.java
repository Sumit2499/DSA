package Arrays.Merge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertInterval {
    public static void main(String[] args) {

        int[][] arr = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[] newINterval = {4, 8};

        System.out.println(Arrays.deepToString(insertTest(arr, newINterval)));


    }

    private static int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> list = new ArrayList<>();

        int start = 0;
        int end = 1;


        for (int i = 0; i < intervals.length; i++) {
            int[] current = intervals[i];

            if (current[end] < newInterval[start]) {
                list.add(current);
            } else if (current[start] >= newInterval[start]) {

                newInterval[start] = current[start];
                newInterval[end] = Integer.max(current[end], newInterval[end]);


            } else {

            }

        }

        return list.toArray(new int[list.size()][]);
    }

    public int[][] insertt(int[][] intervals, int[] newInterval) {

        List<int[]> result = new ArrayList<>();
        int i = 0;
        int n = intervals.length;


        // Phase 1: Add intervals before newInterval
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;

        }


        // Phase 2: Merge overlapping intervals

        while (i < n && intervals[i][1] >= newInterval[0] && intervals[i][0] <= newInterval[1]) {

            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;

        }
        // Add the merged newInterval
        result.add(newInterval);


        // Phase 3: Add remaining intervals
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }


        return result.toArray(new int[result.size()][]);
    }


    private static int[][] insertTest(int[][] arr, int[] newInterval) {
        List<int[]> result = new ArrayList<>();


        int i = 0;
        int n = arr.length;

        while (i < n && arr[i][1] <= newInterval[0]) {
            result.add(arr[i]);
            i++;
        }


        while (i < n && arr[i][1] >= newInterval[0] && arr[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], arr[i][0]);
            newInterval[1] = Math.max(newInterval[1], arr[i][1]);
            i++;
        }

        result.add(newInterval);

        while (i < n) {
            result.add(arr[i]);
            i++;
        }


        return result.toArray(new int[result.size()][]);
    }
}
