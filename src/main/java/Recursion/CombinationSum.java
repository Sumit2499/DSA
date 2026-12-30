package Recursion;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    public static void main(String[] args) {

        int[] arr = {2, 3, 6, 7};

        print(arr, 0, 7,new ArrayList<>() ,0);

    }

    private static void print(int[] arr, int sum, int target, List<Integer> path,int start) {
        if (sum == target) {
            System.out.println(path);
            return;
        }
        if (sum > target) {
            return;
        }

        for (int i = start; i < arr.length; i++) {
            path.add(arr[i]);
            print(arr, sum+arr[i], target, path,i);

            path.remove(path.size() - 1);

        }


    }

}
