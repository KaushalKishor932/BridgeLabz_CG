
import java.util.Scanner;

public class SaddlePointFinder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Take rows and columns
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int columns = sc.nextInt();

        int[][] matrix = new int[rows][columns];

        // Step 2: Take matrix input
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                matrix[i][j] = sc.nextInt();
            }
        }

        boolean saddlePointFound = false;

        // Step 3: Check every row
        for (int i = 0; i < rows; i++) {

            // Assume first element is minimum
            int minimumValue = matrix[i][0];
            int minimumColumn = 0;

            // Step 4: Find minimum in current row
            for (int j = 1; j < columns; j++) {

                if (matrix[i][j] < minimumValue) {

                    minimumValue = matrix[i][j];
                    minimumColumn = j;
                }
            }

            // Step 5: Check unique row minimum
            boolean isRowMinimum = true;

            for (int j = 0; j < columns; j++) {

                if (j != minimumColumn &&
                    matrix[i][j] <= minimumValue) {

                    isRowMinimum = false;
                    break;
                }
            }

            // Step 6: Check column maximum
            boolean isColumnMaximum = true;

            for (int j = 0; j < rows; j++) {

                if (j != i &&
                    matrix[j][minimumColumn] >= minimumValue) {

                    isColumnMaximum = false;
                    break;
                }
            }

            // Step 7: Check both conditions
            if (isRowMinimum && isColumnMaximum) {

                System.out.println(
                    "Saddle Point: " + minimumValue +
                    " at (Row " + (i + 1) +
                    ", Col " + (minimumColumn + 1) + ")"
                );

                saddlePointFound = true;
            }
        }

        // Step 8: If no saddle point exists
        if (saddlePointFound == false) {

            System.out.println("No Saddle Point Found");
        }

        sc.close();
    }
}

