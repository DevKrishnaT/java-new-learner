class Solution {
    public int thirdMax(int[] nums) {
        int flag = 0;
        int value = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i != nums.length - 1) {
                for (int j = i + 1; j < nums.length; j++) {
                    if (flag != 3) {
                        if (nums[i] != nums[j]) {
                            flag += 1;
                            value = nums[j];
                            break;

                        }
                    } else {
                        return value;
                    }

                }
            }

        }
        return -1;
    }
}