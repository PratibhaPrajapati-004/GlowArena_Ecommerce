/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import Model.User;
import java.security.MessageDigest;
import java.sql.*;
import java.util.Locale;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

    public static String hash(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            StringBuilder sb = new StringBuilder();
            for (byte b : md.digest(s.getBytes("UTF-8")))
                sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void Save(User users) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement chk = con.prepareStatement("SELECT 1 FROM users WHERE email=?");
            chk.setString(1, users.getEmail());
            if (chk.executeQuery().next()) {
                JOptionPane.showMessageDialog(null, "Email already registered");
                return;
            }
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(user_name, email, phone_no, password, security_question, security_answer) VALUES (?,?,?,?,?,?)");
            ps.setString(1, users.getUser_name());
            ps.setString(2, users.getEmail());
            ps.setLong(3, Long.parseLong(users.getPhone_no()));   // if phone_no is BIGINT: ps.setLong(3, Long.parseLong(users.getPhone_no()));
            ps.setString(4, hash(users.getPassword()));
            ps.setString(5, users.getSecurity_question());
            ps.setString(6, hash(users.getSecurity_answer(). trim().toLowerCase()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registered successfully! Wait for admin verification.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public static User LOGIN(String email, String password) {
        User users = null;
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, hash(password));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                users = new User();
                users.setUser_id(rs.getInt("user_id"));
                users.setUser_name(rs.getString("user_name"));
                users.setEmail(rs.getString("email"));
                users.setStatus(rs.getString("status"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
        return users;
    }

    public static boolean ADMIN_LOGIN(String email, String password) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT 1 FROM admin WHERE email_id=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, hash(password));
            return ps.executeQuery().next();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean isAdmin(String email) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement("SELECT 1 FROM admin WHERE email_id=?");
            ps.setString(1, email);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }
    }
    
    public static String getSecurityQuestion(String email) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT security_question FROM users WHERE email=?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString(1);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
        return null;
    }

    public static boolean resetPassword(String email, String answer, String newPassword) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE users SET password=? WHERE email=? AND security_answer=?");
            ps.setString(1, hash(newPassword));
            ps.setString(2, email);
            ps.setString(3, hash(answer.trim().toLowerCase()));
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }
    
    public static List<Object[]> getUsersForVerification(String search) {
    List<Object[]> list = new ArrayList<>();
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT user_id, user_name, email, phone_no, address, security_question, "
                + "COALESCE(status,'pending') FROM users "
                + "WHERE user_name ILIKE ? OR email ILIKE ? OR CAST(phone_no AS TEXT) LIKE ? "
                + "ORDER BY user_id");
            String s = "%" + search + "%";
            ps.setString(1, s);
            ps.setString(2, s);
            ps.setString(3, s);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3),
                    rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7)});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    return list;
    }

    public static boolean updateStatus(int id, String status) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement("UPDATE users SET status=? WHERE user_id=?");
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }
    
    public static User getByEmail(String email) {
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT user_id, user_name, email, phone_no FROM users WHERE LOWER(email)=LOWER(?)");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setUser_id(rs.getInt(1));
                u.setUser_name(rs.getString(2));
                u.setEmail(rs.getString(3));
                u.setPhone_no(rs.getString(4));
                return u;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    return null;
    }
    
    public static boolean changePassword(String email, String oldPass, String newPass) {
    boolean admin = isAdmin(email);
    String sql = admin
        ? "UPDATE admin SET password=? WHERE email_id=? AND password=?"
        : "UPDATE users SET password=? WHERE email=? AND password=?";
        try (Connection con = ConnectionProviderClass.getcon()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, hash(newPass));
            ps.setString(2, email);
            ps.setString(3, hash(oldPass));
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            return false;
        }
    }

}