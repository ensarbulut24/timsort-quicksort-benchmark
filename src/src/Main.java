package src;

import src.QuickSort.PivotStrategy;

public class Main {

    public static void main(String[] args) {

        System.out.println("+------------------------------------------+");
        System.out.print("|   Tim Sort & Quick Sort Performance Test  |\n");
        System.out.println("+------------------------------------------+");
        System.out.println();

        int[] randomNumbers = DataUtils.readFromFile("random.txt");
        int[] semiOrderedNumbers = DataUtils.readFromFile("semi_ordered.txt");

        int dataSize = 1000000;
        int[] ascendingNumbers = DataUtils.createAscending(dataSize);
        int[] descendingNumbers = DataUtils.createDescending(dataSize);

        if (randomNumbers == null || semiOrderedNumbers == null) {
            System.out.println("ERROR: input files not found!");
            return;
        }

        System.out.println("random.txt loaded (" + randomNumbers.length + " elements)");
        System.out.println("semi_ordered.txt loaded (" + semiOrderedNumbers.length + " elements)");
        System.out.println("increasing array loaded (" + ascendingNumbers.length + " elements)");
        System.out.println("decreasing array loaded (" + descendingNumbers.length + " elements)");

        int[][] allDatasets = new int[4][];
        allDatasets[0] = randomNumbers;
        allDatasets[1] = semiOrderedNumbers;
        allDatasets[2] = ascendingNumbers;
        allDatasets[3] = descendingNumbers;

        String[] datasetNames = new String[4];
        datasetNames[0] = "random";
        datasetNames[1] = "semi_ordered";
        datasetNames[2] = "increasing";
        datasetNames[3] = "decreasing";

        long[][] performanceResults = new long[6][4];

        System.out.print("\n  Testing: Tim Sort\n  ~~~~~~~~\n");
        for (int initialIndex = 0; initialIndex < 4; initialIndex++) {
            long timeTaken = SortTester.runTimSort(allDatasets[initialIndex], datasetNames[initialIndex]);
            performanceResults[0][initialIndex] = timeTaken;
            System.out.printf("    %-18s : %d ms\n", datasetNames[initialIndex], timeTaken);
        }

        PivotStrategy[] strategyList = new PivotStrategy[5];
        strategyList[0] = PivotStrategy.FIRST;
        strategyList[1] = PivotStrategy.LAST;
        strategyList[2] = PivotStrategy.MIDDLE;
        strategyList[3] = PivotStrategy.RANDOM;
        strategyList[4] = PivotStrategy.MEDIAN;

        String[] strategyNames = new String[5];
        strategyNames[0] = "First";
        strategyNames[1] = "Last";
        strategyNames[2] = "Middle";
        strategyNames[3] = "Random";
        strategyNames[4] = "Median";

        for (int strategyIndex = 0; strategyIndex < strategyList.length; strategyIndex++) {
            System.out.print("\n  Testing: Quick Sort (" + strategyNames[strategyIndex] + ")\n  ~~~~~~~~\n");

            for (int dataIndex = 0; dataIndex < 4; dataIndex++) {
                try {
                    long executionTime = SortTester.runQuickSort(allDatasets[dataIndex], datasetNames[dataIndex], strategyList[strategyIndex]);
                    performanceResults[strategyIndex + 1][dataIndex] = executionTime;
                    System.out.printf("    %-18s : %d ms\n", datasetNames[dataIndex], executionTime);
                } catch (StackOverflowError stackError) {
                    performanceResults[strategyIndex + 1][dataIndex] = -1;
                    System.out.printf("    %-18s : StackOverflow!\n", datasetNames[dataIndex]);
                }
            }
        }

        String tableBorder = "+----------------------+----------+----------+----------+----------+";
        System.out.println();
        System.out.println(tableBorder);
        System.out.println("|              Performance Comparison Table (ms)                    |");
        System.out.println(tableBorder);
        
        System.out.printf("| %-20s | %8s | %8s | %8s | %8s |\n", "Algorithm", "Random", "Semi", "Inc.", "Dec.");
        System.out.println(tableBorder);

        String[] algorithmNames = new String[6];
        algorithmNames[0] = "Tim Sort";
        algorithmNames[1] = "Quick Sort (First)";
        algorithmNames[2] = "Quick Sort (Last)";
        algorithmNames[3] = "Quick Sort (Middle)";
        algorithmNames[4] = "Quick Sort (Random)";
        algorithmNames[5] = "Quick Sort (Median)";

        for (int rowIndex = 0; rowIndex < algorithmNames.length; rowIndex++) {
            System.out.printf("| %-20s |", algorithmNames[rowIndex]);
            for (int colIndex = 0; colIndex < 4; colIndex++) {
                long recordedTime = performanceResults[rowIndex][colIndex];
                if (recordedTime < 0) {
                    System.out.printf(" %8s |", "OverFlow");
                } else {
                    System.out.printf(" %8d |", recordedTime);
                }
            }
            System.out.print("\n");
        }

        System.out.println(tableBorder);
        System.out.print("\nAll tests completed. 24 output files generated.\n");
    }
}
