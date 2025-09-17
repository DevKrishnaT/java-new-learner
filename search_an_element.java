import java.util.Scanner;

public class search_an_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter 5 numbers: ");
        int[] arr = new int[5];
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enter target  ");
        int element = sc.nextInt();
        for (int j = 0; j < n; j++) {
            if (arr[j] == element) {
                System.err.println(j);
            }
        }

    }
}
