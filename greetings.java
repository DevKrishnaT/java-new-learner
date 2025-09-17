import java.util.Scanner;

public class greetings {
    public static void main(String[] args) {
        Scanner sun = new Scanner(System.in);
        System.out.println("enter your name ");
        String name = sun.nextLine();

        System.out.println("age bata be");
        int age = sun.nextInt();
        System.out.println("my name is " + name + " i am " + age + " year old");

    }
}
