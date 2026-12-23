
import java.util.Scanner;

public class MaximumProfitStreak {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numberOfDays = scanner.nextInt();
        int[] dailyProfitLoss = new int[numberOfDays];

        for (int day = 0; day < numberOfDays; day++) {
            dailyProfitLoss[day] = scanner.nextInt();
        }

        int currentStreakSum = dailyProfitLoss[0];
        int maximumStreakSum = dailyProfitLoss[0];

        for (int day = 1; day < numberOfDays; day++) {

            currentStreakSum = Math.max(
                dailyProfitLoss[day],
                currentStreakSum + dailyProfitLoss[day]
            );

            maximumStreakSum = Math.max(
                maximumStreakSum,
                currentStreakSum
            );
        }

        System.out.println("Best Unbroken Streak Total: " + maximumStreakSum);

        scanner.close();
    }
}

