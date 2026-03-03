import java.util.*;

public class Solution {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter employee id:");
String a = sc.nextLine();
System.out.println("Enter employee name:");
String b = sc.nextLine();
System.out.println("Enter basic salary:");
double c = sc.nextDouble();
sc.nextLine();
System.out.println("Enter department:");
String d = sc.nextLine();

Employee e = new Employee();
e.setemployeeId(a);
e.setemployeeName(b);
e.setbasicSalary(c);
e.setdepartment(d);
e.displayEmployeeDetails();
}
}

class Employee{
private String employeeId;
private String employeeName;
private double basicSalary;
private String department;

public void setemployeeId(String a){
this.employeeId = a;
}

public void setemployeeName(String b){
this.employeeName = b;
}

public void setbasicSalary(double c){
this.basicSalary = c;
}

public void setdepartment(String d){
this.department = d;
}

public String getEmployeeId(){
return employeeId;
}

public String getEmployeeName(){
return employeeName;
}

public double getBasicSalary(){
return basicSalary;
}

public String getDepartment(){
return department;
}

public double calculateSalary(){
double hra = basicSalary * 0.20; // 20% HRA
double da = basicSalary * 0.10; // 10% DA
return basicSalary + hra + da;
}

public void displayEmployeeDetails(){
System.out.println("Employee Details:");
System.out.println("Employee ID: "+getEmployeeId());
System.out.println("Employee Name: "+getEmployeeName());
System.out.println("Department: "+getDepartment());
System.out.printf("Basic Salary: %.1f\n",getBasicSalary());
System.out.printf("Net Salary: %.1f\n",calculateSalary());
}
}