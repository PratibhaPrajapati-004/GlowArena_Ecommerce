/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import Model.CartItem;
import java.math.BigDecimal;
import java.sql.*;
import java.util.List;
import javax.swing.JOptionPane;
import java.util.ArrayList;

/**
 *
 * @author PRATIBHA
 */
public class OrderDao {
    public static int placeOrder(int userId, String name, String mobile, String email,List<CartItem> cart, BigDecimal total) {
        Connection con = null;
        try {
            con = ConnectionProviderClass.getcon();
            con.setAutoCommit(false);

            PreparedStatement po = con.prepareStatement(
                "INSERT INTO orders(user_id, total_amount, order_status, order_date, "
                + "customer_name, customer_mobile, customer_email) "
                + "VALUES (?,?,?,CURRENT_DATE,?,?,?) RETURNING order_id");
            po.setInt(1, userId);
            po.setBigDecimal(2, total);
            po.setString(3, "Placed");
            po.setString(4, name);
            po.setString(5, mobile);
            po.setString(6, email);
            ResultSet rs = po.executeQuery();
            rs.next();
            int orderId = rs.getInt(1);

            PreparedStatement stock = con.prepareStatement(
                "UPDATE products SET stock = stock - ? WHERE product_id=? AND stock >= ?");
            PreparedStatement pi = con.prepareStatement(
                "INSERT INTO order_items(order_id, product_id, quantity, price) VALUES (?,?,?,?)");
            for (CartItem c : cart) {
                stock.setInt(1, c.getQty());
                stock.setInt(2, c.getProductId());
                stock.setInt(3, c.getQty());
                if (stock.executeUpdate() == 0) {
                    con.rollback();
                    JOptionPane.showMessageDialog(null, "Not enough stock for " + c.getName());
                    return -1;
                }
                pi.setInt(1, orderId);
                pi.setInt(2, c.getProductId());
                pi.setInt(3, c.getQty());
                pi.setBigDecimal(4, c.getPrice());
                pi.executeUpdate();
            }

            PreparedStatement pp = con.prepareStatement(
                "INSERT INTO payments(order_id, payment_amount, payment_method, payment_status, payment_date) "
                + "VALUES (?,?,?,?,CURRENT_DATE)");
            pp.setInt(1, orderId);
            pp.setBigDecimal(2, total);
            pp.setString(3, "Cash");
            pp.setString(4, "Paid");
            pp.executeUpdate();

            con.commit();
            return orderId;
        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (SQLException ex) { }
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return -1;
        } finally {
            try { if (con != null) con.close(); } catch (SQLException ex) { }
        }
    }
    
    public static List<Object[]> getOrders(int userId, boolean all, String dateFilter) {
    List<Object[]> list = new ArrayList<>();
    String sql = "SELECT o.order_id, o.customer_name, o.customer_mobile, o.customer_email, "
        + "o.order_date, o.total_amount, u.email, o.order_status "
        + "FROM orders o LEFT JOIN users u ON u.user_id = o.user_id "
        + "WHERE CAST(o.order_date AS TEXT) LIKE ? "
        + (all ? "" : "AND o.user_id = ? ")
        + "ORDER BY o.order_id DESC";
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + dateFilter + "%");
            if (!all) ps.setInt(2, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
                    rs.getString(5), rs.getBigDecimal(6), rs.getString(7), rs.getString(8)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    return list;
    }

    public static List<Object[]> getItems(int orderId) {
        List<Object[]> list = new ArrayList<>();
            try (Connection con = ConnectionProviderClass.getcon()) {
                PreparedStatement ps = con.prepareStatement(
                    "SELECT p.product_name, oi.price, oi.quantity FROM order_items oi "
                    + "JOIN products p ON p.product_id = oi.product_id "
                    + "WHERE oi.order_id=? ORDER BY oi.item_id");
                ps.setInt(1, orderId);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    list.add(new Object[]{rs.getString(1), rs.getBigDecimal(2), rs.getInt(3)});
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        return list;
    }

    public static boolean updateStatus(int orderId, String newStatus) {
        Connection con = null;
        try {
            con = ConnectionProviderClass.getcon();
            con.setAutoCommit(false);

            PreparedStatement g = con.prepareStatement(
                "SELECT order_status FROM orders WHERE order_id=? FOR UPDATE");
            g.setInt(1, orderId);
            ResultSet rs = g.executeQuery();
            if (!rs.next()) {
                con.rollback();
                return false;
            }
            if ("Cancelled".equalsIgnoreCase(rs.getString(1))) {
                con.rollback();
                JOptionPane.showMessageDialog(null, "A cancelled order cannot be changed");
                return false;
            }

            if ("Cancelled".equalsIgnoreCase(newStatus)) {
                // put the stock back and mark the payment as refunded
                PreparedStatement r = con.prepareStatement(
                    "UPDATE products p SET stock = p.stock + oi.quantity "
                    + "FROM order_items oi WHERE oi.product_id = p.product_id AND oi.order_id = ?");
                r.setInt(1, orderId);
                r.executeUpdate();
                PreparedStatement pay = con.prepareStatement(
                    "UPDATE payments SET payment_status='Refunded' WHERE order_id=?");
                pay.setInt(1, orderId);
                pay.executeUpdate();
            }

            PreparedStatement u = con.prepareStatement(
                "UPDATE orders SET order_status=? WHERE order_id=?");
            u.setString(1, newStatus);
            u.setInt(2, orderId);
            u.executeUpdate();

            con.commit();
            return true;
        } catch (Exception e) {
            try { if (con != null) con.rollback(); } catch (SQLException ex) { }
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        } finally {
            try { if (con != null) con.close(); } catch (SQLException ex) { }
        }
    }
}
