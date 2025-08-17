package com.canteen.dao;

import com.canteen.model.Item;
import com.canteen.util.DBUtil;

import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

public class ItemDAO {
    public List<Item> findAll() throws SQLException {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items ORDER BY id DESC";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                items.add(new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getBigDecimal("price"),
                        rs.getString("category")
                ));
            }
        }
        return items;
    }

    public void add(String name, BigDecimal price, String category) throws SQLException {
        String sql = "INSERT INTO items(name, price, category) VALUES (?,?,?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setBigDecimal(2, price);
            ps.setString(3, category);
            ps.executeUpdate();
        }
    }
}
