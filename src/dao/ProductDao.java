/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
import java.math.BigDecimal;
import java.sql.*;
import javax.swing.JOptionPane;
import Model.Product;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PRATIBHA
 */
public class ProductDao {
     public static boolean save(String name, String description, String brand, BigDecimal price, String skinType, String category, int stock) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement chk = con.prepareStatement(
                "SELECT 1 FROM products WHERE LOWER(product_name)=LOWER(?) AND LOWER(brand)=LOWER(?)");
            chk.setString(1, name);
            chk.setString(2, brand);
            if (chk.executeQuery().next()) {
                JOptionPane.showMessageDialog(null, "This product already exists");
                return false;
            }
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO products(product_name, description, brand, price, skin_type, category, stock) "
                + "VALUES (?,?,?,?,?,?,?)");
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setString(3, brand);
            ps.setBigDecimal(4, price);
            ps.setString(5, skinType);
            ps.setString(6, category);
            ps.setInt(7, stock);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }
     
    public static List<Product> getAll() {
    List<Product> list = new ArrayList<>();
    try (Connection con = ConnectionProviderClass.getcon()) {
        ResultSet rs = con.createStatement().executeQuery(
            "SELECT product_id, product_name, category, price, brand, skin_type, stock, description "
            + "FROM products ORDER BY product_id");
        while (rs.next()) {
            Product p = new Product();
            p.setProduct_id(rs.getInt("product_id"));
            p.setProduct_name(rs.getString("product_name"));
            p.setCategory(rs.getString("category"));
            p.setPrice(rs.getBigDecimal("price"));
            p.setBrand(rs.getString("brand"));
            p.setSkin_type(rs.getString("skin_type"));
            p.setStock(rs.getInt("stock"));
            p.setDescription(rs.getString("description"));
            list.add(p);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
    return list;
    }

    public static boolean update(Product p) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE products SET product_name=?, category=?, price=?, brand=?, "
                + "skin_type=?, stock=?, description=? WHERE product_id=?");
            ps.setString(1, p.getProduct_name());
            ps.setString(2, p.getCategory());
            ps.setBigDecimal(3, p.getPrice());
            ps.setString(4, p.getBrand());
            ps.setString(5, p.getSkin_type());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getDescription());
            ps.setInt(8, p.getProduct_id());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE product_id=?");
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            if ("23503".equals(e.getSQLState())) {
                JOptionPane.showMessageDialog(null,
                    "This product is used in existing orders and cannot be deleted");
            } else {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
            return false;
        }
    }
}
