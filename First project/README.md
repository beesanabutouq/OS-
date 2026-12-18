# Multithreaded Matrix Multiplication with Performance Analysis

**Course:** ENCS3390 – Operating System Concepts, Second Semester 2025/26
**Programming Task 1** · Language: **Java** (OpenJDK 21)

Implementation and benchmark of several multithreaded strategies for multiplying square matrices, with an analysis of how the design choices (data layout, thread count, tiling) affect performance.

## Implemented Approaches

| # | Approach | Description |
|---|----------|-------------|
| 1 | **Baseline** | Standard single-threaded triple-nested loop. |
| 2 | **Row-wise** | Each thread computes a contiguous range of rows of the result matrix. |
| 3 | **Column-wise** | Each thread computes a contiguous range of columns of the result matrix. |
| 4 | **Block (tiled)** | Rows are split between threads; inside each thread the work is done in **32 × 32** tiles for better cache reuse. |

Each parallel approach is tested with **2, 8 and 16 threads** on **100×100, 500×500 and 1000×1000** matrices. Every configuration is run **5 times** and the average time is reported. Matrices are generated with fixed seeds for reproducibility, and (in Part 1) the parallel result is verified against the baseline.

## Project Structure

```
.
├── part1_baseline_rows/        # Baseline + Row-wise (with result validation)
│   ├── Main.java
│   ├── BaselineMultiplier.java
│   ├── RowParallelMultiplier.java
│   ├── RowTask.java
│   ├── MatrixGenerator.java
│   ├── ResultValidator.java
│   └── PerformanceAnalyzer.java
├── part2_columns_blocks/       # Column-wise and Block-wise (tiled)
│   ├── TaskThreeColumnWise.java
│   └── TaskFourBlockWise.java
└── report/
    └── OS_project .pdf         # Full report
```

## How to Run

**Requirements:** JDK 11 or newer.

**Part 1 – Baseline and Row-wise**
```bash
cd part1_baseline_rows
javac *.java
java Main
```

**Part 2 – Column-wise and Block-wise**
```bash
cd part2_columns_blocks
javac *.java
java TaskThreeColumnWise
java TaskFourBlockWise
```

Each program prints the time of every run, the average time and (in Part 1) the speedup and the validation result.

## Results

Measured on an Intel Core i5-7200U (2 physical cores / 4 logical), 8 GB RAM, Windows 10, OpenJDK 21. Times will differ on other machines.

**Speedup compared to the baseline**

| Size | Rows (2 / 8 / 16) | Columns (2 / 8 / 16) | Blocks (2 / 8 / 16) |
|------|-------------------|----------------------|---------------------|
| 100×100   | 1.55× / 1.81× / 1.89× | 1.34× / 1.73× / 1.74× | 0.74× / 2.48× / 1.57× |
| 500×500   | 2.73× / 3.29× / 3.20× | 1.00× / 3.01× / 3.61× | 2.86× / 4.16× / 3.99× |
| 1000×1000 | 1.64× / 1.45× / 1.39× | 0.87× / 0.81× / 0.78× | 4.27× / 4.98× / 4.95× |

**Key findings**
- **Block-wise** is the best strategy, reaching a peak speedup of **4.98×** (1000×1000, 8 threads). That is higher than the 2 physical cores alone could give, so a large part of the gain comes from cache locality, not just parallelism.
- **Column-wise** is slower than the baseline on large matrices (0.78× with 16 threads) because of strided, cache-unfriendly memory access.
- **Row-wise** gives moderate, stable speedups thanks to Java's row-major array layout.
- On small matrices, thread creation and context-switching overhead limit the gains; going beyond the number of physical cores brings little benefit.

The full methodology, tables and discussion are in the [project report](report/OS_project%20.pdf).

## Notes
- Part 1 uses `int` matrices (values 0–9); Part 2 uses `double` matrices.
- Part 1 uses a thread pool (`ExecutorService`); Part 2 uses `Thread` objects directly.

## Authors
- **Beesan Abutouq** – 1230819
- **Bayan Badwan** – 1230683

Birzeit University
