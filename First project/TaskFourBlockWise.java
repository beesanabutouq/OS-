import java.util.Random;

public class TaskFourBlockWise {

    // Thread class for block-based (tiled) multiplication
    static class BlockThread extends Thread {

        private final double[][] firstMatrix;
        private final double[][] secondMatrix;
        private final double[][] resultMatrix;

        private final int startRow;
        private final int endRow;

        private final int blockSize;

        public BlockThread(
                double[][] firstMatrix,
                double[][] secondMatrix,
                double[][] resultMatrix,
                int startRow,
                int endRow,
                int blockSize
        ) {

            this.firstMatrix = firstMatrix;
            this.secondMatrix = secondMatrix;
            this.resultMatrix = resultMatrix;

            this.startRow = startRow;
            this.endRow = endRow;

            this.blockSize = blockSize;
        }

        @Override
        public void run() {

            int matrixSize = firstMatrix.length;

            // Iterate over blocks/tiles
            for (int blockRow = startRow; blockRow < endRow; blockRow += blockSize) {

                for (int blockColumn = 0; blockColumn < matrixSize; blockColumn += blockSize) {

                    for (int blockShared = 0; blockShared < matrixSize; blockShared += blockSize) {

                        // Multiply elements inside the current block
                        for (int row = blockRow;
                             row < Math.min(blockRow + blockSize, endRow);
                             row++) {

                            for (int column = blockColumn;
                                 column < Math.min(blockColumn + blockSize, matrixSize);
                                 column++) {

                                double sum = resultMatrix[row][column];

                                for (int sharedIndex = blockShared;
                                     sharedIndex < Math.min(blockShared + blockSize, matrixSize);
                                     sharedIndex++) {

                                    sum += firstMatrix[row][sharedIndex]
                                            * secondMatrix[sharedIndex][column];
                                }

                                resultMatrix[row][column] = sum;
                            }
                        }
                    }
                }
            }
        }
    }

    // Handles thread creation, execution, and timing
    public static double multiplyBlockWise(
            double[][] firstMatrix,
            double[][] secondMatrix,
            double[][] resultMatrix,
            int numberOfThreads,
            int blockSize
    ) throws InterruptedException {

        int matrixSize = firstMatrix.length;

        Thread[] threadList = new Thread[numberOfThreads];

        int rowsPerThread = matrixSize / numberOfThreads;

        long startTime = System.nanoTime();

        // Spawn and start threads
        for (int i = 0; i < numberOfThreads; i++) {

            int startRow = i * rowsPerThread;

            int endRow = (i == numberOfThreads - 1)
                    ? matrixSize
                    : (i + 1) * rowsPerThread;

            threadList[i] = new BlockThread(
                    firstMatrix,
                    secondMatrix,
                    resultMatrix,
                    startRow,
                    endRow,
                    blockSize
            );

            threadList[i].start();
        }

        // Wait for all threads to complete
        for (Thread t : threadList) {
            t.join();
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

        int blockSize = 32;

        System.out.println("=================================================================");
        System.out.println("                 (BLOCK-WISE PARALLELISM)");
        System.out.println("=================================================================");

        for (int size : matrixSizes) {

            System.out.printf(
                    "\n>>> CONFIGURATION: Matrix Size %d x %d | Block Size: %d <<<\n",
                    size,
                    size,
                    blockSize
            );

            System.out.println("-----------------------------------------------------------------");

            // Generate identical random matrices using fixed seeds
            double[][] firstMatrix = generateRandomMatrix(size, 12345L);

            double[][] secondMatrix = generateRandomMatrix(size, 67890L);

            for (int threads : threadCounts) {

                System.out.printf(
                        " [*] Execution with %d Threads:\n",
                        threads
                );

                double totalExecutionTime = 0;

                // Execute 5 runs for accuracy
                for (int run = 1; run <= 5; run++) {

                    // Fresh matrix per run
                    double[][] resultMatrix = new double[size][size];

                    double executionTime = multiplyBlockWise(
                            firstMatrix,
                            secondMatrix,
                            resultMatrix,
                            threads,
                            blockSize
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