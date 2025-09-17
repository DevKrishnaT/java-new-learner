import java.util.Scanner;

public class kya_ap_karshktehai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("age batao: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("tum kar shkte ho");
        } else {
            System.out.println("nhi kar shkte police ajayegi");
        }
    }
}
