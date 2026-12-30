package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrintSubsequence { //  backtracking question beacuse we have to print the number of subsequence
    public static void main(String[] args) {

        int[] arr = {1, 2, 1};
        int target = 2;

//        System.out.println(count(arr, 0, 0, target, new ArrayList<>()));

        countOne(arr, 0, 0, target, new ArrayList<>());
    }

    private static List<List<Integer>> count(int[] arr, int index, int sum, int target, ArrayList<Integer> ans) {

        if (index == arr.length) {
            if (sum == target) {
                List<List<Integer>> list = new ArrayList<>();
                list.add(new ArrayList<>(ans));
                return list;
            } else {
                return new ArrayList<>();
            }
        }
        List<List<Integer>> res = new ArrayList<>();

        ans.add(arr[index]); // add
        List<List<Integer>> take = count(arr, index + 1, sum + arr[index], target, ans);//recurse
        ans.remove(ans.size() - 1); //remove


        List<List<Integer>> donTake = count(arr, index + 1, sum, target, ans);

        res.addAll(take);
        res.addAll(donTake);

        return res;


    }



    private static boolean countOne(int[] arr, int index, int sum, int target, ArrayList<Integer> ans) {

        if (index == arr.length) {
            if (sum == target) {
                System.out.println(ans);
                return true;
            } else {
                return false;
            }
        }


        ans.add(arr[index]); // add
        boolean take = countOne(arr, index + 1, sum + arr[index], target, ans);//recurse
        ans.remove(ans.size() - 1); //remove

        if (take){
            return true;
        }else {
            boolean donTake = countOne(arr, index + 1, sum, target, ans);
            return donTake;
        }

    }


}
