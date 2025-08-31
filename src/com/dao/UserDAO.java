package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Cart;
import com.model.Order;
import com.model.Products;
import com.model.User;
import com.util.DBConnection;

public class UserDAO {

    public boolean addUser(User user) {
        String query = "INSERT INTO Users (name, email, password, phone, address) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            return ps.executeUpdate() > 0;
        } catch (SQLException s) {
            s.printStackTrace();
            return false;
        }
    }

    // ✅ Normal login check
    public boolean loginUser(String email, String password) {
        String query = "SELECT * FROM Users WHERE email = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ✅ Login and get userId
    public int getUserIdIfValid(String email, String password) {
        String query = "SELECT user_id FROM Users WHERE email = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("user_id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // ❌ Invalid login
    }

    public boolean insertProduct(Products product) {
        String query = "INSERT INTO Products (name, description, price, stock, category) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());
            ps.setString(5, product.getCategory());
            return ps.executeUpdate() > 0;
        } catch (SQLException s) {
            s.printStackTrace();
            return false;
        }
    }

    public boolean removeProductById(int productId) {
        String query = "DELETE FROM Products WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, productId);
            return ps.executeUpdate() > 0;
        } catch (SQLException s) {
            s.printStackTrace();
            return false;
        }
    }

    // ✅ Admin - all orders
    public List<Order> fetchAllOrders() {
        List<Order> list = new ArrayList<>();
        String query = "SELECT * FROM Orders";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Order order = new Order();
                order.setOrder_id(rs.getInt("order_id"));
                order.setUser_id(rs.getInt("user_id"));
                order.setOrder_date(rs.getTimestamp("order_date").toLocalDateTime());
                order.setTotal_amount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                list.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ User - orders of that user only
    public List<Order> fetchOrdersByUserId(int userId) {
        List<Order> list = new ArrayList<>();
        String query = "SELECT * FROM Orders WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order order = new Order();
                    order.setOrder_id(rs.getInt("order_id"));
                    order.setUser_id(rs.getInt("user_id"));
                    order.setOrder_date(rs.getTimestamp("order_date").toLocalDateTime());
                    order.setTotal_amount(rs.getDouble("total_amount"));
                    order.setStatus(rs.getString("status"));
                    list.add(order);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<User> getAllUsers_1() {
        List<User> list = new ArrayList<>();
        String query = "SELECT * FROM Users";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User user = new User();
                user.setUser_id(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                list.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // show products
    public List<Products> fetchAllProducts() {
        List<Products> list = new ArrayList<>();
        String query = "SELECT * FROM Products";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Products product = new Products();
                product.setProduct_id(rs.getInt("product_id"));
                product.setName(rs.getString("name"));
                product.setDescription(rs.getString("description"));
                product.setPrice(rs.getDouble("price"));
                product.setStock(rs.getInt("stock"));
                product.setCategory(rs.getString("category"));
                list.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // add product to cart
    public boolean addToCart(Cart cart) {
        String query = "INSERT INTO Cart (user_id, product_id, quantity) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, cart.getUser_id());
            ps.setInt(2, cart.getProduct_id());
            ps.setInt(3, cart.getQuantity());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // show cart by user
    public List<Cart> getCartByUserId(int userId) {
        List<Cart> list = new ArrayList<>();
        String query = "SELECT * FROM Cart WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cart cart = new Cart();
                cart.setCart_id(rs.getInt("cart_id"));
                cart.setUser_id(rs.getInt("user_id"));
                cart.setProduct_id(rs.getInt("product_id"));
                cart.setQuantity(rs.getInt("quantity"));
                list.add(cart);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // get product price
    public double getProductPrice(int productId) {
        String query = "SELECT price FROM Products WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("price");
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting product price: " + e.getMessage());
            e.printStackTrace();
        }
        return 0.0;
    }

    // update stock
    public boolean updateProductStock(int productId, int newStock) {
        String query = "UPDATE Products SET stock = ? WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, newStock);
            ps.setInt(2, productId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("Error updating product stock: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // insert order
    public boolean insertOrder(int userId, double totalAmount, String status) {
        String query = "INSERT INTO Orders (user_id, order_date, total_amount, status) VALUES (?, NOW(), ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, userId);
            ps.setDouble(2, totalAmount);
            ps.setString(3, status);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.err.println("Error inserting order: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // get stock
    public int getProductStock(int productId) {
        String query = "SELECT stock FROM Products WHERE product_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("stock");
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting product stock: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }
}
