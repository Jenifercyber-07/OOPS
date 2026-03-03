import java.util.*;
public class Solution {
public static void main(String[] args) {
Scanner s = new Scanner(System.in);
System.out.println("Enter the Book Name:");
String a = s.nextLine();
System.out.println("Enter the Author Name:");
String b = s.nextLine();
System.out.println("Enter the Department:");
String c = s.nextLine();
System.out.println("Enter the Year:");
int d = s.nextInt();
s.nextLine();
System.out.println("Enter the Book ID:");
long e = s.nextLong();
Library l = new Library(a, b, c, d, e);
l.display();
}
}
class Library {
String bookName;
String author;
String department;
int year;
long bookId;
Library(String a, String b, String c, int d, long e) {
this.bookName = a;
this.author = b;
this.department = c;
this.year = d;
this.bookId = e;
}
void display() {
System.out.println("\nLibrary Book Details:");
System.out.println("Book Name: " + bookName);
System.out.println("Author: " + author);
System.out.println("Department: " + department);
System.out.println("Year: " + year);
System.out.println("Book ID: " + bookId);
}
}