package payroll;

import java.util.Scanner;

public class PayrollSystem {

    private EmployeeManager manager;
    private Scanner sc;

    public PayrollSystem() {
        manager = new EmployeeManager();
        sc = new Scanner(System.in);

        FileManager.loadEmployees(manager, "employees.txt");
    }

    public void start() {

        int choice;

        do {

            System.out.println("\n========== EMPLOYEE PAYROLL SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Display All Employees");
            System.out.println("4. Delete Employee");
            System.out.println("5. Generate Payslip");
            System.out.println("6. Export Payslip");
            System.out.println("7. Save Employees");
            System.out.println("8. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    searchEmployee();
                    break;

                case 3:
                    manager.displayEmployees();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    generatePayslip();
                    break;

                case 6:
                    exportPayslip();
                    break;

                case 7:
                    FileManager.saveEmployees(manager.getEmployees(), "employees.txt");
                    break;

                case 8:
                    FileManager.saveEmployees(manager.getEmployees(), "employees.txt");
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");

            }

        } while (choice != 8);

    }

    private void addEmployee() {

        try {

            System.out.print("Employee ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Employee Name : ");
            String name = sc.nextLine();

            System.out.print("Basic Salary : ");
            double salary = sc.nextDouble();

            System.out.print("Leaves Taken : ");
            int leaves = sc.nextInt();

            System.out.println("1. Permanent");
            System.out.println("2. Contract");
            System.out.print("Select Category : ");

            int type = sc.nextInt();

            Employee emp;

            if (type == 1) {

                emp = new PermanentEmployee(id, name, salary, leaves);

            } else {

                emp = new ContractEmployee(id, name, salary, leaves);

            }

            manager.addEmployee(emp);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

    private void searchEmployee() {

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        Employee emp = manager.searchEmployee(id);

        if (emp == null) {

            System.out.println("Employee Not Found.");

        } else {

            System.out.println(emp);

        }

    }

    private void deleteEmployee() {

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        manager.deleteEmployee(id);

    }

    private void generatePayslip() {

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        manager.generatePayslip(id);

    }

    private void exportPayslip() {

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        Employee emp = manager.searchEmployee(id);

        if (emp == null) {

            System.out.println("Employee Not Found.");
            return;

        }

        FileManager.exportPayslip(emp, "Payslip_" + id + ".txt");

    }

}