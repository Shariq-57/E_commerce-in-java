package com.service;

import java.util.List;
import com.dao.UserDAO;
import com.model.Cart;
import com.model.Order;
import com.model.Products;
import com.model.User;

public class UserService {
    private UserDAO userDao = new UserDAO();

    // ========== User ==========
    public boolean addUser(User user) {
        return userDao.addUser(user);
    }

    // ✅ Old method (still useful if you just need true/false)
    public boolean loginUser(String email, String password) {
        return userDao.loginUser(email, password);
    }

    // ✅ New method (returns userId if login success, else -1)
    public int loginAndGetUserId(String email, String password) {
        return userDao.getUserIdIfValid(email, password);
    }

    public List<User> viewAllUsers() {
        return userDao.getAllUsers_1();	
    }

    // ========== Products ==========
    public boolean addProduct(Products pro) {
        return userDao.insertProduct(pro);
    }

    public boolean removeProductById(int productId) {
        return userDao.removeProductById(productId);
    }

    public List<Products> getAllProducts() {
        return userDao.fetchAllProducts();
    }

    // ========== Cart ==========
    public boolean addProductToCart(Cart cart) {
        if (cart.getQuantity() <= 0) {
            System.out.println("❌ Quantity must be greater than 0.");
            return false;
        }
        return userDao.addToCart(cart);
    }

    public List<Cart> viewCart(int userId) {
        return userDao.getCartByUserId(userId);
    }

    // ========== Orders ==========
    // For Admin (all orders)
    public List<Order> getAllOrders() {
        return userDao.fetchAllOrders();
    }

    // For User (only his orders)
    public List<Order> getOrdersByUserId(int userId) {
        return userDao.fetchOrdersByUserId(userId);
    }

    // Place order
    public boolean placeOrder(int userId, int productId, int quantity) {
        // 1. Check available stock
        int availableStock = userDao.getProductStock(productId);
        if (availableStock < quantity) {
            System.out.println("⚠ Not enough stock available. Only " + availableStock + " left.");
            return false;
        }

        // 2. Get product price
        double price = userDao.getProductPrice(productId);
        if (price <= 0) {
            System.out.println("❌ Product not found or price is invalid.");
            return false;
        }

        // 3. Calculate total amount
        double totalAmount = price * quantity;

        // 4. Update product stock
        boolean stockUpdated = userDao.updateProductStock(productId, availableStock - quantity);
        if (!stockUpdated) {
            System.out.println("❌ Failed to update stock.");
            return false;
        }

        // 5. Insert order with status "Pending"
        String status = "Pending";
        return userDao.insertOrder(userId, totalAmount, status);
    }
}
