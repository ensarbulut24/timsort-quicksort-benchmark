package src;

import src.QuickSort.PivotStrategy;

public class SortTester {

	public static long runTimSort(int[] inputArray, String datasetName) {
		int[] arrayClone = inputArray.clone();

		long timerStart = System.currentTimeMillis();
		TimSort.sort(arrayClone);
		long timerEnd = System.currentTimeMillis();

		long timeDifference = timerEnd - timerStart;

		DataUtils.saveToFile(arrayClone, "timsort_" + datasetName + "_out.txt");

		return timeDifference;
	}

	public static long runQuickSort(int[] inputArray, String datasetName, PivotStrategy selectedStrategy) {
		int[] arrayClone = inputArray.clone();

		String strategyName = "";
		if (selectedStrategy == PivotStrategy.FIRST) strategyName = "first";
		else if (selectedStrategy == PivotStrategy.LAST) strategyName = "last";
		else if (selectedStrategy == PivotStrategy.MIDDLE) strategyName = "middle";
		else if (selectedStrategy == PivotStrategy.RANDOM) strategyName = "random";
		else if (selectedStrategy == PivotStrategy.MEDIAN) strategyName = "median";

		long startMillis = System.currentTimeMillis();
		QuickSort.sort(arrayClone, selectedStrategy);
		long endMillis = System.currentTimeMillis();

		DataUtils.saveToFile(arrayClone, "quicksort_" + strategyName + "_" + datasetName + "_out.txt");

		return (endMillis - startMillis);
	}
}
