package Library;

import java.util.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Library {

    public static void main(String args[]) {

    	  Connection con = DBConnection.getConnection();

        Scanner sc = new Scanner(System.in);

        HashMap<String, Book> books = new HashMap<>();
        HashMap<String, Issuebook> issuedBooks = new HashMap<>();
        
      
        while (true) {

            System.out.println("\n----Book Management System----");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:

                System.out.println("Enter book name:");
                String name = sc.nextLine();

                System.out.println("Enter price:");
                double price = sc.nextDouble();

                try {

                    String query = "INSERT INTO books VALUES (?,?)";
                    PreparedStatement ps = con.prepareStatement(query);

                    ps.setString(1, name);
                    ps.setDouble(2, price);

                    ps.executeUpdate();

                    System.out.println("Book added to database!");

                } catch(Exception e) {
                    System.out.println(e);
                }
                break;

                
            case 2:

                System.out.println("Enter book name to issue:");
                String issueName = sc.nextLine();

                try {

                    String checkQuery = "SELECT * FROM books WHERE name=?";
                    PreparedStatement ps1 = con.prepareStatement(checkQuery);
                    ps1.setString(1, issueName);

                    ResultSet rs = ps1.executeQuery();

                    if (rs.next()) {

                        Issuebook issue = new Issuebook(issueName);
                        issuedBooks.put(issueName, issue);

                        String query = "INSERT INTO issued_books VALUES (?,?)";
                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, issueName);
                        ps.setDate(2, java.sql.Date.valueOf(issue.issueDate));

                        ps.executeUpdate();

                        System.out.println("Book issued on: " + issue.issueDate);
                        System.out.println("Return within 7 days.");

                    } else {
                        System.out.println("Book not found in database.");
                    }

                } catch (Exception e) {
                    System.out.println(e);
                }

                break;
                
            case 3:

                System.out.println("Enter book name to return:");
                String returnName = sc.nextLine();

                try {

                    String checkQuery = "SELECT * FROM issued_books WHERE bookName=?";
                    PreparedStatement ps1 = con.prepareStatement(checkQuery);
                    ps1.setString(1, returnName);

                    ResultSet rs = ps1.executeQuery();

                    if (rs.next()) {

                        LocalDate issueDate = rs.getDate("issueDate").toLocalDate();
                        LocalDate returnDate = LocalDate.now();

                        long days = java.time.temporal.ChronoUnit.DAYS.between(issueDate, returnDate);

                        System.out.println("Book returned on: " + returnDate);
                        System.out.println("Total days: " + days);

                        if (days > 7) {
                            long lateDays = days - 7;
                            double fine = lateDays * 5;
                            System.out.println("Late by " + lateDays + " days.");
                            System.out.println("Fine: ₹" + fine);
                        } else {
                            System.out.println("Returned within time. No fine.");
                        }

                        String deleteQuery = "DELETE FROM issued_books WHERE bookName=?";
                        PreparedStatement ps2 = con.prepareStatement(deleteQuery);
                        ps2.setString(1, returnName);
                        ps2.executeUpdate();

                    } else {
                        System.out.println("Book was not issued.");
                    }

                } catch (Exception e) {
                    System.out.println(e);
                }

                break;

            case 4:
                System.exit(0);

            default:
                System.out.println("Invalid choice");
            }
        }
    }
}