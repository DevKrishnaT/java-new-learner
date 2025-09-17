import java.util.Scanner;

public class max_array_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter 5 numbers: ");
        int[] arr = new int[5];
        int n = arr.length;
        int temp = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int j = 0; j < n; j++) {

            if (arr[j] > temp) {
                temp = arr[j];
            }

        }
        System.err.println(temp);
    }
}
