
import java.util.Scanner;

public class StockProfit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] price = new int[n];

        System.out.println("Enter stock prices:");

        for (int i = 0; i < n; i++) {
            price[i] = sc.nextInt();
        }

        int min = price[0];
        int profit = 0;
        int buy = 0, sell = 0;

        for (int i = 1; i < n; i++) {

            int current = price[i] - min;

            if (current > profit) {
                profit = current;
                buy = min;
                sell = price[i];
            }

            if (price[i] < min) {
                min = price[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + profit
                + " (Buy @ Rs " + buy + ", Sell @ Rs " + sell + ")");

        sc.close();
    }
}
