import java.util.*;

public class plusone {
    public int[] plusOne(int[] digits) {

        int lengthh = (int) Math.pow(10, digits.length - 1);
        int temp = 0;
        for (int i = 0; i < digits.length; i++) {
            temp += digits[i] * lengthh;

            lengthh /= 10;

        }
        temp += 1;
        int size = String.valueOf(temp).length();
        System.out.println(size);
        System.out.println(temp);

        for (int j = size - 1; j >= 0; j--) {
            int numss = temp % 10;
            digits[j] = numss;
            temp /= 10;

        }
        return digits;
    }

    public static void main(String[] args) {

        plusone sol = new plusone();
        int[] digits = { 1, 2, 3 };
        int[] result = sol.plusOne(digits);

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
