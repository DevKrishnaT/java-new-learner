import java.util.Arrays;

public class logest_cm_prifix {
    public String common_prifx(String[] strs) {
        if (strs.length == 0) {
            return "";
        }
        if (strs.length == 1) {
            return strs[0]; 
        }
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length - 1];

        String lomg = "";
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) == last.charAt(i)) {
                lomg += String.valueOf(first.charAt(i));
            } else {
                break;
            }
        }

        return lomg;
    }

    public static void main(String[] args) {
        logest_cm_prifix sol = new logest_cm_prifix();
        String[] strs = { "flower", "flow", "flight" };
        sol.common_prifx(strs);
        System.out.println(Arrays.toString(strs));
    }
}
