
import java.util.Scanner;

public class ChangeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter paid amount: Rs ");
        int paidAmount = sc.nextInt();

        System.out.print("Enter ticket fare: Rs ");
        int ticketFare = sc.nextInt();

        int changeAmount = paidAmount - ticketFare;

        if (changeAmount < 0) {
            System.out.println("Insufficient payment!");
        } else {
            System.out.println("Change Owed: Rs " + changeAmount);

            int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

            for (int note : denominations) {
                int count = changeAmount / note;

                if (count > 0) {
                    System.out.print(note + "x" + count + " | ");
                }

                changeAmount = changeAmount % note;
            }
        }

        sc.close();
    }
}
