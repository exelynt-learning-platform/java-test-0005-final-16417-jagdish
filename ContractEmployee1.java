import java.util.*;

class Employee {

    Scanner sc = new Scanner(System.in);

    int hoursPerDay = 8;
    int workingDaysPerMonth = 26;
    int workingMonthsPerYear = 12;

    double hourlySalary;
    double dailySalary;
    double monthlySalary;

    // Constructor for input
    Employee() {
        System.out.print("Enter Hourly Salary: ");
        hourlySalary = sc.nextDouble();
        System.out.println("Hourly Salary: " + hourlySalary);
    }

    public void calculateSalary() {
        dailySalary = hourlySalary * hoursPerDay;
        monthlySalary = dailySalary * workingDaysPerMonth;
        System.out.println("Employee Monthly Salary: " + monthlySalary);
    }
}

class PermanentEmployee extends Employee {

    public void calculateSalary() {
        super.calculateSalary();
        int bonus = 1000;

        double yearlySalary = (monthlySalary * workingMonthsPerYear) + bonus;
        System.out.println("Permanent Employee Yearly Salary: " + yearlySalary);
    }
}

class ContractEmployee1 extends Employee {

    public void calculateSalary() {
        dailySalary = hourlySalary * hoursPerDay;
        System.out.println("Contract Employee Daily Salary: " + dailySalary);
    }

    public static void main(String args[]) {

        Employee permanent = new PermanentEmployee();
        permanent.calculateSalary();

        System.out.println();

        Employee contract = new ContractEmployee1();
        contract.calculateSalary();
    }
}
