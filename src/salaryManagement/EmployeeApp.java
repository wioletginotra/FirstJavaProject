package salaryManagement;

import salaryManagement.Employee.EmployeeType;

public class EmployeeApp {

	public static void main(String[] args) {

		SalaryManager manager = new SalaryManager();

		Employee johnSmith = new Employee(101, "  john_smith  ", EmployeeType.FULL_TIME, 170, 30, 5);
		Employee sarahJones = new Employee(102, "SARAH  jones", EmployeeType.PART_TIME, 80, 20, 4);
		Employee davidLee = new Employee(103, " david_lee", EmployeeType.CONTRACT, 150, 40, 3);
		Employee emmaWilson = new Employee(104, "Emma WILSON  ", EmployeeType.FULL_TIME, 160, 35, 4);
		Employee jamesBrown = new Employee(105, "  james  brown ", EmployeeType.PART_TIME, 60, 25, 2);

		Employee[] emp = { johnSmith, sarahJones, davidLee, emmaWilson, jamesBrown };

		SalaryManager salaryManager = new SalaryManager();
		salaryManager.printEmployeeReport(emp);
		salaryManager.printCompanyReport(emp);
		salaryManager.printEmployeeEmails(emp);

			System.out.println("===== EMPLOYEE SEARCH =====");
	
			manager.searchEmployee(emp, "  jOnEs  ");
	
			System.out.println();
	
			manager.searchEmployee(emp, "Peter");

	}

}
