package controller;

import service.IssueService;

import java.util.Scanner;

public class MainController {

    public static void main(String[] args) {

        IssueService service = new IssueService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LIBRARY SYSTEM =====");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Book ID: ");
                int bookId = sc.nextInt();

                System.out.print("Enter Member ID: ");
                int memberId = sc.nextInt();

                service.issueBook(bookId, memberId);
            }

            else if (choice == 2) {

                System.out.print("Enter Issue ID: ");
                int issueId = sc.nextInt();

                System.out.print("Enter Book ID: ");
                int bookId = sc.nextInt();

                service.returnBook(issueId, bookId);
            }

            else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}