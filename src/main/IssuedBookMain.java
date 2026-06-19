package main;

import dao.IssuedBookDAO;

import java.util.Scanner;

public class IssuedBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        IssuedBookDAO dao = new IssuedBookDAO();

        while (true) {

            System.out.println("\n===== Issued Books System =====");
            System.out.println("1. Issue Book");
            System.out.println("2. View Issued Books");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();

                    dao.issueBook(bookId, memberId);
                    break;

                case 2:
                    dao.viewIssuedBooks();
                    break;

                case 3:
                    System.out.print("Enter Issue ID: ");
                    int issueId = sc.nextInt();

                    dao.returnBook(issueId);
                    break;

                case 4:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
