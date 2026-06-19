package main;

import dao.MemberDAO;
import model.Member;

import java.util.Scanner;

public class MemberMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MemberDAO dao = new MemberDAO();

        while (true) {

            System.out.println("\n===== Member Management System =====");
            System.out.println("1. Add Member");
            System.out.println("2. View Members");
            System.out.println("3. Update Member Email");
            System.out.println("4. Delete Member");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                // =========================
                // ADD MEMBER
                // =========================
                case 1:
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    Member m = new Member(name, email);
                    dao.addMember(m);
                    break;

                // =========================
                // VIEW MEMBERS
                // =========================
                case 2:
                    dao.viewMembers();
                    break;

                // =========================
                // UPDATE EMAIL ONLY
                // =========================
                case 3:
                    System.out.print("Enter Member ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    dao.updateMemberEmail(id, newEmail);
                    break;

                // =========================
                // DELETE MEMBER
                // =========================
                case 4:
                    System.out.print("Enter Member ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteMember(deleteId);
                    break;

                // =========================
                // EXIT
                // =========================
                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}