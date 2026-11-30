/**
 * PartTimeEmployee subclass: inherits the name, ID, and getters from
 * Employee, and adds an hourly rate and hours worked.
 */
public class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    /**
     * Constructor: super(...) initializes the inherited name and ID,
     * then this class sets its own hourly rate and hours worked.
     */
    public PartTimeEmployee(String name, int employeeId, double hourlyRate, double hoursWorked) {
        super(name, employeeId);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    /**
     * Method overriding: replaces Employee's calculatePay().
     * Weekly pay = hourly rate x hours worked (no overtime).
     */
    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }

    /**
     * Method overriding: calls super.displayInfo() for the shared
     * information, then displays the type, hourly rate, and hours worked.
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Employee Type: Part-Time");
        System.out.printf("Hourly Rate: $%,.2f%n", hourlyRate);
        System.out.printf("Hours Worked: %.2f%n", hoursWorked);
    }
}