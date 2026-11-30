/**
 * FullTimeEmployee subclass: "extends Employee" means it inherits the
 * name, ID, and the getters from Employee, and adds a weekly salary.
 */
public class FullTimeEmployee extends Employee {

    private double weeklySalary;

    /**
     * Constructor: super(...) passes the name and ID to the Employee
     * constructor, then this class sets its own salary.
     */
    public FullTimeEmployee(String name, int employeeId, double weeklySalary) {
        super(name, employeeId);
        this.weeklySalary = weeklySalary;
    }

    /**
     * Method overriding: replaces Employee's calculatePay().
     * A full-time employee's weekly pay is simply the weekly salary.
     */
    @Override
    public double calculatePay() {
        return weeklySalary;
    }

    /**
     * Method overriding: calls super.displayInfo() for the shared
     * information, then displays the type and salary.
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Employee Type: Full-Time");
        System.out.printf("Weekly Salary: $%,.2f%n", weeklySalary);
    }
}