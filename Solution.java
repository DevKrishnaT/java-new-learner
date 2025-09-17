public class Solution {
    public void reverseString(char[] s) {
        int num = s.length - 1;
        for (int i = 0; i < s.length; i++) {
            if (num > i) {
                char temp = s[num];
                s[num] = s[i];
                s[i] = temp;
                num--;

            } else {
                String string = new String(s);
                System.out.println(string);
                break;
            }
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        char[] s = { 'H', 'a', 'n', 'n', 'a', 'h' };
        sol.reverseString(s);
    }
}
