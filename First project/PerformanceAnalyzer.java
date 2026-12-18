public class PerformanceAnalyzer {

	//Calculate execution time in milliseconds

    public static double calculateExecutionTime(
            long startTime,
            long endTime) {

        return (endTime - startTime) / 1_000_000.0;
    }
}