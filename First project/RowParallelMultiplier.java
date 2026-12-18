
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class RowParallelMultiplier {

     //Multiply matrices using Row-wise Parallelism
    
    public static int[][] multiply(int[][] A,
                                   int[][] B,
                                   int numThreads) {

        int size = A.length;

        int[][] result = new int[size][size];

        // Create thread pool
        ExecutorService executor =
                Executors.newFixedThreadPool(numThreads);

        // Calculate rows per thread
        int rowsPerThread = size / numThreads;

        // Create and assign tasks
        for (int thread = 0; thread < numThreads; thread++) {

            int startRow = thread * rowsPerThread;

            int endRow;

            // Last thread handles remaining rows
            if (thread == numThreads - 1) {

                endRow = size;

            } else {

                endRow = startRow + rowsPerThread;
            }

            // Create task
            RowTask task =
                    new RowTask(
                            A,
                            B,
                            result,
                            startRow,
                            endRow
                    );

            // Submit task to thread pool
            executor.submit(task);
        }

        // Shutdown executor
        executor.shutdown();

        try {

            // Wait for all threads to finish
            executor.awaitTermination(
                    Long.MAX_VALUE,
                    TimeUnit.NANOSECONDS
            );

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        return result;
    }
}