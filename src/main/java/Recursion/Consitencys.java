package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Consitencys {
    public static void main(String[] args) {


        // print("abc", 0, "");
        int[] arr = {2,3,6,7,1,4,2};
//        System.out.println(count(arr, 0, 0, 2));

//        findOneSubsequence(arr, 0, 0, 2, new ArrayList<>());

        printSubset(arr, 0,"",0,5);

//        System.out.println(count(arr, 0, 0, 2));

//        printComb(5, 2, 1, new ArrayList<>());

    }

    private static void printComb(int n, int k, int start, List<Integer> path) {
        if (path.size() == k) {
            System.out.println(path);
            return;
        }


        for (int i = start; i <= n; i++) {
            path.add(i);

            printComb(n, k, i + 1, path);

            path.remove(path.size() - 1);


        }


    }


    private static void printSubset(int[] arr, int index, String path, int sum, int target) {
        if (index == arr.length) {
            if (sum == target) {
                System.out.println(path);
                return;
            }

            return;
        }


        printSubset(arr, index + 1, path + arr[index], sum + arr[index], target);

        printSubset(arr, index + 1, path, sum, target);


    }

    private static int countSum(int[] arr, int index, int sum, int target) {

        if (index == arr.length) {
            if (sum == target) {
                return 1;
            }
        }

        int take = count(arr, index + 1, sum + arr[index], target);

        int donTake = count(arr, index + 1, sum, target);

        return take + donTake;


    }


    private static boolean findOneSubsequence(int[] arr, int index, int sum, int target, List<Integer> path) {
        if (index == arr.length) {
            if (sum == target) {
                System.out.println(path);
                return true;
            } else {
                return false;
            }
        }

        path.add(arr[index]);
        boolean take = findOneSubsequence(arr, index + 1, sum + arr[index], target, path);
        path.remove(path.size() - 1);

        if (take) {
            return true;
        } else {
            return findOneSubsequence(arr, index + 1, sum, target, path);
        }

    }


    private static void print(String string, int index, String ans) {
        if (index == string.length()) {
            System.out.println(ans);
            return;
        }
        print(string, index + 1, ans + string.charAt(index)); // take
        print(string, index + 1, ans);//dont take
    }

    private static int count(int[] arr, int index, int sum, int target) {
        if (index == arr.length) {
            if (sum == target) {
                return 1;
            } else {
                return 0;
            }
        }


        return count(arr, index + 1, sum + arr[index], target) + count(arr, index + 1, sum, target);


    }


}
