import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter hieght: ");
        int hieght = sc.nextInt();

        for (int i = 1; i <= hieght; i++) {
            for (int j = 1; j <= hieght; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}