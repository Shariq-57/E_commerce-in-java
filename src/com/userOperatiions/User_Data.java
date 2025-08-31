package com.userOperatiions;

import java.util.List;
import java.util.Scanner;
import com.model.Cart;
import com.model.Order;
import com.model.Products;
import com.service.UserService;

public class User_Data {
    UserService servise = new UserService();
    Scanner sc = new Scanner(System.in);

    private int loggedInUserId = -1;

    public boolean loginUser() {
        System.out.println("\n--- User Login ---");
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        // Service should return userId if login success
        int userId = servise.loginAndGetUserId(email, password);

        if (userId > 0) {
            loggedInUserId = userId;
            System.out.println("✅ Login successfully.");
            return true;
        } else {
            System.out.println("❌ Login failed. Please try again.");
            return false;
        }
    }

    public void userMenu_1() {
        while (true) {
            System.out.println("\n====== User Dashboard ======");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Place Order");
            System.out.println("5. View My Orders");
            System.out.println("6. Logout");

            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    List<Products> products = servise.getAllProducts();
                    if (products.isEmpty()) {
                        System.out.println("❌ No products found.");
                    } else {
                        products.forEach(System.out::println);
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int productId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());

                    Cart cart = new Cart(loggedInUserId, productId, qty);
                    boolean added = servise.addProductToCart(cart);
                    System.out.println(added ? "✅ Product added to cart." : "❌ Failed to add.");
                    break;

                case 3:
                    List<Cart> list = servise.viewCart(loggedInUserId);
                    if (list.isEmpty()) {
                        System.out.println("🛒 Cart is empty.");
                    } else {
                        list.forEach(System.out::println);
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int productId1 = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Quantity: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    boolean success = servise.placeOrder(loggedInUserId, productId1, quantity);
                    System.out.println(success ? "✅ Order placed successfully!" : "❌ Failed to place order.");
                    break;

                case 5:
                    List<Order> orders = servise.getOrdersByUserId(loggedInUserId);
                    if (orders.isEmpty()) {
                        System.out.println("❌ No orders found.");
                    } else {
                        orders.forEach(System.out::println);
                    }
                    break;

                case 6:
                    System.out.println("👋 Logging out...");
                    loggedInUserId = -1;
                    return;

                default:
                    System.out.println("⚠ Invalid input.");
            }
        }
    }
}
