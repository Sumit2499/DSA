package Recursion;

import java.util.ArrayList;
import java.util.List;

class Test {
    public static void main(String[] args) {
//        System.out.println(sumOfDigit(1234));
//        System.out.println(countDigit(123456789));
//        reverseString("SUMIT");
//        System.out.println(isPalindrom("satas"));
//
//
//        int[] arr = {4, 5, 2, 6, 7, 3, 4};
//        System.out.println(findMax(arr, 0, 0));
//        printSubsequence("abc", 0, "");

        int[] brr = {1, 2, 3};
//        printSubsetTarget(brr, 0, 5, 0, new ArrayList<>());
//        System.out.println(countSubsetTarget(brr, 0, 5, 0));
//        printSubset(brr,0,new ArrayList<>());
//        System.out.println(countSubset(brr,0));

//        printSubsequenceK("abcd", 0, 2, "");

//        generateCombination(4,2,1,new ArrayList<>());

        generatePermutation(brr,2,0,new boolean[brr.length+1],new ArrayList<>());
    }

    private static void generatePermutation(int []arr , int k,int start,boolean []used,List<Integer>ans){
        if (ans.size()==k){
            System.out.println(ans);
            return;
        }


        for (int i = 0; i <arr.length ; i++) {

            if (!used[i]){
                used[i]=true;
                ans.add(arr[i]);

                generatePermutation(arr,k,i,used,ans);

                used[i]=false;
                ans.remove(ans.size()-1);
            }

        }


    }


    private static void generateCombination(int n ,int k,int start,List<Integer>ans){

        if (ans.size()==k){
            System.out.println(ans);
            return;
        }


        for (int i = start; i <=n ; i++) {

            ans.add(i);
            generateCombination(n,k,i+1,ans);
            ans.remove(ans.size()-1);


        }


    }


    private static void printSubsequenceK(String string, int index, int k, String ans) {


        if (ans.length() == k) {
            System.out.println(ans);
            return;

        }

        if (ans.length() + (string.length() - index) < k) {
            return;
        }

        printSubsequenceK(string, index + 1, k, ans + string.charAt(index));
        printSubsequenceK(string, index + 1, k, ans);

    }

    private static int countSubset(int[] arr, int index) {
        if (index == arr.length) {
            return 1;
        }

        return countSubset(arr, index + 1) + countSubset(arr, index + 1);


    }

    private static void printSubset(int[] arr, int index, List<Integer> ans) {
        if (index == arr.length) {
            System.out.println(ans);
            return;
        }

        ans.add(arr[index]);
        printSubset(arr, index + 1, ans);
        ans.remove(ans.size() - 1);

        printSubset(arr, index + 1, ans);

    }


    private static void printSubsetTarget(int[] arr, int index, int target, int sum, List<Integer> ans) {


        if (sum > target) {
            return;
        }
        if (index == arr.length) {
            if (sum == target) {
                System.out.println(ans);
                return;
            }
            return;
        }
        ans.add(arr[index]);
        printSubsetTarget(arr, index + 1, target, sum + arr[index], ans);
        ans.remove(ans.size() - 1);

        printSubsetTarget(arr, index + 1, target, sum, ans);


    }

    private static int countSubsetTarget(int[] arr, int index, int target, int sum) {


        if (sum > target) {
            return 0;
        }
        if (index == arr.length) {
            if (sum == target) {
                return 1;
            }
            return 0;
        }

        int left = countSubsetTarget(arr, index + 1, target, sum + arr[index]);

        int right = countSubsetTarget(arr, index + 1, target, sum);

        return left + right;


    }


    private static void printSubsequence(String string, int index, String ans) {
        if (index == string.length()) {
            System.out.println(ans);
            return;
        }


        printSubsequence(string, index + 1, ans + string.charAt(index)); // take
        printSubsequence(string, index + 1, ans); // don't take


    }

    private static int sumOfDigit(int number) {
        if (number == 0) {
            return 0;
        }

        int res = sumOfDigit(number / 10);
        return res + (number % 10);


    }

    private static int countDigit(int number) {
        if (number == 0) {
            return 0;
        }


        return 1 + countDigit(number / 10);

    }


    private static void reverseString(String string) {
        if (string.isEmpty()) {
            return;
        }

        reverseString(string.substring(1));
        System.out.print(string.charAt(0));
    }


    private static boolean isPalindrom(String string) {

        if (string.length() == 1) {
            return true;
        }

        char c = string.charAt(0);
        char l = string.charAt(string.length() - 1);

        if (c == l) {
            return isPalindrom(string.substring(1, string.length() - 1));
        }
        return false;

    }

    private static int findMax(int[] arr, int index, int max) {
        if (index == arr.length) {
            return max;
        }

        if (arr[index] > max) {
            max = arr[index];
        }

        return findMax(arr, index + 1, max);


    }


}