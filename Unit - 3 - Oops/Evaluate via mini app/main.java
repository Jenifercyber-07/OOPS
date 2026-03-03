import java.util.*;

interface Payment {
    void pay(double amount);
}

interface Reward {
    void earnPoints(double amount);
}

class CreditCard implements Payment, Reward {

    String cardHolder;

    CreditCard(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    public void pay(double amount) {
        System.out.println("Payment of $" + amount + " made using Credit Card.");
    }

    public void earnPoints(double amount) {
        int points = (int)(amount / 10);
        System.out.println("Reward Points Earned: " + points);
    }
}

class UPI implements Payment {

    String upiId;

    UPI(String upiId) {
        this.upiId = upiId;
    }

    public void pay(double amount) {
        System.out.println("Payment of $" + amount + " made using UPI.");
    }
}

public class Solution {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Select Payment Method (1-CreditCard, 2-UPI):");
        int choice = s.nextInt();
        s.nextLine();

        System.out.println("Enter amount to pay:");
        double amount = s.nextDouble();

        Payment payment;

        if(choice == 1) {
            s.nextLine();
            System.out.println("Enter Card Holder Name:");
            String name = s.nextLine();

            CreditCard cc = new CreditCard(name);
            payment = cc;          // Polymorphism
            payment.pay(amount);
            cc.earnPoints(amount); // Interface method
        }
        else if(choice == 2) {
            s.nextLine();
            System.out.println("Enter UPI ID:");
            String id = s.nextLine();

            payment = new UPI(id); // Polymorphism
            payment.pay(amount);
        }
        else {
            System.out.println("Invalid choice.");
        }
    }
}