import java.util.*;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
    }
}

public class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Contact> contacts = new ArrayList<>();

        while (true) {
            try {
                System.out.println("--- Contact Management ---");
                System.out.println("1. Add Contact");
                System.out.println("2. View All Contacts");
                System.out.println("3. Search Contact");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                if (choice == 1) {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    if (!phone.matches("\\d{10}")) {
                        throw new IllegalArgumentException("Phone number must be 10 digits");
                    }

                    contacts.add(new Contact(name, phone));
                    System.out.println("Contact added successfully!");
                }

                else if (choice == 2) {
                    if (contacts.isEmpty()) {
                        System.out.println("No contacts found!");
                    } else {
                        for (Contact c : contacts) {
                            System.out.println("----------------");
                            c.display();
                        }
                    }
                }

                else if (choice == 3) {
                    System.out.print("Enter name to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (Contact c : contacts) {
                        if (c.name.equalsIgnoreCase(search)) {
                            c.display();
                            found = true;
                        }
                    }

                    if (!found) {
                        throw new NoSuchElementException("Contact not found");
                    }
                }

                else if (choice == 4) {
                    System.out.println("Exiting...");
                    break;
                }

                else {
                    throw new IllegalArgumentException("Invalid choice");
                }
            }

            catch (InputMismatchException e) {
                System.out.println("Error: Enter valid number!");
                sc.nextLine(); // clear buffer
            }

            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            catch (NoSuchElementException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}