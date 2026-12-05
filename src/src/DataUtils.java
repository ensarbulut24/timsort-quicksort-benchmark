package src;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class DataUtils {

	public static int[] readFromFile(String filePath) {
		ArrayList<Integer> numberList = new ArrayList<>();
		try {
			File inputFile = new File(filePath);
			Scanner myScanner = new Scanner(inputFile);
			while (myScanner.hasNextInt()) {
				int currentNumber = myScanner.nextInt();
				numberList.add(currentNumber);
			}
			myScanner.close();
		} catch (Exception errorInfo) {
			System.out.println("Could not find file: " + errorInfo.getMessage());
			return null;
		}

		int arraySize = numberList.size();
		int[] finalArray = new int[arraySize];
		for (int index = 0; index < arraySize; index++) {
			finalArray[index] = numberList.get(index);
		}
		
		return finalArray;
	}

	public static int[] createAscending(int totalElements) {
		int[] ascendingArray = new int[totalElements];
		int countUp = 1;
		for (int index = 0; index < totalElements; index++) {
			ascendingArray[index] = countUp;
			countUp++;
		}
		return ascendingArray;
	}

	public static int[] createDescending(int totalElements) {
		int[] descendingArray = new int[totalElements];
		int countDown = totalElements;
		for (int index = 0; index < totalElements; index++) {
			descendingArray[index] = countDown;
			countDown--;
		}
		return descendingArray;
	}

	public static void saveToFile(int[] targetArray, String fileName) {
		try {
			File outputFile = new File(fileName);
			PrintWriter fileWriter = new PrintWriter(outputFile);
			for (int index = 0; index < targetArray.length; index++) {
				fileWriter.println(targetArray[index]);
			}
			fileWriter.close();
		} catch (Exception writeError) {
			System.out.println("Error writing " + fileName + ": " + writeError.getMessage());
		}
	}
}
