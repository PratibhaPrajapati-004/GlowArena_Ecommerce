/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import Model.Category;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


/**
 *
 * @author PRATIBHA
 */
public class CategoryDao {
    public static boolean save(String name) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement chk = con.prepareStatement(
                "SELECT 1 FROM category WHERE LOWER(category_name)=LOWER(?)");
            chk.setString(1, name);
            if (chk.executeQuery().next()) {
                JOptionPane.showMessageDialog(null, "Category already exists");
                return false;
            }
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO category(category_name) VALUES (?)");
            ps.setString(1, name);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }

    public static List<Category> getAll() {
        List<Category> list = new ArrayList<>();
        try (Connection con = ConnectionProviderClass.getcon()) {
            ResultSet rs = con.createStatement().executeQuery(
                "SELECT category_id, category_name FROM category ORDER BY category_name");
            while (rs.next()) {
                Category c = new Category();
                c.setCategory_id(rs.getInt("category_id"));
                c.setCategory_name(rs.getString("category_name"));
                list.add(c);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
        return list;
    }

    public static boolean delete(int id) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM category WHERE category_id=?");
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }
}
