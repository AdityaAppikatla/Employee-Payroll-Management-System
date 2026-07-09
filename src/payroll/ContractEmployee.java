package payroll;

public class ContractEmployee extends Employee {

    public ContractEmployee(int id, String name, double basicSalary, int leavesTaken) {
        super(id, name, basicSalary, leavesTaken);
    }

    @Override
    public double calculateSalary() {

        int allowedLeaves = 1;

        double deduction = 0;

        if (leavesTaken > allowedLeaves) {
            deduction = (leavesTaken - allowedLeaves) * 700;
        }

        return basicSalary - deduction;
    }

    @Override
    public String getCategory() {
        return "Contract";
    }

}