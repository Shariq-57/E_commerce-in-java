package com.AdminPotal;

import java.util.List;
import java.util.Scanner;

import com.model.Order;
import com.model.Products;
import com.model.User;
import com.service.UserService;

public class AdminOperation {
	UserService servise = new UserService();
	Scanner sc = new Scanner(System.in);

	public void adminMenu() {
		while (true) {
			System.out.println("\n===== Admin Menu =====");
			System.out.println("1. View All Users");
			System.out.println("2. View Orders");
			System.out.println("3. Add Product");
			System.out.println("4. Remove Product");
			System.out.println("5. Logout");

			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1:
				System.out.println("📋 Viewing all users...");
				List<User> users = servise.viewAllUsers();
				if (users.isEmpty()) {
					System.out.println("⚠️ No users found.");
				} else {
					for (User user : users) {
						System.out.println(user);
					}
				}
				break;

			case 2:
				System.out.println("📦 Viewing all orders...");
				List<Order> orders = servise.getAllOrders();

				if (orders.isEmpty()) {
					System.out.println("❌ No orders found.");
				} else {
					for (Order order : orders) {
						System.out.println(order);
					}
				}

				break;

			case 3:
				System.out.println("➕ Adding a new product...");

				System.out.print("Enter product name: ");
				String name = sc.nextLine();

				System.out.print("Enter product description: ");
				String description = sc.nextLine();

				System.out.print("Enter product price: ");
				double price = Double.parseDouble(sc.nextLine());

				System.out.print("Enter stock quantity: ");
				int stock = Integer.parseInt(sc.nextLine());

				System.out.print("Enter product category: ");
				String category = sc.nextLine();

				Products pro = new Products(name, description, price, stock, category);
				boolean added = servise.addProduct(pro);

				if (added) {
					System.out.println("✅ Product added successfully.");
				} else {
					System.out.println("❌ Failed to add product.");
				}

				break;

			case 4:
				System.out.println(".Remove Product");
				System.out.println("Enter id");
				int id = Integer.parseInt(sc.nextLine());
				servise.removeProductById(id);

				System.out.println("Product Removed successfully.");

				break;

			case 5:
				System.out.println("🔒 Logging out from Admin...");
				return;

			default:
				System.out.println("⚠️ Invalid option. Please try again.");
			}
		}
	}

}