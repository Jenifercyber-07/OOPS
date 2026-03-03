import java.util.*;

public class Solution {
public static void main(String[] args) {
Scanner s = new Scanner(System.in);
System.out.println("Enter owner name:");
String a = s.nextLine();
System.out.println("Enter account number:");
String b = s.nextLine();
System.out.println("Enter initial balance:");
double c = s.nextDouble();

BankAccount v = new SavingsAccount(a, b, c);
v.displayDetails();
System.out.println("Enter deposit amount:");
double d = s.nextDouble();
v.deposit(d);
System.out.println("Enter withdrawal amount:");
double e = s.nextDouble();
v.withdraw(e);
v.displayDetails();
}
}

abstract class BankAccount {
String owner;
String accno;
double balance;
BankAccount(String a, String b, double c) {
this.owner = a;
this.accno = b;
this.balance = c;
}

abstract void deposit(double amount);
abstract void withdraw(double amount);
void displayDetails() {
System.out.println("Account Details:");
System.out.println("Owner: " + owner);
System.out.println("Account Number: " + accno);
System.out.println("Balance: " + balance);
}
}

class SavingsAccount extends BankAccount {
SavingsAccount(String a, String b, double c) {
super(a, b, c);
}
void deposit(double amount) {
if(amount <= 0){
System.out.println("Invalid Transaction");
} else {
balance += amount;
System.out.println("Deposit Successful. Updated Balance: " + balance);
}
}
void withdraw(double amount) {
if(amount <= 0 || balance < amount){
System.out.println("Invalid Transaction");
} else {
balance -= amount;
System.out.println("Withdrawal Successful. Updated Balance: " + balance);
}
}
}