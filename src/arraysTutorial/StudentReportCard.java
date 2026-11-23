package arraysTutorial;

public class StudentReportCard {

	int[] marks = { 78, 45, 92, 33, 67, 88, 51 };

	void reportCard() {
		int total = 0;
		double average;
		int highestMarks = marks[0];
		int lowestMarks = marks[0];
		int StudentsPassed = 0;
		double passPercentage;

		System.out.println("======== STUDENT REPORT ========");
		for (int i = 0; i < marks.length; i++) {
			System.out.println("Student:" + (i + 1) + " " + (marks[i] >= 50 ? "PASS" : "FAIL") + " "
					+ ((marks[i] % 2 == 0) ? "Even" : "Odd"));
			if (marks[i] > highestMarks) {
				highestMarks = marks[i];
			}
			if (marks[i] < lowestMarks) {
				lowestMarks = marks[i];
			}
			total = total + marks[i];
			StudentsPassed += (marks[i] >= 50) ? 1 : 0;
		}
		System.out.println("-----------------------------");
		average = (double) total / marks.length;
		passPercentage = (double) StudentsPassed / marks.length * 100;
		System.out.println("Total Marks :" + total);
		System.out.printf("Average Marks : %.2f%n", average);
		System.out.println("Highest Marks :" + highestMarks);
		System.out.println("Lowest Marks :" + lowestMarks);
		System.out.println("Passed :" + StudentsPassed);
		System.out.println("Failed :" + (marks.length - StudentsPassed));
		System.out.printf("Pass Percent :%.2f%n", passPercentage);
		System.out.println("Class Grade:" + ((average >= 80) ? "A" : (average >= 60 ? "B" : "C")));

		System.out.println("===================================");
	}

}