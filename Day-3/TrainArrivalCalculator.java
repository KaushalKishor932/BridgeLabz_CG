
import java.util.Scanner;

public class TrainArrivalCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int departureHour = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int departureMinute = sc.nextInt();

        System.out.print("Enter travel duration in minutes: ");
        int travelDuration = sc.nextInt();

        int totalMinutes = (departureHour * 60) + departureMinute + travelDuration;

        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalHour, arrivalMinute, daysAhead);

        sc.close();
    }
}
