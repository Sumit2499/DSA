package Recursion;

import java.util.ArrayList;
import java.util.List;

public class FindOneSubset {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};


        findOneSubset(arr, 0, 0, 2, new ArrayList<>());

    }

    private static boolean findOneSubset(int[] arr, int index, int sum, int target, List<Integer> path) {
        if (index == arr.length) {
            if (sum == target) {
                System.out.println(path);
                return true;
            } else {
                return false;
            }
        }

        path.add(arr[index]);
        boolean take = findOneSubset(arr, index + 1, sum + arr[index], target, path);
        path.remove(path.size() - 1);

        if (take) {
            return true;
        } else {
            return findOneSubset(arr, index + 1, sum, target, path);
        }

    }


    private static void combine( int n,int k,int start, List<Integer> path) {
        if (path.size()==k){
            System.out.println(path);
            return;
        }

        for (int i = start; i <=n ; i++) {
            path.add(i);
            combine(n,k,i+1,path);
            path.remove(path.size()-1);
        }



    }
}
