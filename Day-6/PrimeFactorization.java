import java.util.Scanner;

public class PrimeFactorization {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int number = scanner.nextInt();

        int originalNumber = number;
        int divisor = 2;

        System.out.print("Prime Factors of " + originalNumber + ": [");

        boolean firstFactor = true;

        while (divisor * divisor <= number) {

            if (number % divisor == 0) {

                if (!firstFactor) {
                    System.out.print(", ");
                }

                System.out.print(divisor);

                firstFactor = false;

                number = number / divisor;

            } else {
                divisor++;
            }
        }

        // Print remaining prime factor
        if (number > 1) {

            if (!firstFactor) {
                System.out.print(", ");
            }

            System.out.print(number);
        }

        System.out.println("]");

        scanner.close();
    }
}

