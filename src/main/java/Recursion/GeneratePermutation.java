package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GeneratePermutation {
    public static void main(String[] args) {
        int[] arr = {1, 1,2};
        boolean[] used = new boolean[arr.length];
        List<Integer>path = new ArrayList<>();
        print(arr, new ArrayList<>(), used);

//        path.add(2);
//        used[1] = true;
//        printOnly(arr, path, used);


//        System.out.println(result(arr,0,new ArrayList<>()));

//        System.out.println(count(arr, new ArrayList<>(), used));
    }

    private static void printOnly(int[] arr, List<Integer> path, boolean[] used) {
        if (path.size() == arr.length) {
            System.out.println(path);
            return;
        }


        for (int i = 0; i < arr.length; i++) {
            if (!used[i]) {

                path.add(arr[i]);
                used[i] = true;

                printOnly(arr, path, used);


                path.remove(path.size() - 1);
                used[i] = false;

            }
        }

    }


    private static int count(int[] arr, List<Integer> path, boolean[] used) {
        if (path.size() == arr.length) {
            System.out.println(path);
            return 1;
        }
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (!used[i]) {

                path.add(arr[i]);
                used[i] = true;

                int res = count(arr, path, used);


                path.remove(path.size() - 1);
                used[i] = false;
                total += res;
            }
        }
        return total;
    }

    private static void print(int[] arr, List<Integer> path, boolean[] used) {

        if (path.size() == arr.length) {
            System.out.println(path);
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            if (!used[i]) {

                path.add(arr[i]);
                used[i] = true;

                print(arr, path, used);


                path.remove(path.size() - 1);
                used[i] = false;
            }

        }
    }


    private static List<List<Integer>> result(int[] arr, int index, List<Integer> path) {

        if (index == arr.length) {
            List<List<Integer>> list = new ArrayList<>();
            list.add(new ArrayList<>(path));
            return list;
        }

        List<List<Integer>> ans = new ArrayList<>();

        path.add(arr[index]);

        List<List<Integer>> take = result(arr, index + 1, path);

        path.remove(path.size() - 1);


        List<List<Integer>> dont = result(arr, index + 1, path);

        ans.addAll(take);
        ans.addAll(dont);

        return ans;
    }
}
