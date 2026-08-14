import java.util.Scanner;

class Employee {
    int employeeId;
    String name;
    double monthlySalary;

    // Constructor
    Employee(int employeeId, String name, double monthlySalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    // Calculate annual salary
    double calculateAnnualSalary() {                    
        return monthlySalary * 12;
    }

    // Calculate bonus
    double calculateBonus() {
        double annualSalary = calculateAnnualSalary();

        if (monthlySalary >= 30000) {
            return annualSalary * 0.10;
        } else {
            return 0;
        }
    }

    // Check bonus eligibility
    String checkEligibility() {
        return (monthlySalary >= 30000) ? "Eligible" : "Not Eligible";
    }

    // Display employee details
    void displayDetails() {
        double annualSalary = calculateAnnualSalary();
        double bonus = calculateBonus();

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.printf("Monthly Salary: Rs.%.2f%n", monthlySalary);
        System.out.printf("Annual Salary: Rs.%.2f%n", annualSalary);
        System.out.printf("Bonus: Rs.%.2f%n", bonus);
        System.out.println("Bonus Eligibility: " + checkEligibility());
        System.out.println("--------------------------------------");
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array of 5 Employee objects
        Employee[] employees = new Employee[5];

        // Input employee details
        for (int i = 0; i < 5; i++) {

            System.out.println("\nEnter details of Employee " + (i + 1));

            System.out.print("Employee ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Monthly Salary: ");
            double salary = sc.nextDouble();

            employees[i] = new Employee(id, name, salary);
        }

        // Display all employee details
        System.out.println("\n========== EMPLOYEE DETAILS ==========");

        for (int i = 0; i < 5; i++) {
            employees[i].displayDetails();
        }

        sc.close();
    }
}