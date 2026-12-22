
import java.util.Scanner;

public class ClockwiseMatrixRotation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take matrix size
        System.out.print("Enter matrix size: ");
        int size = sc.nextInt();

        int[][] matrix = new int[size][size];

        // Take matrix elements
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Step 1: Transpose the matrix
        for (int i = 0; i < size; i++) {

            for (int j = i + 1; j < size; j++) {

                int temp = matrix[i][j];

                matrix[i][j] = matrix[j][i];

                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse every row
        for (int i = 0; i < size; i++) {

            int left = 0;
            int right = size - 1;

            while (left < right) {

                int temp = matrix[i][left];

                matrix[i][left] = matrix[i][right];

                matrix[i][right] = temp;

                left++;
                right--;
            }
        }

        // Print rotated matrix
        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
