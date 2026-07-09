package payroll;

import java.util.HashMap;

public class EmployeeManager {

    private HashMap<Integer, Employee> employees;

    public EmployeeManager() {
        employees = new HashMap<>();
    }

    public void addEmployee(Employee employee) throws InvalidEmployeeException {

        if (employees.containsKey(employee.getId())) {
            throw new InvalidEmployeeException("Employee ID already exists.");
        }

        employees.put(employee.getId(), employee);
        System.out.println("Employee added successfully.");
    }

    public Employee searchEmployee(int id) {

        return employees.get(id);

    }

    public void deleteEmployee(int id) {

        if (employees.remove(id) != null) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }

    }

    public void displayEmployees() {

        if (employees.isEmpty()) {

            System.out.println("No Employees Found.");
            return;

        }

        for (Employee emp : employees.values()) {

            System.out.println("-----------------------------");
            System.out.println(emp);

        }

    }

    public void generatePayslip(int id) {

        Employee emp = employees.get(id);

        if (emp == null) {

            System.out.println("Employee not found.");
            return;

        }

        System.out.println("\n========== PAYSLIP ==========");
        System.out.println("Employee ID : " + emp.getId());
        System.out.println("Employee Name : " + emp.getName());
        System.out.println("Category : " + emp.getCategory());
        System.out.println("Basic Salary : " + emp.getBasicSalary());
        System.out.println("Leaves Taken : " + emp.getLeavesTaken());
        System.out.println("Net Salary : " + emp.calculateSalary());
        System.out.println("=============================\n");

    }

    public HashMap<Integer, Employee> getEmployees() {
        return employees;
    }

}