import java.util.*;
public class Solution {
public static void main(String[] args) {
Scanner s= new Scanner(System.in);
System.out.println("Enter Customer Name:");
String a = s.nextLine();
System.out.println("Enter Product Name:");
String b = s.nextLine();
System.out.println("Enter Quantity:");
int c = s.nextInt();
System.out.println("Enter Price per Item:");
double d = s.nextDouble();
System.out.println("Enter Bill Number:");
long e = s.nextLong();
Billing b1 = new Billing(a, b, c, d, e);
b1.display();
}
}
class Billing {
String customerName;
String productName;
int quantity;
double price;
double total;
long billNo;
Billing(String a, String b, int c, double d, long e) {
this.customerName = a;
this.productName = b;
this.quantity = c;
this.price = d;
this.billNo = e;
this.total = quantity * price;
}
void display() {
System.out.println("Billing Details:");
System.out.println("Customer Name: " + customerName);
System.out.println("Product Name: " + productName);
System.out.println("Quantity: " + quantity);
System.out.println("Price per Item: " + price);
System.out.println("Total Amount: " + total);
System.out.println("Bill Number: " + billNo);
}
}