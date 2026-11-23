package arraysTutorial;

public class ArraysTutorial {

	// store values of same type and nature
	// store first 5 prime numbers
	// declare an array
	// syntax of an array
	// dataType variable = values

	int[] primeNumbers = { 2, 3, 5, 7, 11 };

	// the above is an array where we declare and instantiate the same time
	// below is the array where we declare the array with maximum length of int data
	// type and assign the value using the index number known

	int[] students = new int[5];
	{
		students[0] = 20;
		students[1] = 30;
		students[2] = 40;
		students[3] = 50;
		students[4] = 60;
	}

	// here we can declare the array and use loop to populate the values in array
	int[] rollNo = new int[50];
	{
		for (int i = 0; i < rollNo.length; i++) {
			rollNo[i] = i + 1;
		}
	}

	// using for loop to iterate over the the values of an array
	int[] marks = { 50, 60, 70, 80, 90 };
	{
		for (int i = 0; i < marks.length; i++) {
			System.out.println(i);
		}
	}
}
