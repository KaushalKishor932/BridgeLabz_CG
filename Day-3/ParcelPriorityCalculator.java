
import java.util.Scanner;

public class ParcelPriorityCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Is the parcel fragile? (true/false): ");
        boolean isFragile = sc.nextBoolean();

        System.out.print("Is the parcel perishable? (true/false): ");
        boolean isPerishable = sc.nextBoolean();

        System.out.print("Is the delivery express? (true/false): ");
        boolean isExpress = sc.nextBoolean();

        System.out.print("Enter delivery distance in km: ");
        int distance = sc.nextInt();

        int priorityScore = 0;

        if (isFragile) {
            priorityScore += 40;
        }

        if (isPerishable) {
            priorityScore += 50;
        }

        if (isExpress) {
            priorityScore += 30;
        }

        if (distance > 200) {
            priorityScore += 20;
        }

        String priorityTier;

        if (priorityScore >= 80) {
            priorityTier = "Tier-1 Urgent";
        } else if (priorityScore >= 40) {
            priorityTier = "Tier-2 Fast";
        } else {
            priorityTier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + priorityScore
                + " | Tier: " + priorityTier);

        sc.close();
    }
}
