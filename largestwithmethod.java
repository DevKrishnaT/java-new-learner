import java.util.Scanner;

public class largestwithmethod {
    static int largest(int[] arr) {
        int temp = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > temp) {
                temp = arr[i];
            }

        }
        return temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.print("inter 5 number ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = largest(arr);
        System.out.print(ans);
        sc.close();
    }
}
