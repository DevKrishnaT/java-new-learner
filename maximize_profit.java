public class maximize_profit {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int tempprice = 0;

        int finprice = 0;
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            if (min >= prices[i]) {
                min = prices[i];
            } else {
                tempprice = prices[i] - min;

                if (tempprice >= finprice) {
                    finprice = tempprice;
                }

            }

        }
        if (finprice > maxProfit) {
            return finprice;
        } else {
            return maxProfit;
        }

    }

    public static void main(String[] args) {
        maximize_profit sol = new maximize_profit();
        int[] prices = { 7, 6, 5, 4, 3, 2, 1 };
        System.out.println(sol.maxProfit(prices));
    }
}
