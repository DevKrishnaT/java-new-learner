public class subarray_max {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int temp = 0;
            if (nums[i] == k) {
                count++;
                continue;

            }
            System.out.println("first loop" + count);
            for (int j = i + 1; j < nums.length; j++) {
                temp += nums[i] + nums[j];
                System.out.println(temp);
                if (temp == k) {
                    count++;
                    System.out.println("sec loop" + count);

                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        subarray_max sol = new subarray_max();
        int[] nums = { 1, -1, 0 };
        int k = 0;
        int result = sol.subarraySum(nums, k);
        System.out.println("Result: " + result);
    }
}
