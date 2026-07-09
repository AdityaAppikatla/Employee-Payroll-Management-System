
package payroll;

public abstract class Employee {

    protected int id;
    protected String name;
    protected double basicSalary;
    protected int leavesTaken;

    public Employee(int id, String name, double basicSalary, int leavesTaken) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.leavesTaken = leavesTaken;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public int getLeavesTaken() {
        return leavesTaken;
    }

    public abstract double calculateSalary();

    public abstract String getCategory();

    @Override
    public String toString() {
        return "ID : " + id +
                "\nName : " + name +
                "\nCategory : " + getCategory() +
                "\nBasic Salary : " + basicSalary +
                "\nLeaves Taken : " + leavesTaken +
                "\nNet Salary : " + calculateSalary();
    }
}
