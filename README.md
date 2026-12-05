# TimSort & QuickSort Performance Comparison

A Java benchmarking project that implements and compares **TimSort** (hybrid Merge Sort + Insertion Sort) against **QuickSort** across five different pivot selection strategies on 1,000,000-element integer datasets.

## Features

- **TimSort (`TimSort.java`)**: Hybrid divide-and-conquer implementation using Insertion Sort for subarrays up to `32` elements and Merge Sort to combine sorted runs.
- **QuickSort (`QuickSort.java`)**: In-place Lomuto partitioning with tail-call optimization (recursing on the smaller partition first to reduce call-stack depth) and five configurable pivot strategies:
  - `FIRST` — First element in the subarray
  - `LAST` — Last element in the subarray
  - `MIDDLE` — Middle element in the subarray
  - `RANDOM` — Randomly selected element in the subarray
  - `MEDIAN` — Median-of-three (`first`, `middle`, `last`)
- **Automated Benchmark Runner (`Main.java`, `SortTester.java`)**:
  - Clones each dataset before every run to ensure isolated measurements.
  - Times execution in milliseconds (`System.currentTimeMillis()`).
  - Gracefully catches `StackOverflowError` on pathological inputs and reports `OverFlow`.
  - Exports all 24 sorted results to `*_out.txt` files and prints a formatted ASCII comparison table.

## Datasets

Each algorithm/strategy is benchmarked on 4 datasets of **1,000,000** integers:

| Dataset | Source | Description |
| :--- | :--- | :--- |
| `random` | `random.txt` | 1,000,000 randomly generated integers (one per line) |
| `semi_ordered` | `semi_ordered.txt` | 1,000,000 partially sorted integers (one per line) |
| `increasing` | Generated in-memory | Strictly ascending integers (`1` to `1,000,000`) |
| `decreasing` | Generated in-memory | Strictly descending integers (`1,000,000` to `1`) |

> **Note:** Large input files (`random.txt`, `semi_ordered.txt`) and generated output files (`*_out.txt`) are excluded from version control via `.gitignore`. Place `random.txt` and `semi_ordered.txt` (one integer per line) in the project root before running.

## Project Structure

```text
TimSortandQuickSort/
├── src/
│   ├── module-info.java
│   └── src/
│       ├── Main.java         # Entry point, benchmark orchestration & summary table
│       ├── TimSort.java      # Hybrid Merge Sort + Insertion Sort (chunk size = 32)
│       ├── QuickSort.java    # QuickSort with 5 pivot strategies & tail-call optimization
│       ├── SortTester.java   # Timing wrapper and output file writer
│       └── DataUtils.java    # File I/O and ascending/descending dataset generators
├── .gitignore
├── LICENSE
└── README.md
```

## Getting Started

### Prerequisites

- **Java Development Kit (JDK) 17+** (configured with JavaSE-23 in Eclipse)

### Compile & Run

From the project root directory:

```bash
# Compile
javac -d bin src/module-info.java src/src/*.java

# Run (using Java module path)
java --module-path bin -m TimSortandQuickSort/src.Main
```

Or run via classpath:

```bash
java -cp bin src.Main
```

## Sample Output

```text
+------------------------------------------+
|   Tim Sort & Quick Sort Performance Test  |
+------------------------------------------+

random.txt loaded (1000000 elements)
semi_ordered.txt loaded (1000000 elements)
increasing array loaded (1000000 elements)
decreasing array loaded (1000000 elements)

+----------------------+----------+----------+----------+----------+
|              Performance Comparison Table (ms)                    |
+----------------------+----------+----------+----------+----------+
| Algorithm            |   Random |     Semi |     Inc. |     Dec. |
+----------------------+----------+----------+----------+----------+
| Tim Sort             |      ... |      ... |      ... |      ... |
| Quick Sort (First)   |      ... |      ... |      ... |      ... |
| Quick Sort (Last)    |      ... |      ... |      ... |      ... |
| Quick Sort (Middle)  |      ... |      ... |      ... |      ... |
| Quick Sort (Random)  |      ... |      ... |      ... |      ... |
| Quick Sort (Median)  |      ... |      ... |      ... |      ... |
+----------------------+----------+----------+----------+----------+

All tests completed. 24 output files generated.
```

## Complexity Overview

| Algorithm / Strategy | Best / Average | Worst Case | Space Complexity |
| :--- | :--- | :--- | :--- |
| **TimSort** (Hybrid) | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ |
| **QuickSort** (`FIRST` / `LAST`) | $O(n \log n)$ | $O(n^2)$ (on sorted/reverse data) | $O(\log n)$ stack |
| **QuickSort** (`MIDDLE` / `RANDOM` / `MEDIAN`) | $O(n \log n)$ | $O(n^2)$ (rare) | $O(\log n)$ stack |

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.
