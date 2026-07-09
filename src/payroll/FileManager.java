package payroll;

import java.io.*;
import java.util.HashMap;

public class FileManager {

    public static void saveEmployees(HashMap<Integer, Employee> employees, String fileName) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            for (Employee emp : employees.values()) {

                bw.write(emp.getId() + "," +
                        emp.getName() + "," +
                        emp.getBasicSalary() + "," +
                        emp.getLeavesTaken() + "," +
                        emp.getCategory());

                bw.newLine();
            }

            System.out.println("Employees saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving file.");

        }

    }

    public static void loadEmployees(EmployeeManager manager, String fileName) {

        File file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double salary = Double.parseDouble(data[2]);
                int leaves = Integer.parseInt(data[3]);
                String type = data[4];

                Employee emp;

                if (type.equalsIgnoreCase("Permanent")) {

                    emp = new PermanentEmployee(id, name, salary, leaves);

                } else {

                    emp = new ContractEmployee(id, name, salary, leaves);

                }

                try {
                    manager.addEmployee(emp);
                } catch (InvalidEmployeeException e) {

                }

            }

            System.out.println("Employees loaded successfully.");

        } catch (Exception e) {

            System.out.println("Error loading file.");

        }

    }

    public static void exportPayslip(Employee employee, String fileName) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            bw.write("========== PAYSLIP ==========\n");
            bw.write("Employee ID : " + employee.getId() + "\n");
            bw.write("Name : " + employee.getName() + "\n");
            bw.write("Category : " + employee.getCategory() + "\n");
            bw.write("Basic Salary : " + employee.getBasicSalary() + "\n");
            bw.write("Leaves Taken : " + employee.getLeavesTaken() + "\n");
            bw.write("Net Salary : " + employee.calculateSalary() + "\n");
            bw.write("=============================");

            System.out.println("Payslip exported successfully.");

        } catch (IOException e) {

            System.out.println("Error exporting payslip.");

        }

    }

}