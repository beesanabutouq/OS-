import java.util.Random;

public class MatrixGenerator {

    private static final int SEED = 42;// to take fixed result 
    
    private static final Random random = new Random(SEED);

    public static int[][] generateMatrix(int size) {

        int[][] matrix = new int[size][size];

        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {
                // Random numbers from 0 to 9
                matrix[i][j] = random.nextInt(10);
            }
        }

        return matrix;
    }
     //Print matrix in organized format
    public static void printMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.print(matrix[i][j] + "\t");
            }

            System.out.println();
        }
    }
}
