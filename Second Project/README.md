# Banker's Algorithm – Deadlock Avoidance

**Course:** ENCS3390 – Operating System Concepts, Second Semester 2025/26
**Programming Task 2**

An interactive implementation of the **Banker's Algorithm**. The program processes resource requests and releases dynamically and only grants a request if the system stays in a **safe state**, so deadlock is avoided.

## Features

- Reads the initial configuration from an input file: number of processes (N), number of resource types (M), the **MAX** matrix and the **AVAILABLE** vector. Initially nothing is allocated.
- Safety algorithm (`is_safe`) that finds a safe sequence if one exists.
- Request handling: a request is **denied** if it exceeds the process's maximum need, if the resources are not available, or if granting it would leave the system in an unsafe state. A granted request prints the safe sequence.
- Release handling: checks that `Release <= Allocation` and prints an error otherwise.
- `RUN` simulation: executes the processes in a safe sequence, releases each process's resources when it finishes, and prints the updated Available vector after each one.
- Graceful handling of invalid input (unknown commands, wrong number of values, invalid process IDs).

## Input File Format

```
N = 5
M = 4

MAX
7 5 3 4
3 2 2 2
9 0 2 2
2 2 2 2
4 3 3 3

AVAILABLE
10 8 6 4
```

## Commands

| Command | Description |
|---------|-------------|
| `RQ <pid> r1 r2 ... rm` | Request resources for a process. Example: `RQ 0 1 2 3 4` |
| `RL <pid> r1 r2 ... rm` | Release resources held by a process. Example: `RL 0 0 1 1 0` |
| `*` | Display the Available vector and the Max, Allocation and Need matrices |
| `RUN` | Simulate execution of all processes in a safe sequence |
| `EXIT` | Terminate the program |

## Example Session

```
Enter Command: RQ 0 1 2 3 4
Request Granted.
Safe Sequence: P0 P1 P2 P3 P4

Enter Command: RL 0 0 1 1 0
Resources released successfully.

Enter Command: RL 1 5 5 5 5
Invalid release request.

Enter Command: *
===================== SYSTEM STATE =====================
AVAILABLE: 9 7 4 0

Process   MAX        ALLOCATION   NEED
P0        7 5 3 4    1 1 2 4      6 4 1 0
P1        3 2 2 2    0 0 0 0      3 2 2 2
P2        9 0 2 2    0 0 0 0      9 0 2 2
P3        2 2 2 2    0 0 0 0      2 2 2 2
P4        4 3 3 3    0 0 0 0      4 3 3 3
```

## Project Structure

```
.
├── README.md
├── <source files>
├── <input file>            # e.g. input.txt
└── report/
    └── project2.pdf        # Report with the test cases
```

## How to Run

**Language:** <C / Java / Python>

```bash
<compile command, if needed>
<run command> <input file>
```

## Test Cases (see report)

1. Valid request that is granted
2. Request denied because of an unsafe state
3. Valid resource release
4. Invalid resource release
5. Multiple sequential requests and releases

The full test cases with screenshots are in the [project report](report/project2.pdf).

## Authors
- **Bayan Badwan** – 1230683
- **Beesan Abutouq** – 1230819

Birzeit University
