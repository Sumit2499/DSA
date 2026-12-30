package Arrays.Prefix;

import java.util.HashMap;
import java.util.Map;

public class SubArraySumEqualsK {
    public static void main(String[] args) {
        int[] arr = {1, -1, 5, -2, 3};
        int target = 6;
        find(arr, 3);
    }


    private static void find(int[] arr, int target) {

//        int[] prefix = new int[arr.length + 1];
//        prefix[0] = 0;

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int currentPrefix = 0;


        for (int right = 0; right < arr.length; right++) {
            currentPrefix += arr[right];

            int needed = currentPrefix - target;

            if (map.containsKey(needed)) {
                int index = map.get(needed) + 1;
                System.out.println("index from " + index + " to " + right);
            }

            if (!map.containsKey(currentPrefix)) {
                map.put(currentPrefix, right);
            }


        }
    }

    public int maximumLengthSubstring(String s) {


        int left=0;
        Map<Character,Integer> map =  new HashMap<>();

        int res=0;


        for(int right=0; right<s.length(); right++){

            map.put(s.charAt(right),map.get(s.charAt(right)) +1 );


            while(map.containsKey(s.charAt(right)) && map.get(s.charAt(right)) > 2){

                if(s.charAt(left) == s.charAt(right) ){
                    map.put(s.charAt(right),map.get(s.charAt(right)) -1 );
                }
                left++;

            }

            int ans = right -left +1 ;
            if (ans>res){
                res= ans;
            }

        }

        return res;

    }



}
