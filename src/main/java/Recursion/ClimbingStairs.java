package Recursion;

//Climbing Stairs (1,2)
public class ClimbingStairs {
    public static void main(String[] args) {

        System.out.println(climb(4));
    }

    private static int climb(int n) {

        if (n==0){
            return 1;
        }
        if (n==1){
            return 1;
        }


        return climb(n - 1) + climb(n - 2);


    }
}
