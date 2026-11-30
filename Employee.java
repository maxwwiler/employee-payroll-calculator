/**
 * Employee superclass: holds the information shared by all employees
 * (name and ID). FullTimeEmployee and PartTimeEmployee get info from this class.
 */
public class Employee {

    private String name;
    private int employeeId;

    /**
     * Constructor: sets the name and ID. Subclasses call this using super(...).
     */
    public Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    /** Returns the employee's name. */
    public String getName() {
        return name;
    }

    /** Returns the employee's ID. */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Default pay calculation. Subclasses override this method
     * with their own pay formula.
     */
    public double calculatePay() {
        return 0.0;
    }

    /**
     * Displays the shared information. Subclasses call this with
     * super.displayInfo() and then add their own details.
     */
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
    }
}