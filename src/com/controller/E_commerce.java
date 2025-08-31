package com.controller;

import java.util.Scanner;
import com.AdminPotal.AdminOperation;
import com.model.User;
import com.service.UserService;
import com.userOperatiions.User_Data;

public class E_commerce {
    public static void main(String[] args) {
        UserService service = new UserService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Welcome to E-Commerce =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Choose your option = ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.println("\n--- User Registration ---");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String password = sc.nextLine();

                System.out.print("Phone: ");
                String phone = sc.nextLine();

                System.out.print("Address: ");
                String address = sc.nextLine();

                boolean add = service.addUser(new User(name, email, password, phone, address));

                if (add) {
                    System.out.println("✅ Registered successfully.");
                } else {
                    System.out.println("❌ Registration failed. Please try again.");
                }

            } else if (choice == 2) {
                while (true) {
                    System.out.println("\n1. User Login");
                    System.out.println("2. Admin Login");
                    System.out.println("3. Back");

                    System.out.print("Choose your option = ");
                    int loginChoic = Integer.parseInt(sc.nextLine());

                    if (loginChoic == 1) {
                        User_Data uData = new User_Data();
                        if (uData.loginUser()) {
                            uData.userMenu_1();  // only if login success
                        }
                    } else if (loginChoic == 2) {
                        System.out.print("Enter admin username: ");
                        String adminUser = sc.nextLine();

                        System.out.print("Enter admin password: ");
                        String adminPass = sc.nextLine();

                        if (adminUser.equals("admin") && adminPass.equals("admin123")) {
                            System.out.println("✅ Admin login successful.");
                            new AdminOperation().adminMenu();
                        } else {
                            System.out.println("❌ Admin login failed.");
                        }
                    } else {
                        break; // back to main menu
                    }
                }

            } else if (choice == 3) {
                System.out.println("👋 Exiting... Thank you!");
                break;
            } else {
                System.out.println("⚠ Invalid input.");
            }
        }
        sc.close();
    }
}
