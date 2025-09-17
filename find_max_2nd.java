
import java.util.*;

class find_max_2nd {
    public int thirdMax(int[] nums) {

        List<Integer> li = new ArrayList<>();
        for (int num : nums) {
            li.add(num);

        }
        Set<Integer> set = new TreeSet<>(li);
        List<Integer> sorted = new ArrayList<>(set);
        Collections.reverse(sorted);
        System.out.println(sorted);
        if (sorted.size() >= 3) {
            return sorted.get(2);
        } else {
            return sorted.get(0);
        }

    }

}
