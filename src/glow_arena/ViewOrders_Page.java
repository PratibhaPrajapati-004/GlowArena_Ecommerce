/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package glow_arena;

import Model.User;
import dao.OrderDao;
import dao.UserDao;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PRATIBHA
 */
public class ViewOrders_Page extends javax.swing.JFrame {

    /**
     * Creates new form ViewOrders_Page
     */
    private String email;
    private int userId = 0;
    private boolean admin = false;
    private boolean loading = false;

    public ViewOrders_Page() {
        this("");
    }

    public ViewOrders_Page(String userEmail) {
        initComponents();
        email = (userEmail == null || userEmail.isEmpty()) ? Session.email : userEmail;
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

        admin = UserDao.isAdmin(email);
        if (!admin) {
            System.out.println("ViewOrders email=[" + email + "] userId=" + userId + " admin=" + admin);
            User u = UserDao.getByEmail(email);
            if (u != null) userId = u.getUser_id();
        }
        lblChangeOrder.setVisible(admin);
        cmbOrderId.setVisible(admin);

        tblOrders.setModel(new DefaultTableModel(new Object[][]{},
                new String[]{"ID", "Name", "Mobile no.", "Email", "Date", "Total amount", "Created by", "Status"}) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        });
        tblOrders.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        int[] widths = {40, 140, 100, 190, 90, 100, 190, 90};
        for (int i = 0; i < widths.length; i++) {
            tblOrders.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        loadTable();
    }

    private void loadTable() {
        DefaultTableModel m = (DefaultTableModel) tblOrders.getModel();
        m.setRowCount(0);
        loading = true;
        cmbOrderId.removeAllItems();
        cmbOrderId.addItem("Select...");
        for (Object[] r : OrderDao.getOrders(userId, admin, txtDate.getText().trim())) {
            m.addRow(r);
            cmbOrderId.addItem(String.valueOf(r[0]));
        }
        loading = false;
    }

    private String cell(int row, int col) {
        Object v = tblOrders.getValueAt(row, col);
        return v == null ? "" : v.toString();
    }

    private void showBill(int row) {
        int id = Integer.parseInt(cell(row, 0));
        StringBuilder sb = new StringBuilder();
        sb.append("                GLOWARENA\n");
        sb.append("          Shop - Style - Shine\n");
        sb.append("------------------------------------------\n");
        sb.append("Bill ID : ").append(id).append("\n");
        sb.append("Date    : ").append(cell(row, 4)).append("\n");
        sb.append("Name    : ").append(cell(row, 1)).append("\n");
        sb.append("Mobile  : ").append(cell(row, 2)).append("\n");
        sb.append("Email   : ").append(cell(row, 3)).append("\n");
        sb.append("Status  : ").append(cell(row, 7)).append("\n");
        sb.append("------------------------------------------\n");
        sb.append(String.format("%-20s %7s %3s %9s\n", "Item", "Price", "Qty", "Total"));
        for (Object[] it : OrderDao.getItems(id)) {
            String n = it[0].toString();
            if (n.length() > 20) n = n.substring(0, 20);
            BigDecimal price = (BigDecimal) it[1];
            int qty = (Integer) it[2];
            sb.append(String.format("%-20s %7s %3d %9s\n", n, price.toPlainString(), qty,
                    price.multiply(BigDecimal.valueOf(qty)).toPlainString()));
        }
        sb.append("------------------------------------------\n");
        sb.append(String.format("%-31s %10s\n", "GRAND TOTAL (Rs.)", cell(row, 5)));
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
        txtDate = new javax.swing.JTextField();
        lblChangeOrder = new javax.swing.JLabel();
        cmbOrderId = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblOrders = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/View Bills & Order Placed Details.png"))); // NOI18N
        jLabel1.setText("View Bills and Order Placed Details");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 21, -1, -1));

        btnClose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/close.png"))); // NOI18N
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });
        getContentPane().add(btnClose, new org.netbeans.lib.awtextra.AbsoluteConstraints(1322, 13, 32, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Filter by Date");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 140, -1, -1));

        txtDate.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDateActionPerformed(evt);
            }
        });
        txtDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDateKeyReleased(evt);
            }
        });
        getContentPane().add(txtDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 140, 270, -1));

        lblChangeOrder.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblChangeOrder.setText("Change Order by ID");
        getContentPane().add(lblChangeOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 140, -1, -1));

        cmbOrderId.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cmbOrderId.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select...", "INC", "DESC" }));
        cmbOrderId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbOrderIdActionPerformed(evt);
            }
        });
        getContentPane().add(cmbOrderId, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 140, 270, -1));

        tblOrders.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Mobile no.", "Email", "Date ", "Total amount", "Created by"
            }
        ));
        tblOrders.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblOrdersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblOrders);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 200, 950, 430));

        jLabel4.setFont(new java.awt.Font("Algerian", 1, 36)); // NOI18N
        jLabel4.setText("*Click on row to open bill");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(412, 685, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/GlowArena_Place_Order_Background_1366x768.jpg"))); // NOI18N
        jLabel5.setText("jLabel5");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1370, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbOrderIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbOrderIdActionPerformed
        // TODO add your handling code here:
        if (loading || !admin || cmbOrderId.getSelectedIndex() <= 0) return;
        int id = Integer.parseInt(cmbOrderId.getSelectedItem().toString());

        String[] options = {"Placed", "Shipped", "Delivered", "Cancelled"};
        String choice = (String) JOptionPane.showInputDialog(this,
                "Change status of order " + id + " to:", "Change Order Status",
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice != null) {
            if (choice.equals("Cancelled")) {
                int a = JOptionPane.showConfirmDialog(this,
                        "Cancelling returns the items to stock and cannot be undone. Continue?",
                        "Cancel order", JOptionPane.YES_NO_OPTION);
                if (a != JOptionPane.YES_OPTION) {
                    loadTable();
                    return;
                }
            }
            if (OrderDao.updateStatus(id, choice)) {
                JOptionPane.showMessageDialog(this, "Order status updated");
            }
        }
        loadTable();
    }//GEN-LAST:event_cmbOrderIdActionPerformed

    private void txtDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDateActionPerformed

    private void txtDateKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDateKeyReleased
        // TODO add your handling code here:
        loadTable();
    }//GEN-LAST:event_txtDateKeyReleased

    private void tblOrdersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblOrdersMouseClicked
        // TODO add your handling code here:
        int row = tblOrders.getSelectedRow();
        if (row >= 0) showBill(row);
    }//GEN-LAST:event_tblOrdersMouseClicked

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
            java.util.logging.Logger.getLogger(ViewOrders_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewOrders_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewOrders_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewOrders_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ViewOrders_Page().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JComboBox<String> cmbOrderId;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblChangeOrder;
    private javax.swing.JTable tblOrders;
    private javax.swing.JTextField txtDate;
    // End of variables declaration//GEN-END:variables
}
