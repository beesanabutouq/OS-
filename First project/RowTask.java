public class RowTask implements Runnable {

    // Input matrices
    private final int[][] A;
    private final int[][] B;

    // Result matrix
    private final int[][] result;

    // Row range assigned to this thread
    private final int startRow;
    private final int endRow;

    public RowTask(int[][] A,
                   int[][] B,
                   int[][] result,
                   int startRow,
                   int endRow) {

        this.A = A;
        this.B = B;
        this.result = result;

        this.startRow = startRow;
        this.endRow = endRow;
    }

     // Task executed by each thread

    public void run() {

        int size = A.length;

        // Calculate assigned rows only
        for (int i = startRow; i < endRow; i++) {

            for (int j = 0; j < size; j++) {

                for (int k = 0; k < size; k++) {

                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }
    }
}