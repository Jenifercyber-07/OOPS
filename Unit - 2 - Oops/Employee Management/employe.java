import java.util.*;

interface IEmployeeStatistics {
public void displayEmployeeStatistics();
}

abstract class Employee implements IEmployeeStatistics {
protected String name;
protected String department;
protected int experience;
Employee(String name, String department, int experience) {
this.name = name;
this.department = department;
this.experience = experience;
}
}

class EmployeeDetails extends Employee {
private double salary;
EmployeeDetails(String name, String department, int experience, double salary) {
super(name, department, experience);
this.salary = salary;
}

public void displayEmployeeStatistics() {
System.out.println("Employee Details:");
System.out.println("Employee Name: " + name);
System.out.println("Department: " + department);
System.out.println("Experience: " + experience);
System.out.println("Salary: " + salary);
}
}

public class Main {
public static void main(String[] args) {
Scanner s = new Scanner(System.in);
System.out.print("Enter employee name: ");
String name = s.nextLine();
System.out.print("Enter department: ");
String department = s.nextLine();
System.out.print("Enter years of experience: ");
int experience = s.nextInt();
System.out.print("Enter salary: ");
double salary = s.nextDouble();
IEmployeeStatistics e = new EmployeeDetails(name, department, experience, salary);
e.displayEmployeeStatistics();
}
}