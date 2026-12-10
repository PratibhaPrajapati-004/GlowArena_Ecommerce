/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package glow_arena;

import Model.CartItem;
import Model.Category;
import Model.Product;
import Model.User;
import dao.CategoryDao;
import dao.OrderDao;
import dao.ProductDao;
import dao.UserDao;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PRATIBHA
 */
public class PlaceOrder_Page extends javax.swing.JFrame {

    /**
     * Creates new form PlaceOrder_Page
     */
    private String email;
    private int userId = 0;
    private final List<Product> shown = new ArrayList<>();
    private final List<CartItem> cart = new ArrayList<>();
    private Product selected = null;
    private BigDecimal grandTotal = BigDecimal.ZERO;
    private final String emailPattern = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";

    public PlaceOrder_Page() {
        this("");
    }
    
    public PlaceOrder_Page(String userEmail) {
        initComponents();
        email = (userEmail == null || userEmail.isEmpty()) ? Session.email : userEmail;
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

        tblProducts.setModel(new DefaultTableModel(new Object[][]{}, new String[]{"Name"}) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        });
        tblCart.setModel(new DefaultTableModel(new Object[][]{},
                new String[]{"Name", "Price", "Quantity", "Total"}) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        });
        txtProdName.setEditable(false);
        txtProdPrice.setEditable(false);
        txtProdTotal.setEditable(false);
        spnQuantity.setModel(new javax.swing.SpinnerNumberModel(0, 0, 100, 1));
        lblBillId.setText("-");
        lblGrandTotal.setText("0.00");

        User u = UserDao.getByEmail(email);
        if (u != null) {
            userId = u.getUser_id();
            txtCustName.setText(u.getUser_name());
            txtCustMobile.setText(u.getPhone_no());
            txtCustEmail.setText(u.getEmail());
        }
        loadCategories();
        loadProducts();
    }

    private void loadCategories() {
        cmbCategory.removeAllItems();
        cmbCategory.addItem("All");
        for (Category c : CategoryDao.getAll()) {
            cmbCategory.addItem(c.getCategory_name());
        }
    }

    private void loadProducts() {
        String cat = cmbCategory.getSelectedItem() == null ? "All" : cmbCategory.getSelectedItem().toString();
        String q = txtSearch.getText().trim().toLowerCase();
        DefaultTableModel m = (DefaultTableModel) tblProducts.getModel();
        m.setRowCount(0);
        shown.clear();
        for (Product p : ProductDao.getAll()) {
            if (p.getStock() <= 0) continue;
            if (!cat.equals("All") && !cat.equals(p.getCategory())) continue;
            if (!q.isEmpty() && !p.getProduct_name().toLowerCase().contains(q)) continue;
            shown.add(p);
            m.addRow(new Object[]{p.getProduct_name()});
        }
    }

    private void updateLineTotal() {
        if (selected == null) {
            txtProdTotal.setText("");
            return;
        }
        int q = (Integer) spnQuantity.getValue();
        txtProdTotal.setText(selected.getPrice().multiply(BigDecimal.valueOf(q)).toPlainString());
    }

    private void clearSelection() {
        selected = null;
        txtProdName.setText("");
        txtProdPrice.setText("");
        txtProdTotal.setText("");
        spnQuantity.setValue(0);
        tblProducts.clearSelection();
    }

    private void refreshCart() {
        DefaultTableModel m = (DefaultTableModel) tblCart.getModel();
        m.setRowCount(0);
        grandTotal = BigDecimal.ZERO;
        for (CartItem c : cart) {
            m.addRow(new Object[]{c.getName(), c.getPrice(), c.getQty(), c.getTotal()});
            grandTotal = grandTotal.add(c.getTotal());
        }
        lblGrandTotal.setText(grandTotal.toPlainString());
    }

    private void showBill(int billId, String name, String mobile, String mail) {
        StringBuilder sb = new StringBuilder();
        sb.append("                GLOWARENA\n");
        sb.append("          Shop - Style - Shine\n");
        sb.append("------------------------------------------\n");
        sb.append("Bill ID : ").append(billId).append("\n");
        sb.append("Date    : ").append(new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm")
                .format(new java.util.Date())).append("\n");
        sb.append("Name    : ").append(name).append("\n");
        sb.append("Mobile  : ").append(mobile).append("\n");
        sb.append("Email   : ").append(mail).append("\n");
        sb.append("------------------------------------------\n");
        sb.append(String.format("%-20s %7s %3s %9s\n", "Item", "Price", "Qty", "Total"));
        for (CartItem c : cart) {
            String n = c.getName().length() > 20 ? c.getName().substring(0, 20) : c.getName();
            sb.append(String.format("%-20s %7s %3d %9s\n", n, c.getPrice().toPlainString(),
                    c.getQty(), c.getTotal().toPlainString()));
        }
        sb.append("------------------------------------------\n");
        sb.append(String.format("%-31s %10s\n", "GRAND TOTAL (Rs.)", grandTotal.toPlainString()));
        sb.append("------------------------------------------\n");
        sb.append("        Thank you for shopping!\n");

        javax.swing.JTextArea area = new javax.swing.JTextArea(sb.toString());
        area.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        area.setEditable(false);
        area.setRows(20);
        area.setColumns(44);

        Object[] options = {"Print", "Close"};
        int ch = JOptionPane.showOptionDialog(this, new javax.swing.JScrollPane(area), "Bill",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (ch == 0) {
            try {
                area.print();
            } catch (java.awt.print.PrinterException e) {
                JOptionPane.showMessageDialog(this, "Could not print: " + e.getMessage());
            }
        }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnClose = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        lblBillId = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtCustName = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtCustMobile = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtCustEmail = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        txtProdName = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtProdPrice = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        spnQuantity = new javax.swing.JSpinner();
        jLabel13 = new javax.swing.JLabel();
        txtProdTotal = new javax.swing.JTextField();
        btnClear = new javax.swing.JButton();
        btnAddToCart = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        jLabel14 = new javax.swing.JLabel();
        lblGrandTotal = new javax.swing.JLabel();
        btnGenerate = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/place order.png"))); // NOI18N
        jLabel1.setText("Place Order");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 38, -1, -1));

        btnClose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png"))); // NOI18N
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });
        getContentPane().add(btnClose, new org.netbeans.lib.awtextra.AbsoluteConstraints(1325, 13, 29, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Bill ID:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 113, -1, -1));

        lblBillId.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblBillId.setText("--");
        getContentPane().add(lblBillId, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setText("Customer details:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 157, -1, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Name");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 207, -1, -1));

        txtCustName.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtCustName, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 242, 296, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Mobile no.");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 310, -1, -1));

        txtCustMobile.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtCustMobile, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 345, 296, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Email");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 413, -1, -1));

        txtCustEmail.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtCustEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(42, 448, 296, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Category:");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(387, 113, -1, -1));

        cmbCategory.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cmbCategory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbCategoryActionPerformed(evt);
            }
        });
        getContentPane().add(cmbCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(387, 154, 292, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Search:");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(387, 207, -1, -1));

        txtSearch.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });
        getContentPane().add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(387, 242, 292, -1));

        tblProducts.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name"
            }
        ));
        tblProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblProducts);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(387, 284, 292, 390));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Name:");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 113, -1, -1));

        txtProdName.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtProdName, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 156, 250, -1));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText("Price:");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(1033, 113, -1, -1));

        txtProdPrice.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtProdPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(1033, 156, 260, -1));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText("Quantity:");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 207, -1, -1));

        spnQuantity.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        spnQuantity.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                spnQuantityStateChanged(evt);
            }
        });
        getContentPane().add(spnQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 242, 250, -1));

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel13.setText("Total:");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(1033, 207, -1, -1));

        txtProdTotal.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txtProdTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(1033, 242, 260, -1));

        btnClear.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnClear.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/clear.png"))); // NOI18N
        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });
        getContentPane().add(btnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 284, -1, -1));

        btnAddToCart.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnAddToCart.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add to cart.png"))); // NOI18N
        btnAddToCart.setText("Add to Cart");
        btnAddToCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCartActionPerformed(evt);
            }
        });
        getContentPane().add(btnAddToCart, new org.netbeans.lib.awtextra.AbsoluteConstraints(1156, 284, -1, -1));

        tblCart.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tblCart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Price", "Quantity", "Total"
            }
        ));
        tblCart.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCartMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblCart);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 331, 560, 340));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setText("Grand total (Rs.):");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 700, -1, -1));

        lblGrandTotal.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblGrandTotal.setText("000");
        getContentPane().add(lblGrandTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 700, -1, -1));

        btnGenerate.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnGenerate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/generate bill & print.png"))); // NOI18N
        btnGenerate.setText("Generate Bill and Print");
        btnGenerate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerateActionPerformed(evt);
            }
        });
        getContentPane().add(btnGenerate, new org.netbeans.lib.awtextra.AbsoluteConstraints(1080, 700, -1, -1));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/GlowArena_Place_Order_Background_1366x768.jpg"))); // NOI18N
        jLabel16.setText("jLabel16");
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1370, 780));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerateActionPerformed
        // TODO add your handling code here:
        String name = txtCustName.getText().trim();
        String mobile = txtCustMobile.getText().trim();
        String mail = txtCustEmail.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter customer name");
            return;
        }
        if (!mobile.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Mobile number must be 10 digits");
            return;
        }
        if (!mail.matches(emailPattern)) {
            JOptionPane.showMessageDialog(this, "Enter a valid email");
            return;
        }
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "The cart is empty");
            return;
        }
        if (userId == 0) {
            JOptionPane.showMessageDialog(this, "Could not find your account. Please login again");
            return;
        }

        int billId = OrderDao.placeOrder(userId, name, mobile, mail, cart, grandTotal);
        if (billId < 0) return;

        lblBillId.setText(String.valueOf(billId));
        showBill(billId, name, mobile, mail);

        cart.clear();
        refreshCart();
        clearSelection();
        loadProducts();
    }//GEN-LAST:event_btnGenerateActionPerformed

    private void cmbCategoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCategoryActionPerformed
        // TODO add your handling code here:
        loadProducts();
    }//GEN-LAST:event_cmbCategoryActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        // TODO add your handling code here:
        loadProducts();
    }//GEN-LAST:event_txtSearchKeyReleased

    private void tblProductsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProductsMouseClicked
        // TODO add your handling code here:
        int row = tblProducts.getSelectedRow();
        if (row < 0 || row >= shown.size()) return;
        selected = shown.get(row);
        txtProdName.setText(selected.getProduct_name());
        txtProdPrice.setText(selected.getPrice().toPlainString());
        spnQuantity.setValue(1);
        updateLineTotal();
    }//GEN-LAST:event_tblProductsMouseClicked

    private void spnQuantityStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_spnQuantityStateChanged
        // TODO add your handling code here:
        updateLineTotal();
    }//GEN-LAST:event_spnQuantityStateChanged

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        // TODO add your handling code here:
        clearSelection();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnAddToCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCartActionPerformed
        // TODO add your handling code here:
        if (selected == null) {
        JOptionPane.showMessageDialog(this, "Select a product first");
        return;
    }
        int qty = (Integer) spnQuantity.getValue();
        if (qty <= 0) {
            JOptionPane.showMessageDialog(this, "Quantity must be at least 1");
            return;
        }
        CartItem existing = null;
        for (CartItem c : cart) {
            if (c.getProductId() == selected.getProduct_id()) existing = c;
        }
        int already = existing == null ? 0 : existing.getQty();
        if (already + qty > selected.getStock()) {
            JOptionPane.showMessageDialog(this, "Only " + selected.getStock() + " in stock");
            return;
        }
        if (existing != null) {
            existing.setQty(already + qty);
        } else {
            cart.add(new CartItem(selected.getProduct_id(), selected.getProduct_name(),
                    selected.getPrice(), qty));
        }
        refreshCart();
        clearSelection();
    }//GEN-LAST:event_btnAddToCartActionPerformed

    private void tblCartMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCartMouseClicked
        // TODO add your handling code here:
        int row = tblCart.getSelectedRow();
        if (row < 0 || row >= cart.size()) return;
        int a = JOptionPane.showConfirmDialog(this,
                "Remove \"" + cart.get(row).getName() + "\" from the cart?", "Remove",
                JOptionPane.YES_NO_OPTION);
        if (a == JOptionPane.YES_OPTION) {
            cart.remove(row);
            refreshCart();
        }
    }//GEN-LAST:event_tblCartMouseClicked

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PlaceOrder_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PlaceOrder_Page().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddToCart;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnGenerate;
    private javax.swing.JComboBox<String> cmbCategory;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBillId;
    private javax.swing.JLabel lblGrandTotal;
    private javax.swing.JSpinner spnQuantity;
    private javax.swing.JTable tblCart;
    private javax.swing.JTable tblProducts;
    private javax.swing.JTextField txtCustEmail;
    private javax.swing.JTextField txtCustMobile;
    private javax.swing.JTextField txtCustName;
    private javax.swing.JTextField txtProdName;
    private javax.swing.JTextField txtProdPrice;
    private javax.swing.JTextField txtProdTotal;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
