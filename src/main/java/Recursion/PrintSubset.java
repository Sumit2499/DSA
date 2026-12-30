package Recursion;

import java.util.ArrayList;
import java.util.List;

public class PrintSubset {
    public static void main(String[] args) {


        int[] arr = {1, 2, 3};

        printSubset(arr, 0, 0, 2, new ArrayList<>());

    }


    private static void printSubset(int[] arr, int index, int sum, int target, List<Integer> path) {
        if (index == arr.length) {
            System.out.println(path);
            return;
        }


        path.add(arr[index]);
        printSubset(arr, index + 1, sum + arr[index], target, path);
        path.remove(path.size() - 1);

        printSubset(arr, index + 1, sum, target, path);


    }
}
