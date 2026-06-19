package main;

import dao.UserDAO;
import java.util.Scanner;

public class LoginMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // =========================
        // TAKE INPUT
        // =========================
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        // =========================
        // CALL DAO
        // =========================
        UserDAO dao = new UserDAO();

        String role = dao.login(username, password);

        // =========================
        // CHECK RESULT
        // =========================
        if (role == null) {
            System.out.println("❌ Invalid Login");
        } else if (role.equals("ADMIN")) {
            System.out.println("✅ Welcome Admin");
            System.out.println("You have full access to Library System");
        } else {
            System.out.println("👤 Welcome User");
            System.out.println("You have limited access");
        }

        sc.close();
    }
}
