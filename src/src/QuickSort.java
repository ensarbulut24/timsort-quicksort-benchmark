package src;

import java.util.Random;

public class QuickSort {

	public enum PivotStrategy {
		FIRST, LAST, MIDDLE, RANDOM, MEDIAN
	}

	public static void sort(int[] mainArray, PivotStrategy chosenStrategy) {
		if (mainArray == null || mainArray.length <= 1) return;
		doQuickSort(mainArray, 0, mainArray.length - 1, chosenStrategy);
	}

	private static void doQuickSort(int[] workingArray, int startIndex, int endIndex, PivotStrategy chosenStrategy) {
		while (startIndex < endIndex) {
			int pivotPosition = part(workingArray, startIndex, endIndex, chosenStrategy);
			
			if (pivotPosition - startIndex < endIndex - pivotPosition) {
				doQuickSort(workingArray, startIndex, pivotPosition - 1, chosenStrategy);
				startIndex = pivotPosition + 1;
			} else {
				doQuickSort(workingArray, pivotPosition + 1, endIndex, chosenStrategy);
				endIndex = pivotPosition - 1;
			}
		}
	}

	private static int part(int[] myArray, int lowIndex, int highIndex, PivotStrategy chosenStrategy) {
		int pivotLocation = getPiv(myArray, lowIndex, highIndex, chosenStrategy);

		int tempValue = myArray[pivotLocation];
		myArray[pivotLocation] = myArray[highIndex];
		myArray[highIndex] = tempValue;

		int pivotValue = myArray[highIndex];
		int leftPointer = lowIndex - 1;

		for (int rightPointer = lowIndex; rightPointer < highIndex; rightPointer++) {
			if (myArray[rightPointer] <= pivotValue) {
				leftPointer++;
				int swapTemp = myArray[leftPointer];
				myArray[leftPointer] = myArray[rightPointer];
				myArray[rightPointer] = swapTemp;
			}
		}
        
		int finalTemp = myArray[leftPointer + 1];
		myArray[leftPointer + 1] = myArray[highIndex];
		myArray[highIndex] = finalTemp;
		
		return leftPointer + 1;
	}

	private static int getPiv(int[] myArray, int lowIndex, int highIndex, PivotStrategy chosenStrategy) {
		if (chosenStrategy == PivotStrategy.FIRST) {
			return lowIndex;
		} 
		else if (chosenStrategy == PivotStrategy.LAST) {
			return highIndex;
		} 
		else if (chosenStrategy == PivotStrategy.MIDDLE) {
			int middlePos = (lowIndex + highIndex) / 2;
			return middlePos;
		} 
		else if (chosenStrategy == PivotStrategy.RANDOM) {
			Random randGen = new Random();
			int randomOffset = randGen.nextInt(highIndex - lowIndex + 1);
			return lowIndex + randomOffset;
		} 
		else if (chosenStrategy == PivotStrategy.MEDIAN) {
			int middleIndex = (lowIndex + highIndex) / 2;
			int firstVal = myArray[lowIndex];
			int midVal = myArray[middleIndex];
			int lastVal = myArray[highIndex];

			if ((firstVal >= midVal && firstVal <= lastVal) || (firstVal <= midVal && firstVal >= lastVal)) {
				return lowIndex;
			}
			if ((midVal >= firstVal && midVal <= lastVal) || (midVal <= firstVal && midVal >= lastVal)) {
				return middleIndex;
			}
			
			return highIndex;
		}
		
		return lowIndex;
	}
}
