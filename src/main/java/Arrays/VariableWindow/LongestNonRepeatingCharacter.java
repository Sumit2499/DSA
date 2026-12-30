package Arrays.VariableWindow;

import java.util.HashSet;
import java.util.Set;

public class LongestNonRepeatingCharacter {

    public static void main(String[] args) {

        String str = "abcabcbb";
        System.out.println(find(str));
    }


    static int find(String string) {
        int count = 0;
        Set<Character> set = new HashSet<>();

        int i = 0;

        for (int j = 0; j < string.length(); j++) {

            while (set.contains(string.charAt(j))) {
                set.remove(string.charAt(i));
                i++;
            }
            set.add(string.charAt(j));

            count = Math.max(j - i + 1, count);

        }


        return count;
    }
}
