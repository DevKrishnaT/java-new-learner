import java.util.Scanner;

class find_3max {
    public int thirdMax(int[] nums) {
        Scanner sc = new Scanner(System.in);
        int flag = 0;
        int num = 0;
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (j < nums.length - 1 && flag < 4) {
                for (j = i + 1; j < nums.length; j++) {
                    if (nums[i] != nums[j]) {
                        flag += 1;
                        num = nums[j];
                        System.out.println(num);
                        break;
                    }
                }
            } else {
                return num;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        find_3max sol = new find_3max();
        int[] nums = { 3, 2, 1 };
        System.out.println(sol.thirdMax(nums));
    }
}
