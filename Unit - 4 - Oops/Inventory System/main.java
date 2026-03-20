import java.util.*;

class Product {
    int id;
    String name;
    int quantity;

    Product(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Quantity: " + quantity);
    }
}

public class Solution {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        HashMap<Integer, Product> inventory = new HashMap<>();

        while (true) {
            System.out.println("--- Inventory Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Product");
            System.out.println("3. Display All Products");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = s.nextInt();

            if (choice == 1) {
                System.out.print("Enter Product ID: ");
                int id = s.nextInt();
                s.nextLine();

                System.out.print("Enter Product Name: ");
                String name = s.nextLine();

                System.out.print("Enter Quantity: ");
                int qty = s.nextInt();

                inventory.put(id, new Product(id, name, qty));
                System.out.println("Product added successfully!");
            }

            else if (choice == 2) {
                System.out.print("Enter Product ID to view: ");
                int searchId = s.nextInt();

                if (inventory.containsKey(searchId)) {
                    inventory.get(searchId).display();
                } else {
                    System.out.println("Product not found!");
                }
            }

            else if (choice == 3) {
                if (inventory.isEmpty()) {
                    System.out.println("Inventory is empty!");
                } else {
                    for (Product p : inventory.values()) {
                        System.out.println("----------------");
                        p.display();
                    }
                }
            }

            else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        s.close();
    }
}