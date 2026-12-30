package Recursion;

import java.util.ArrayList;
import java.util.List;

public class GenerateCombination {
    public static void main(String[] args) {

        int n = 4;
        int k = 3;

        print(n, 1, new ArrayList<>(), k);

    }


    private static void print(int n, int start, List<Integer> path, int k) {
        if (path.size() == 3) {
            System.out.println(path);
            return;
        }


        for (int i = start; i <= n; i++) {
            path.add(i);
            print(n, i + 1, path, k);

            path.remove(path.size() - 1);
        }
    }
}
