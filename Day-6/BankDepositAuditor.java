public class BankDepositAuditor {
    public static void main(String[] args) {

        int[] deposits = {500, 0, 1200, 99999, 300};

        int totalAmount = 0;

        for (int index = 0; index < deposits.length; index++) {

            int depositAmount = deposits[index];

            // Skip canceled deposit
            if (depositAmount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            // Stop audit on emergency code
            if (depositAmount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            // Add valid deposit
            totalAmount = totalAmount + depositAmount;
        }

        System.out.println("Audited Valid Total: Rs " + totalAmount);
    }
}

