import java.util.*;
public class Solution {
public static void main(String[] args){
Scanner s=new Scanner(System.in);
System.out.println("Enter the Student Name");
String a=s.nextLine();
System.out.println("Enter the Age");
int b=s.nextInt();
s.nextLine();
System.out.println("Enter the Department");
String c=s.nextLine();
System.out.println("Enter the Year");
int d=s.nextInt();
System.out.println("Enter the Email");
String e=s.nextLine();
s.nextLine();
System.out.println("Enter the Register Number");
long f=s.nextLong();
Students m=new Students(a,b,c,d,e,f);
m.display();
}
}
class Students{
String name;
int age;
String department;
int year;
String email;
long id;
Students(String a,int b,String c,int d,String e,long f){
this.name=a;
this.age=b;
this.department=c;
this.year=d;
this.email=e;
this.id=f;
}
void display(){
System.out.println("Enter the Student Details:");
System.out.println("Student Name: "+name);
System.out.println("Age: "+age);
System.out.println("Department: "+department);
System.out.println("Year: "+year);
System.out.println("Email: "+email);
System.out.println("Register Number: "+id);
}
}