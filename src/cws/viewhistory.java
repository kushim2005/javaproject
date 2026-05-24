/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package cws;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author kushi
 */
public class viewhistory extends javax.swing.JFrame {
    private String cardId;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(viewhistory.class.getName());

    /**
     * Creates new form viewhistory
     */
    public viewhistory() {
        initComponents();
        
        loadHistoryIntoTable();
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int row = jTable1.getSelectedRow();
            if (row != -1) {
                // Get the prescription text from the selected row (last column)
                String prescription = jTable1.getValueAt(row, 5).toString(); // column index 5 (0-based)
                
                // Show it in a dialog box
                javax.swing.JTextArea textArea = new javax.swing.JTextArea(prescription);
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
                textArea.setEditable(false);

                javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(textArea);
                scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));

                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        scrollPane,
                        "Prescription Details",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    });
        // --- METHOD TO LOAD DATA INTO THE TABLE ---
    }
    public viewhistory(String cardId) {
    initComponents();
    loadHistoryForPatient(cardId);
     initComponents();
    this.cardId = cardId;              // <- store the incoming card id
    loadHistoryForPatient(cardId);

    jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            int row = jTable1.getSelectedRow();
            if (row != -1) {
                String prescription = jTable1.getValueAt(row, 5).toString();
                javax.swing.JTextArea textArea = new javax.swing.JTextArea(prescription);
                textArea.setLineWrap(true);
                textArea.setWrapStyleWord(true);
                textArea.setEditable(false);
                javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(textArea);
                scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));
                javax.swing.JOptionPane.showMessageDialog(null, scrollPane, "Prescription Details", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            }
        }
    });
}
public void loadHistoryIntoTable() {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID");
    model.addColumn("Card ID");
    model.addColumn("Doctor Name");
    model.addColumn("Patient Name");
    model.addColumn("Date");
    model.addColumn("Prescription");

    String sql = "SELECT id, card_id, doctor_name, patient_name, presc_date, prescription FROM prescriptions ORDER BY id DESC";

    try {
        // Connect to your MySQL database
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", // change this
                "root", // change this
                "Kushi@2013"  // change this
        );

        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        // Add rows to the table model
        while (rs.next()) {
            Object[] row = {
                rs.getInt("id"),
                rs.getString("card_id"),
                rs.getString("doctor_name"),
                rs.getString("patient_name"),
                rs.getDate("presc_date"),
                rs.getString("prescription")
            };
            model.addRow(row);
            System.out.println("Loaded: " + rs.getString("patient_name"));

        }

        // Apply model to jTable1
        jTable1.setModel(model);

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public void loadHistoryForPatient(String cardId) {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID");
    model.addColumn("Card ID");
    model.addColumn("Doctor Name");
    model.addColumn("Patient Name");
    model.addColumn("Date");
    model.addColumn("Prescription");

    String sql = "SELECT id, card_id, doctor_name, patient_name, presc_date, prescription "
               + "FROM prescriptions WHERE card_id = ? ORDER BY id DESC";

    try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital",  // change this if needed
                "root",
                "Kushi@2013")) {

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, cardId);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("id"),
                rs.getString("card_id"),
                rs.getString("doctor_name"),
                rs.getString("patient_name"),
                rs.getDate("presc_date"),
                rs.getString("prescription")
            };
            model.addRow(row);
            System.out.println("Loaded for card ID: " + cardId + " → " + rs.getString("patient_name"));
        }

        jTable1.setModel(model);
        rs.close();
        pst.close();
    } catch (Exception e) {
        e.printStackTrace();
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

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 153, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("VIEW HISTORY");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "CARDID", "DOCTOR NAME", "PATIENT NAME", "DATE", "PRESCRIPTION"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(211, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(176, 176, 176))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 509, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jButton1.setText("BACK");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(42, 42, 42))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        if (cardId != null) {
        // If a patient opened the history view (has a card ID)
        new Patient(cardId).setVisible(true);
    } else {
        // If a doctor opened it (no card ID passed)
        new Doctor().setVisible(true);
    }
      this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new viewhistory().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

}
