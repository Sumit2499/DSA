package Recursion;

import java.util.Arrays;

class Fibonacci {
    public static void main(String[] args) {

        int n = 50;
        long[] dp = new long[n + 1];

        Arrays.fill(dp, -1);

        System.out.println(fibonacci(n, dp));

    }

    private static long fibonacci(int n, long[] dp) {

        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        long res = fibonacci(n - 1, dp) + fibonacci(n - 2, dp);
        dp[n] = res;

        return res;

    }
}