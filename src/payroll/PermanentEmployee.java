package payroll;

public class PermanentEmployee extends Employee {

    public PermanentEmployee(int id, String name, double basicSalary, int leavesTaken) {
        super(id, name, basicSalary, leavesTaken);
    }

    @Override
    public double calculateSalary() {

        int allowedLeaves = 2;

        double deduction = 0;

        if (leavesTaken > allowedLeaves) {
            deduction = (leavesTaken - allowedLeaves) * 500;
        }

        return basicSalary - deduction;
    }

    @Override
    public String getCategory() {
        return "Permanent";
    }

}