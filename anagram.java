import java.lang.reflect.Array;
import java.util.Arrays;

public class anagram {
    public boolean repeat(String s, String t) {
        char[] first = s.toCharArray();
        char[] sec = t.toCharArray();

        Arrays.sort(first);
        Arrays.sort(sec);
        if (first.length != sec.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (first[i] == sec[i]) {

            } else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        anagram sol = new anagram();
        String s = "anagram";
        String t = "nagaram";
        System.out.println(sol.repeat(s, t));
    }
}