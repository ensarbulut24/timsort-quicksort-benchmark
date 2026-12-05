package src;

public class TimSort {

	public static void sort(int[] targetArray) {
		if (targetArray == null || targetArray.length <= 1) return;
		doTimSort(targetArray, 0, targetArray.length - 1);
	}

	private static void doTimSort(int[] myArray, int startIndex, int endIndex) {
		int length = endIndex - startIndex + 1;
		
		int chunkSize = 32;
		if (length <= chunkSize) {
			doInsertSort(myArray, startIndex, endIndex);
			return;
		}

		int middleIndex = startIndex + (length / 2) - 1;
		
		doTimSort(myArray, startIndex, middleIndex);
		doTimSort(myArray, middleIndex + 1, endIndex);

		mergeParts(myArray, startIndex, middleIndex, endIndex);
	}

	
	private static void doInsertSort(int[] myArray, int leftLimit, int rightLimit) {
		for (int indexX = leftLimit + 1; indexX <= rightLimit; indexX++) {
			int chosenValue = myArray[indexX];
			int indexY = indexX - 1;
			
			
			while (indexY >= leftLimit && myArray[indexY] > chosenValue) {
				myArray[indexY + 1] = myArray[indexY];
				indexY--;
			}
			myArray[indexY + 1] = chosenValue;
		}
	}

	private static void mergeParts(int[] myArray, int leftIndex, int midIndex, int rightIndex) {
		int leftHalfLength = midIndex - leftIndex + 1;
		int rightHalfLength = rightIndex - midIndex;

		int[] leftArray = new int[leftHalfLength];
		int[] rightArray = new int[rightHalfLength];

		for (int tempIdx1 = 0; tempIdx1 < leftHalfLength; tempIdx1++) {
			leftArray[tempIdx1] = myArray[leftIndex + tempIdx1];
		}
		for (int tempIdx2 = 0; tempIdx2 < rightHalfLength; tempIdx2++) {
			rightArray[tempIdx2] = myArray[midIndex + 1 + tempIdx2];
		}

		int count1 = 0;
		int count2 = 0;
		int mergedIndex = leftIndex;

		
		while (count1 < leftHalfLength && count2 < rightHalfLength) {
			if (leftArray[count1] <= rightArray[count2]) {
				myArray[mergedIndex] = leftArray[count1];
				count1++;
			} else {
				myArray[mergedIndex] = rightArray[count2];
				count2++;
			}
			mergedIndex++;
		}

		
		while (count1 < leftHalfLength) {
			myArray[mergedIndex] = leftArray[count1];
			count1++;
			mergedIndex++;
		}
		
		while (count2 < rightHalfLength) {
			myArray[mergedIndex] = rightArray[count2];
			count2++;
			mergedIndex++;
		}
	}
}
