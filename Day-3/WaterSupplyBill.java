import java.util.Scanner;

public class WaterSupplyBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage: ");
        double waterUsage = sc.nextDouble();

        double usageCharge = 0;
        double rebate = 0;
        double levy = 0;
        double totalBill;

        if (waterUsage < 0) {
            System.out.println("Invalid Usage!");
            sc.close();
            return;
        }

        if (waterUsage <= 20) {
            usageCharge = waterUsage * 15;
        }
        else if (waterUsage <= 50) {
            usageCharge = (20 * 15) + (waterUsage - 20) * 28;
        }
        else {
            usageCharge = (20 * 15) + (30 * 28)
                        + (waterUsage - 50) * 42;
        }

        if (waterUsage < 15) {
            rebate = 100;
        }

        if (waterUsage > 60) {
            levy = usageCharge * 12 / 100;
        }

        totalBill = usageCharge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f", usageCharge);

        if (rebate > 0) {
            System.out.printf(" | Rebate: Rs %.2f", rebate);
        }

        if (levy > 0) {
            System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        }

        System.out.printf(" | Total: Rs %.2f%n", totalBill);

        sc.close();
    }
}

