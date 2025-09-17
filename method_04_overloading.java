public class method_04_overloading {
    static int add_int(int a, int b) {
        return a + b;
    }

    static double add_int(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        int res_1 = add_int(1, 2);
        double res_2 = add_int(30.5, 40.5887);
        System.out.print("int output is " + res_1 + "output of double is " + res_2);
    }
}
