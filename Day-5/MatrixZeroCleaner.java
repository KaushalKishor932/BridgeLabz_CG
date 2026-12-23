
import java.util.Scanner;

public class MatrixZeroCleaner {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matrix = new int[3][3];
        int[][] original = new int[3][3];

        // Input
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
                original[i][j] = matrix[i][j];
            }
        }

        // Check original matrix for zeros
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (original[i][j] == 0) {

                    // Make complete row zero
                    for (int k = 0; k < 3; k++) {
                        matrix[i][k] = 0;
                    }

                    // Make complete column zero
                    for (int k = 0; k < 3; k++) {
                        matrix[k][j] = 0;
                    }
                }
            }
        }

        // Print updated matrix
        for (int i = 0; i < 3; i++) {
            System.out.print("[");
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j]);
                if (j < 2) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }

        sc.close();
    }
}
