class pattern3 {
    public static void main(String[] args) {

        // Number of rows in the pattern
        int rows = 4;

        // Outer loop for each row
        for (int i = 1; i <= rows; i++) {

            // Prints spaces before stars
            for (int j = 1; j <= (i - 1) * 2; j++) {
                System.out.print(" ");
            }

            // Prints stars in each row
            for (int k = 1; k <= (rows - i + 1); k++) {
                System.out.print("*");
            }

            // Moves to the next line
            System.out.println();
        }
    }
}
