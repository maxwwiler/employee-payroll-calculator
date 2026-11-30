/**
 * PayrollApp: creates four employees, stores them in one Employee[] array,
 * and uses a loop to display each employee's info and weekly pay.
 */
public class PayrollApp {

    public static void main(String[] args) {
        // One array holds both subclass types. Each object can be stored in an
        // Employee variable because FullTimeEmployee and PartTimeEmployee ARE Employees.
        Employee[] employees = new Employee[4];
        employees[0] = new FullTimeEmployee("Maya", 201, 800.00);
        employees[1] = new FullTimeEmployee("Omar", 202, 950.00);
        employees[2] = new PartTimeEmployee("Lina", 203, 15.00, 20);
        employees[3] = new PartTimeEmployee("Adam", 204, 18.00, 25);

        double totalPayroll = 0;

        // Payroll loop: the same two calls are made on every Employee reference.
        // Polymorphism: Java automatically runs the overridden version in the
        // actual object's class, so no instanceof or type checks are needed.
        for (int i = 0; i < employees.length; i++) {
            employees[i].displayInfo();
            double pay = employees[i].calculatePay();
            System.out.printf("Weekly Pay: $%,.2f%n", pay);
            System.out.println();
            totalPayroll += pay;
        }

        System.out.printf("Total Weekly Payroll: $%,.2f%n", totalPayroll);
    }
}