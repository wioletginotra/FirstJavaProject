package arraysTutorial;

import java.util.Scanner;

public class PrintingOfArrays {

	Scanner sc = new Scanner(System.in);

	int[] numArray = new int[5];

	String[] names = new String[5];

	void printArray() {

		for (int i = 0; i < numArray.length; i++) {
			numArray[i] = i + 1;
			System.out.println("Element at index " + i + " " + numArray[i]);
		}
	}

// populate the array with for loop
	void populateNameArray() {

		for (int i = 0; i < names.length; i++) {
			System.out.println("Enter the name :" + (i + 1));
			names[i] = sc.next();
		}
	}

// print the array using for loop
	void printNames() {

		for (int i = 0; i < names.length; i++) {
			System.out.println("Name at index :" + names[i]);
		}
	}

	// find the name in array
	// print the index name is present
	// print the count

	void findNameInArray() {
		String enteredName;
		int count = 0;
		int i;
		System.out.println("Enter the name you want to search");
		enteredName = sc.next();
		for (i = 0; i < names.length; i++) {
			if (enteredName.equalsIgnoreCase(names[i])) {
				System.out.println("Index number of name found" + i);
				count++;
			}
		}
		if (count > 0) {
			System.out.println("Name found");
		} else {
			System.out.println("Name not found ");
		}
		System.out.println("count of name present:" + count);

	}

	// my own practice

	// 1 . Write a Java program using a for loop to print every number in the array.

	int[] numbers = { 10, 20, 30, 40, 50 };

	void printNumbers() {
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);
		}
	}

	// 2. Print index numbers and values

	int[] numbers2 = { 15, 25, 35, 45, 55 };

	void printIndexNumbersAndValues() {
		for (int i = 0; i < numbers2.length; i++) {
			System.out.println("At index " + i + " Element is :" + numbers2[i]);
		}
	}

	// 3. Find even and odd numbers in an array
	int[] numbers3 = { 10, 15, 22, 37, 40, 53 };

	void findEvenOddNumbers() {
		int evenCount = 0;
		int oddCount = 0;
		for (int i = 0; i < numbers3.length; i++) {
			if (numbers3[i] % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;
			}
		}
		System.out.println("Count of even number is :" + evenCount);
		System.out.println("Count of odd number is :" + oddCount);
	}

//4. Calculate the sum of array elements
	int[] numbers5 = { 10, 20, 30, 40, 50 };

	void calculateSum() {
		int sum = 0;
		for (int i = 0; i < numbers5.length; i++) {
			sum = sum + numbers5[i];
		}

		System.out.println("The sum is :" + sum);
	}

	// 5. Calculate the sum and count of even and odd numbers separately

	int[] numbers6 = { 10, 15, 20, 25, 30, 35 };

	void calculateEvenOddSum() {
		int evenSum = 0;
		int oddSum = 0;
		int evenCount = 0;
		int oddCount = 0;

		for (int i = 0; i < numbers6.length; i++) {
			if (numbers6[i] % 2 == 0) {
				evenSum = evenSum + numbers6[i];
				evenCount++;
			} else {
				oddSum = oddSum + numbers6[i];
				oddCount++;
			}
		}

		System.out.println("Sum of even numbers:" + evenSum);
		System.out.println("Sum of odd numbers:" + oddSum);
		System.out.println("Count of even numbers:" + evenCount);
		System.out.println("Count of odd numbers:" + oddCount);
	}

	// 6. Find the largest number in an array

	int[] numbers7 = { 25, 80, 15, 95, 40, 60 };

	void findLargestNumber() {

		int largestNumber = numbers7[0];

		for (int i = 1; i < numbers7.length; i++) {
			if (numbers7[i] > largestNumber) {
				largestNumber = numbers7[i];
			}
		}
		System.out.println("The largest number is: " + largestNumber);
	}

	// 7. Find the smallest number and its index

	int[] numbers8 = { 45, 20, 75, 10, 90, 35 };

	void findSmallestNumber() {
		int i;
		int smallestNumber = numbers8[0];
		int smallestIndex = 0;

		for (i = 1; i < numbers8.length; i++) {
			if (numbers8[i] < smallestNumber) {
				smallestNumber = numbers8[i];
				smallestIndex = i;
			}
		}
		System.out.println("Smallest number is:" + smallestNumber + " Found at index " + smallestIndex);
	}

	// 8. Find the largest and smallest numbers with their indexes

	int[] numbers9 = { 45, 80, 15, 95, 10, 60 };

	void findLargestAndSmallest() {
		int largestNumber = numbers9[0];
		int largestNumberIndex = 0;

		int smallestNumber = numbers9[0];
		int smallestNumberIndex = 0;

		int i;

		for (i = 1; i < numbers9.length; i++) {
			if (numbers9[i] > largestNumber) {
				largestNumber = numbers9[i];
				largestNumberIndex = i;
			}

			if (numbers9[i] < smallestNumber) {
				smallestNumber = numbers9[i];
				smallestNumberIndex = i;
			}
		}

		System.out.println("Largest number is :" + largestNumber + " found at index :" + largestNumberIndex);
		System.out.println("Smallest number is :" + smallestNumber + " found at index :" + smallestNumberIndex);
	}

// 9. Search for a number and count its occurrences

	int[] numbers10 = { 10, 25, 30, 25, 40, 25, 50 };

	void searchAndCountNumber() {
		int count = 0;
		System.out.println("Enter the number you want to search");
		int enteredNumber = sc.nextInt();

		for (int i = 0; i < numbers10.length; i++) {
			if (enteredNumber == numbers10[i]) {
				count++;
				System.out.println("Number found at index :" + i);
			}
		}
		if (count > 0) {
			System.out.println("Number found");
		} else {
			System.out.println("Number not found!");
		}

		System.out.println("Number of occurrence of the searched number :" + count);
	}

	// 10 . Calculate the sum and count of numbers greater than 30

	int[] numbers11 = { 15, 45, 20, 60, 10, 75, 30 };

	void findNumbersGreaterThan30() {
		int numbers;
		double count = 0;
		double sum = 0;
		double average = 0;

		for (int i = 0; i < numbers11.length; i++) {
			if (numbers11[i] > 30) {
				numbers = numbers11[i];
				System.out.println("Numbers greater than 30 are :" + numbers + " found at index " + i);
				sum = sum + numbers;
				count++;
			}
		}

		if (count > 0) {
			average = sum / count;
		}

		System.out.println("The sum of the numbers greater than 30 are :" + sum);
		System.out.println("The count of the numbers greater than 30 are :" + count);
		System.out.println("The average is :" + average);

	}

}
