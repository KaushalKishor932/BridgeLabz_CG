public class HollowDiamondPattern {
    public static void main(String[] args) {

        int halfHeight = 4;

        // Upper half
        for (int row = 1; row <= halfHeight; row++) {

            // Print starting spaces
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }

            // Print stars and inner spaces
            for (int column = 1; column <= (2 * row - 1); column++) {

                if (column == 1 || column == (2 * row - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

        // Lower half
        for (int row = halfHeight - 1; row >= 1; row--) {

            // Print starting spaces
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }

            // Print stars and inner spaces
            for (int column = 1; column <= (2 * row - 1); column++) {

                if (column == 1 || column == (2 * row - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
