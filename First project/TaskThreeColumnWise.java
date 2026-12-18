import java.util.Random;

public class TaskThreeColumnWise {

    // Thread class for calculating specific columns
    static class ColumnMultiplicationThread extends Thread {

        private final double[][] firstMatrix;
        private final double[][] secondMatrix;
        private final double[][] resultMatrix;

        private final int firstColumn;
        private final int lastColumn;
        private final int matrixSize;

        public ColumnMultiplicationThread(
                double[][] firstMatrix,
                double[][] secondMatrix,
                double[][] resultMatrix,
                int firstColumn,
                int lastColumn
        ) {

            this.firstMatrix = firstMatrix;
            this.secondMatrix = secondMatrix;
            this.resultMatrix = resultMatrix;

            this.firstColumn = firstColumn;
            this.lastColumn = lastColumn;

            this.matrixSize = firstMatrix.length;
        }

        @Override
        public void run() {

            // Compute assigned columns for all rows
            for (int row = 0; row < matrixSize; row++) {

                for (int column = firstColumn; column < lastColumn; column++) {

                    double sum = 0.0;

                    for (int sharedIndex = 0; sharedIndex < matrixSize; sharedIndex++) {

                        sum += firstMatrix[row][sharedIndex]
                                * secondMatrix[sharedIndex][column];
                    }

                    resultMatrix[row][column] = sum;
                }
            }
        }
    }

    // Handles thread creation, execution, and timing
    public static double executeColumnWiseMultiplication(
            double[][] firstMatrix,
            double[][] secondMatrix,
            double[][] resultMatrix,
            int numberOfThreads
    ) throws InterruptedException {

        int matrixSize = firstMatrix.length;

        Thread[] threadList = new Thread[numberOfThreads];

        int columnsPerThread = matrixSize / numberOfThreads;

        long startTime = System.nanoTime();

        // Spawn and start threads
        for (int threadNumber = 0; threadNumber < numberOfThreads; threadNumber++) {

            int firstColumn = threadNumber * columnsPerThread;

            int lastColumn = (threadNumber == numberOfThreads - 1)
                    ? matrixSize
                    : (threadNumber + 1) * columnsPerThread;

            threadList[threadNumber] = new ColumnMultiplicationThread(
                    firstMatrix,
                    secondMatrix,
                    resultMatrix,
                    firstColumn,
                    lastColumn
            );

            threadList[threadNumber].start();
        }

        // Wait for all threads to complete
        for (Thread thread : threadList) {
            thread.join();
        }

        long endTime = System.nanoTime();

        // Convert nanoseconds to milliseconds
        return (endTime - startTime) / 1_000_000.0;
    }

    // Generates a matrix with random values using a fixed seed
    public static double[][] generateRandomMatrix(int size, long seed) {

        Random random = new Random(seed);

        double[][] matrix = new double[size][size];

        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {

                matrix[row][col] = random.nextDouble() * 10.0;
            }
        }

        return matrix;
    }

    public static void main(String[] args) throws InterruptedException {

        // Project configuration parameters
        int[] matrixSizes = {100, 500, 1000};

        int[] threadCounts = {2, 8, 16};

        System.out.println("=================================================================");
        System.out.println("                (COLUMN-WISE PARALLELISM)");
        System.out.println("=================================================================");

        for (int size : matrixSizes) {

            System.out.printf(
                    "\n>>> CONFIGURATION: Matrix Size %d x %d <<<\n",
                    size,
                    size
            );

            System.out.println("-----------------------------------------------------------------");

            double[][] firstMatrix = generateRandomMatrix(size, 12345L);

            double[][] secondMatrix = generateRandomMatrix(size, 67890L);

            for (int threads : threadCounts) {

                System.out.printf(" [*] Execution with %d Threads:\n", threads);

                double totalExecutionTime = 0;

                // Execute 5 runs for accuracy
                for (int run = 1; run <= 5; run++) {

                    // Fresh matrix per run
                    double[][] resultMatrix = new double[size][size];

                    double executionTime =
                            executeColumnWiseMultiplication(
                                    firstMatrix,
                                    secondMatrix,
                                    resultMatrix,
                                    threads
                            );

                    totalExecutionTime += executionTime;

                    System.out.printf(
                            " └─ Run %d: %.3f ms\n",
                            run,
                            executionTime
                    );
                }

                // Calculate and print the final average time
                double averageTime = totalExecutionTime / 5.0;

                System.out.printf(
                        " >> AVERAGE TIME: %.3f ms <<\n\n",
                        averageTime
                );
            }

            System.out.println("=================================================================");
        }
    }
}