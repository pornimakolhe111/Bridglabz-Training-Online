package Dec25;

public class StockPrice {
        public static void main(String[] args) {

            int[] price = {70, 15, 50, 30, 65, 40};

            int minPrice = price[0];
            int maxProfit = 0;

            int buyPrice = 0;
            int sellPrice = 0;

            for (int i = 1; i < price.length; i++) {

                int profit = price[i] - minPrice;

                if (profit > maxProfit) {
                    maxProfit = profit;
                    buyPrice = minPrice;
                    sellPrice = price[i];
                }

                if (price[i] < minPrice) {
                    minPrice = price[i];
                }
            }

            System.out.println("Best Trade Profit: Rs " + maxProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        }
    }

