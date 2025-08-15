package com.Main;

import java.util.List;
import java.util.Scanner;

import com.Dao.EmployeeDAO;
import com.Model.Employee;

public class EmployeeApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Employee Database Menu ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter department: ");
                    String dept = sc.next();
                    System.out.print("Enter salary: ");
                    double sal = sc.nextDouble();
                    dao.addEmployee(new Employee(name, dept, sal));
                    break;
                case 2:
                    List<Employee> employees = dao.getAllEmployees();
                    for (Employee e : employees) {
                        System.out.println(e.getId() + " | " + e.getName() + " | " +
                                           e.getDepartment() + " | " + e.getSalary());
                    }
                    break;
                case 3:
                    System.out.print("Enter Employee ID: ");
                    int idToUpdate = sc.nextInt();
                    System.out.print("Enter new salary: ");
                    double newSal = sc.nextDouble();
                    dao.updateEmployee(idToUpdate, newSal);
                    break;
                case 4:
                    System.out.print("Enter Employee ID: ");
                    int idToDelete = sc.nextInt();
                    dao.deleteEmployee(idToDelete);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

	}

}
