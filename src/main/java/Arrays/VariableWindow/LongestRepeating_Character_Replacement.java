package Arrays.VariableWindow;

/*
You are given a string s and an integer k.
You can choose any character of the string and change it to any other uppercase English character.
You can perform this operation at most k times.
Return the length of the longest substring containing the same letter you can get after performing the above operations.
**/


import java.util.HashMap;
import java.util.Map;

public class LongestRepeating_Character_Replacement {
    public static void main(String[] args) {

        String s = "AABABBA";
        int k = 1;
        //output 4

        System.out.println(find(s, 1));

    }

    public int characterReplacement(String s, int k) {


        int left = 0;
        int res = Integer.MIN_VALUE;
        Map<Character, Integer> map = new HashMap<>();

        int maxfreq = 0;


        for (int right = 0; right < s.length(); right++) {


            if (map.containsKey(s.charAt(right))) {
                int freq = map.get(s.charAt(right)) + 1;
                map.put(s.charAt(right), freq);

                maxfreq = Math.max(maxfreq, freq);

            } else {
                map.put(s.charAt(right), 1);
                maxfreq = Math.max(maxfreq, 1);
            }

            while ((right - left + 1) - maxfreq > k) {


                int freq = map.get(s.charAt(left));
                map.put(s.charAt(left), freq - 1);

                left++;
            }


            int ans = right - left + 1;
            if (ans > res) {
                res = ans;
            }
        }

        return res;

    }


    static int find(String string, int k) {

        int res = 0;
        int i = 0;
        int maxFrequency = 0;
        int replacement = 0;
        Map<Character, Integer> map = new HashMap<>();


        for (int j = 0; j < string.length(); j++) {

            if (map.containsKey(string.charAt(j))) {
                map.put(string.charAt(j), map.get(string.charAt(j)) + 1);
            } else {
                map.put(string.charAt(j), 1);
            }

            maxFrequency = Math.max(maxFrequency, map.get(string.charAt(j)));

            replacement = (j - i + 1) - maxFrequency;

            while (replacement > k) {
                map.put(string.charAt(i), map.get(string.charAt(i)) - 1);
                i++;
                replacement = (j - i + 1) - maxFrequency;
            }

            res = Math.max(j - i + 1, res);


        }
        return res;
    }
}
