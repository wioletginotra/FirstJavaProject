package salaryManagement;

import salaryManagement.Employee.EmployeeType;

public class SalaryManager {

	Employee employee;

	public String formatEmployeeName(Employee e) {

		String formatedName = e.getEmployeeName().replace("_", " ").trim().replaceAll("\\s+", " ").toUpperCase();
		return formatedName;
	}

	public boolean validateEmployee(Employee e) {

		if (e.getWorkingHours() <= 0 || e.getHourlyRate() <= 0 || e.getRating() < 1 || e.getRating() > 5) {
			return false;
		}
		return true;
	}

	public double BasicSalary(Employee e) {

		return e.getWorkingHours() * e.getHourlyRate();

	}

	public double salaryWithOvertime(Employee e) {

		double basicSalary = BasicSalary(e);
		double salaryWithOverTime = basicSalary;

		if (e.getEmployeeType() == EmployeeType.FULL_TIME && e.getWorkingHours() > 160) {
			int overTimeHours = e.getWorkingHours() - 160;
			salaryWithOverTime = basicSalary + (overTimeHours * e.getHourlyRate() * 0.5);
		}
		return salaryWithOverTime;
	}

	public double bonus(Employee e) {
		double salaryWithOverTime = salaryWithOvertime(e);
		int performance = e.getRating();

		switch (performance) {
		case 5:
			return salaryWithOverTime * 0.1;
		case 4:
			return salaryWithOverTime * 0.05;
		default:
			return 0;
		}

	}

	public double finalSalary(Employee e) {
		return salaryWithOvertime(e) + bonus(e);
	}

	public void printEmployeeReport(Employee[] emp) {

		System.out.println("========== EMPLOYEE SALARY REPORT ==========");

		for (int i = 0; i < emp.length; i++) {
			System.out.println(" Employee ID: " + emp[i].getEmployeeId());
			System.out.println(" Employee Name: " + formatEmployeeName(emp[i]));
			System.out.println(" Employee Type " + emp[i].getEmployeeType());
			if (validateEmployee(emp[i])) {
				System.out.println(" Working Hours: " + emp[i].getWorkingHours());
				System.out.println(" Salary: " + salaryWithOvertime(emp[i]));
				System.out.println(" Bonus: " + bonus(emp[i]));
				System.out.println(" finalSalary: " + finalSalary(emp[i]));
			} else {
				System.out.println("Invalid employee information.");
			}
			System.out.println();
		}

	}

	public double totalSalary(Employee[] emp) {

		double totalSalary = 0;

		for (int i = 0; i < emp.length; i++) {
			if (validateEmployee(emp[i])) {
				totalSalary += finalSalary(emp[i]);
			}
		}
		return totalSalary;
	}

	public double averageSalary(Employee[] emp) {

		double totalSalary = totalSalary(emp);
		int validEmployeeCount = 0;
		double average = 0;

		for (int i = 0; i < emp.length; i++) {
			if (validateEmployee(emp[i])) {
				validEmployeeCount++;
			}
		}
		if (validEmployeeCount > 0) {
			average = totalSalary / validEmployeeCount;
		}
		return average;
	}

	public String highestPaidEmployee(Employee[] emp) {

		double highestSalary = 0;
		String highestEmployee = null;

		for (int i = 0; i < emp.length; i++) {
			if (validateEmployee(emp[i])) {
				if (finalSalary(emp[i]) > highestSalary) {
					highestSalary = finalSalary(emp[i]);
					highestEmployee = formatEmployeeName(emp[i]);
				}
			}
		}

		return highestEmployee;
	}

	public int employeeByType(Employee[] emp, EmployeeType type) {
		int count = 0;
		for (int i = 0; i < emp.length; i++) {
			if (validateEmployee(emp[i])) {
				if (emp[i].getEmployeeType() == type) {
					count++;
				}
			}
		}

		return count;

	}

	public int employeesWithBonus(Employee[] emp) {
		int count = 0;
		for (int i = 0; i < emp.length; i++) {
			if (validateEmployee(emp[i])) {
				if (bonus(emp[i]) > 0) {
					count++;
				}
			}
		}
		return count;
	}

	public int employeesWithoutBonus(Employee[] emp) {

		int count = 0;
		for (int i = 0; i < emp.length; i++) {
			if (validateEmployee(emp[i])) {
				if (bonus(emp[i]) == 0) {
					count++;
				}
			}
		}
		return count;
	}

	// Original name -> Clean and format the name->Convert to lowercase->Replace
	// space with a dot-> add Add company domain
	public String generateEmail(Employee e) {

		String name = formatEmployeeName(e);
		name = name.toLowerCase().replace(" ", ".") + "@example.com";
		return name;
	}

	public void printEmployeeEmails(Employee[] emp) {

		System.out.println("===== EMPLOYEE EMAIL DIRECTORY =====");

		for (int i = 0; i < emp.length; i++) {

			System.out.println(generateEmail(emp[i]));

		}
	}

	public void searchEmployee(Employee[] emp, String searchName) {

		searchName = searchName.trim().toUpperCase();

		boolean found = false;

		for (int i = 0; i < emp.length; i++) {

			String employeeName = formatEmployeeName(emp[i]);

			if (employeeName.contains(searchName)) {

				System.out.println("Employee ID: " + emp[i].getEmployeeId());

				System.out.println("Employee Name: " + employeeName);

				System.out.println("Employee Type: " + emp[i].getEmployeeType());

				found = true;
			}
		}
		if (!found) {
			System.out.println("Employee not found.");
		}
	}

	public void printCompanyReport(Employee[] emp) {

		System.out.println("===== COMPANY SALARY SUMMARY =====");

		System.out.printf("Total Salary: $%,.2f%n", totalSalary(emp));

		System.out.printf("Average Salary: $%,.2f%n", averageSalary(emp));

		System.out.println("Highest Paid Employee: " + highestPaidEmployee(emp));

		System.out.println("Full Time Employees: " + employeeByType(emp, EmployeeType.FULL_TIME));

		System.out.println("Part Time Employees: " + employeeByType(emp, EmployeeType.PART_TIME));

		System.out.println("Contract Employees: " + employeeByType(emp, EmployeeType.CONTRACT));

		System.out.println("Employees With Bonus: " + employeesWithBonus(emp));

		System.out.println("Employees Without Bonus: " + employeesWithoutBonus(emp));
	}
}
