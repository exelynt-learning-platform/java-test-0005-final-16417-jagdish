import java.util.*;
class Employee{

Scanner sc = new Scanner(System.in);

int hoursPerDay = 8;
int workingDaysPerMonth = 26;
int WorkingMonthsPerYear = 12;

double hourlySalary;
double dailySalary;
double monthlySalary;

Employee(){
System.out.println("Enter HourlySalary:");
 hourlySalary = sc.nextDouble();
System.out.println("Employees HourlySalary:"+hourlySalary);
}
public void calculateSalary(){
  dailySalary = hourlySalary*hoursPerDay;

monthlySalary =  dailySalary*workingDaysPerMonth;

System.out.println("Employees Monthly Based Salary:"+monthlySalary);

}
}

class PermanentEmployee extends Employee{
public void calculateSalary(){

super.calculateSalary();
int bonus = 1000;

double yearlySalary  = (monthlySalary*WorkingMonthsPerYear) + bonus;

System.out.println("Permanent Employees Yearly Salary With Added Bonus:"+yearlySalary);

}
}

class ContractEmployee extends Employee{

 public void calculateSalary(){
 dailySalary = hourlySalary*hoursPerDay;
System.out.println("Contract Based Employees Salary Is:"+dailySalary);
}
public static void main(String args[]){
Employee permanent = new PermanentEmployee();
permanent.calculateSalary();

Employee contract = new ContractEmployee();
contract.calculateSalary();


}
}