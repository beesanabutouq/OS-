public class BaselineMultiplier {

    //Multiply two matrices using the traditional single-threaded method

    public static int[][] multiply(int[][] A, int[][] B) {

        int size = A.length;

        int[][] result = new int[size][size];

        // Matrix multiplication
        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {

                for (int k = 0; k < size; k++) {

                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return result;
    }
}