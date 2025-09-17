import java.util.*;

public class degree_of_an_array {
  static int degrees(int[] nums) {
    int[] shor = Arrays.copyOf(nums, nums.length);
    Arrays.sort(shor);
    int maxNum = shor[0], currentNum = shor[0];
    int maxCount = 1, currentCount = 1;

    for (int i = 1; i < shor.length; i++) {
      if (shor[i] == currentNum) {
        currentCount++;
      } else {
        currentNum = shor[i];
        currentCount = 1;
      }
      if (currentCount > maxCount) {
        maxCount = currentCount;
        maxNum = currentNum;
      }
    }
    int minLen = nums.length;

    for (int i = 0; i < nums.length; i++) {
      int num = nums[i];
      int count = 0;
      for (int j = 0; j < nums.length; j++) {
        if (nums[j] == num) {
          count++;
        }
      }

      if (count == maxCount) {
        int first = -1, last = -1;
        for (int j = 0; j < nums.length; j++) {
          if (nums[j] == num) {
            if (first == -1)
              first = j;
            last = j;
          }
        }
        int length = last - first + 1;
        if (length < minLen) {
          minLen = length;
        }
      }
    }

    return minLen;

  }

  public static void main(String[] args) {
    degree_of_an_array sol = new degree_of_an_array();
    int[] nums = { 1, 2, 2, 3, 4, 1, };
    sol.degrees(nums);
  }
}
