public class Main {

    public static void main(String[] args) {

        int[] sizes = {100, 500, 1000};

        int[] threadConfigurations = {2, 8, 16};

        int numberOfRuns = 5;

        System.out.println("==================================================");
        System.out.println("     STARTING MULTI-CONFIGURATION BENCHMARK       ");
        System.out.println("==================================================");
        System.out.println();

        for (int size : sizes) {

            int[][] A = MatrixGenerator.generateMatrix(size);
            int[][] B = MatrixGenerator.generateMatrix(size);

            System.out.println("==================================================");
            System.out.println("MATRIX SIZE: " + size + " x " + size);
            System.out.println("==================================================");

            System.out.println("--- Baseline (Sequential) Execution ---");
            double totalBaselineTime = 0;
            int[][] baselineResult = null;

            for (int run = 1; run <= numberOfRuns; run++) {
                long baselineStart = System.nanoTime();
                baselineResult = BaselineMultiplier.multiply(A, B);
                long baselineEnd = System.nanoTime();
                
                double runTime = PerformanceAnalyzer.calculateExecutionTime(baselineStart, baselineEnd);
                totalBaselineTime += runTime;
                System.out.printf("  Run #%d Baseline Time: %.4f ms\n", run, runTime);
            }
            double averageBaselineTime = totalBaselineTime / numberOfRuns;
            System.out.printf(">> Average Baseline Time: %.4f ms\n\n", averageBaselineTime);

            for (int numThreads : threadConfigurations) {

                System.out.println("--- Parallel Execution (Threads: " + numThreads + ") ---");
                double totalParallelTime = 0;
                int[][] parallelResult = null;

                for (int run = 1; run <= numberOfRuns; run++) {
                    long parallelStart = System.nanoTime();
                    parallelResult = RowParallelMultiplier.multiply(A, B, numThreads);
                    long parallelEnd = System.nanoTime();

                    double runTime = PerformanceAnalyzer.calculateExecutionTime(parallelStart, parallelEnd);
                    totalParallelTime += runTime;
                    System.out.printf("  Run #%d Parallel Time: %.4f ms\n", run, runTime);
                }

                double averageParallelTime = totalParallelTime / numberOfRuns;
                double speedup = averageBaselineTime / averageParallelTime;

                boolean isCorrect = ResultValidator.compareMatrices(baselineResult, parallelResult);

                System.out.println("  > Final Configuration Metrics:");
                System.out.printf("    Average Parallel Time: %.4f ms\n", averageParallelTime);
                System.out.printf("    Calculated Speedup   : %.4f x\n", speedup);
                System.out.println("    Validation Result    : " + (isCorrect ? "CORRECT" : "WRONG"));
                System.out.println();
            }
            System.out.println(); 
        }

        System.out.println("==================================================");
        System.out.println("             BENCHMARK COMPLETED                  ");
        System.out.println("==================================================");
    }
}