package salaryManagement;

public class Employee {

	enum EmployeeType {

		FULL_TIME, PART_TIME, CONTRACT;
	}

	private int employeeId;
	private String employeeName;
	private EmployeeType employeeType;
	private int workingHours;
	private double hourlyRate;
	private int rating;

	Employee(int employeeId, String employeeName, EmployeeType employeeType, int workingHours, double hourlyRate,
			int rating) {

		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.employeeType = employeeType;
		this.workingHours = workingHours;
		this.hourlyRate = hourlyRate;
		this.rating = rating;

	}

//	void displayDetails() {
//		System.out.println(employeeId);
//		System.out.println(employeeName);
//		System.out.println(EmployeeType);
//		System.out.println(workingHous);
//		System.out.println(hourlyRate);
//		System.out.println(rating);
//}

	public int getEmployeeId() {
		return employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public EmployeeType getEmployeeType() {
		return employeeType;
	}

	public int getWorkingHours() {
		return workingHours;
	}

	public double getHourlyRate() {
		return hourlyRate;
	}

	public int getRating() {
		return rating;
	}
}