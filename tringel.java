import java.util.Scanner;

public class tringel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the hight of triangle: ");
        int hight = sc.nextInt();

        for (int i = 0; i <= hight; i++) {
            for (int j = 1; j <= i; j++) {
                System.err.print("*");
            }
            System.out.println();
        }

    }
}
