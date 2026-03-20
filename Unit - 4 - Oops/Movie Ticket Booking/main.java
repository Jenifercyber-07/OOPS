import java.util.*;

public class Solution {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int availableSeats = 50;

        System.out.println("Enter Customer Name:");
        String name = s.nextLine();

        String show;


        while (true) {
            try {
                System.out.println("Enter Show (Morning/Evening):");
                show = s.nextLine();

                if (!(show.equalsIgnoreCase("Morning") || show.equalsIgnoreCase("Evening"))) {
                    throw new IllegalArgumentException("Invalid show! Enter Morning or Evening.");
                }
                break;

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        int seats;

    
        while (true) {
            try {
                System.out.println("Enter number of seats:");
                seats = s.nextInt();

                if (seats <= 0) {
                    throw new IllegalArgumentException("Seats must be greater than 0");
                }

                if (seats > availableSeats) {
                    throw new IllegalArgumentException("Not enough seats available");
                }
                break;

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        int remaining = availableSeats - seats;

    
        System.out.println("Booking Successful!");
        System.out.println("Customer Name: " + name);
        System.out.println("Show: " + show);
        System.out.println("Seats Booked: " + seats);
        System.out.println("Remaining Seats: " + remaining);

        s.close();
    }
}