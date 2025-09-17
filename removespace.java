import java.util.Scanner;

public class removespace {

    static String[] remove_space(String str) {
        String[] words = str.split(" ");

        return words;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the word: ");
        String word = sc.nextLine();
        String[] result = remove_space(word);
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
        }

        sc.close();
    }
}