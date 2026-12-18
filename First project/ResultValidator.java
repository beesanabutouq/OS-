public class ResultValidator {

   // Compare two matrices to check if they are identical or not 

    public static boolean compareMatrices(int[][] matrix1, int[][] matrix2) {

        // Check dimensions first
        if (matrix1.length != matrix2.length ||
                matrix1[0].length != matrix2[0].length) {

            return false;
        }

        // Compare every element
        for (int i = 0; i < matrix1.length; i++) {

            for (int j = 0; j < matrix1[i].length; j++) {

                if (matrix1[i][j] != matrix2[i][j]) {

                    System.out.println("Mismatch found at position [" 
                            + i + "][" + j + "]");

                    return false;
                }
            }
        }

        return true;
    }
}