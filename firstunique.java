public class firstunique {
    public int firstaccur(String s) {
        if (s.length() == 1) {
            return 0;
        }
        int num = 2;
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < s.length(); j++) {
                if (i != j) {
                    if (s.charAt(i) == s.charAt(j)) {
                        num = 1;
                        break;
                    } else {
                        num = 0;

                    }

                }

            }
            if (num == 0) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        firstunique sol = new firstunique();
        String s = "lovelovez";
        System.out.println(sol.firstaccur(s));
    }
}