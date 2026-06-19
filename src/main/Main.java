package main;

import dao.BookDAO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book Quantity");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Enter valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());

                    dao.addBook(title, author, qty);
                    break;

                case 2:
                    dao.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Quantity: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    dao.updateBookQuantity(id, quantity);
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    dao.deleteBook(deleteId);
                    break;

                case 5:
                    System.out.println("👋 Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        }
    }
}

