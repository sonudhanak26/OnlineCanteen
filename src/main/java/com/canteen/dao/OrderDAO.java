package com.canteen.dao;

import com.canteen.util.DBUtil;
import java.sql.*;
import java.util.*;

public class OrderDAO {
    public void placeOrder(int userId, int itemId, int quantity) throws SQLException {
        String sql = "INSERT INTO orders(user_id, item_id, quantity, status) VALUES (?,?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, itemId);
            ps.setInt(3, quantity);
            ps.setString(4, "PLACED");
            ps.executeUpdate();
        }
    }

    public List<String> findOrdersForUser(int userId) throws SQLException {
        String sql = "SELECT o.id, i.name, o.quantity, o.status FROM orders o JOIN items i ON o.item_id=i.id WHERE o.user_id=? ORDER BY o.id DESC";
        List<String> rows = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                rows.add("#" + rs.getInt("id") + " | " + rs.getString("name") + " x " + rs.getInt("quantity") + " | " + rs.getString("status"));
            }
        }
        return rows;
    }

    public List<String> findAllOrders() throws SQLException {
        String sql = "SELECT o.id, u.name as uname, i.name as iname, o.quantity, o.status FROM orders o JOIN users u ON o.user_id=u.id JOIN items i ON o.item_id=i.id ORDER BY o.id DESC";
        List<String> rows = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add("#" + rs.getInt("id") + " | " + rs.getString("uname") + " | " + rs.getString("iname") + " x " + rs.getInt("quantity") + " | " + rs.getString("status"));
            }
        }
        return rows;
    }
}
