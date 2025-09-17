import java.util.Scanner;

public class check_vowels {
    static int vowels_check(String str) {
        int count = 0;
        int leghth = str.length();
        for (int i = 0; i < leghth; i++) {
            char ch = str.charAt(i);
            if ("AEIOUaeiou".indexOf(ch) != -1) {
                count += 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string: ");
        String word = sc.nextLine();
        int count = vowels_check(word);
        System.err.println(count);
        sc.close();
    }
}
