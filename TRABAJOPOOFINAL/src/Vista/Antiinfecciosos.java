package Vista;

public class Antiinfecciosos extends javax.swing.JFrame {

    public Antiinfecciosos() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jspnAmoxic = new javax.swing.JSpinner();
        jLabel15 = new javax.swing.JLabel();
        jlblAmoxicilina = new javax.swing.JLabel();
        jbtnAñadirAmoxicilina = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jspnCefalex = new javax.swing.JSpinner();
        jLabel17 = new javax.swing.JLabel();
        jlblCefalex = new javax.swing.JLabel();
        jbtnAñadirCefalex = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jspnAzitro = new javax.swing.JSpinner();
        jLabel14 = new javax.swing.JLabel();
        jlblAzitro = new javax.swing.JLabel();
        jbtnAñadirAzitro = new javax.swing.JButton();
        jbttnRegresar = new javax.swing.JButton();
        jbttnSeguirComprando1 = new javax.swing.JButton();
        jbttnVerCarrito = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/InicioFondoLogo.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 990, 130));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondPast.png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 990, 110));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/amoxicilinapast.png"))); // NOI18N
        jPanel5.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 120, 130));

        jspnAmoxic.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnAmoxic.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel5.add(jspnAmoxic, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setText("S/. 3.60");
        jPanel5.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblAmoxicilina.setBackground(new java.awt.Color(255, 255, 255));
        jlblAmoxicilina.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblAmoxicilina.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblAmoxicilina.setText("Amoxicilina 500 mg x 10 Caps");
        jPanel5.add(jlblAmoxicilina, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirAmoxicilina.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirAmoxicilina.setText("Añadir al carrito");
        jbtnAñadirAmoxicilina.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirAmoxicilinaActionPerformed(evt);
            }
        });
        jPanel5.add(jbtnAñadirAmoxicilina, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 260, 200, 260));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cefalexina.png"))); // NOI18N
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 150, 130));

        jspnCefalex.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnCefalex.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel6.add(jspnCefalex, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17.setText("S/. 8.10");
        jPanel6.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblCefalex.setBackground(new java.awt.Color(255, 255, 255));
        jlblCefalex.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblCefalex.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblCefalex.setText("Cefalexina 500 mg x 10 Tabs");
        jPanel6.add(jlblCefalex, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirCefalex.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirCefalex.setText("Añadir al carrito");
        jbtnAñadirCefalex.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirCefalexActionPerformed(evt);
            }
        });
        jPanel6.add(jbtnAñadirCefalex, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 260, 200, 260));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/azitromicina.png"))); // NOI18N
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 180, 130));

        jspnAzitro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnAzitro.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel4.add(jspnAzitro, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("S/. 13.00");
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblAzitro.setBackground(new java.awt.Color(255, 255, 255));
        jlblAzitro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblAzitro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblAzitro.setText("Azitromicina 500 mg x 10 Un");
        jPanel4.add(jlblAzitro, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirAzitro.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirAzitro.setText("Añadir al carrito");
        jbtnAñadirAzitro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirAzitroActionPerformed(evt);
            }
        });
        jPanel4.add(jbtnAñadirAzitro, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 260, 200, 260));

        jbttnRegresar.setBackground(new java.awt.Color(204, 204, 204));
        jbttnRegresar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbttnRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/regresar.png"))); // NOI18N
        jbttnRegresar.setText("REGRESAR");
        jbttnRegresar.setBorder(null);
        jbttnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbttnRegresarActionPerformed(evt);
            }
        });
        getContentPane().add(jbttnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 550, 190, 70));

        jbttnSeguirComprando1.setBackground(new java.awt.Color(204, 204, 204));
        jbttnSeguirComprando1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbttnSeguirComprando1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/home (1).png"))); // NOI18N
        jbttnSeguirComprando1.setText("VOLVER A INICIO");
        jbttnSeguirComprando1.setBorder(null);
        jbttnSeguirComprando1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbttnSeguirComprando1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbttnSeguirComprando1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 550, 230, 70));

        jbttnVerCarrito.setBackground(new java.awt.Color(204, 204, 204));
        jbttnVerCarrito.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbttnVerCarrito.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Past (1) (2).png"))); // NOI18N
        jbttnVerCarrito.setText("VER CARRITO");
        jbttnVerCarrito.setBorder(null);
        jbttnVerCarrito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbttnVerCarritoActionPerformed(evt);
            }
        });
        getContentPane().add(jbttnVerCarrito, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 550, 220, 70));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondopastillas.png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 990, 420));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnAñadirAmoxicilinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirAmoxicilinaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirAmoxicilinaActionPerformed

    private void jbtnAñadirCefalexActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirCefalexActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirCefalexActionPerformed

    private void jbtnAñadirAzitroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirAzitroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirAzitroActionPerformed

    private void jbttnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnRegresarActionPerformed
        Pastillas past= new Pastillas();
        past.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnRegresarActionPerformed

    private void jbttnSeguirComprando1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnSeguirComprando1ActionPerformed
        Principal pr= new Principal();
        pr.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnSeguirComprando1ActionPerformed

    private void jbttnVerCarritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnVerCarritoActionPerformed
        Carrito crr= new Carrito();
        crr.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnVerCarritoActionPerformed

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
            java.util.logging.Logger.getLogger(Antiinfecciosos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Antiinfecciosos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Antiinfecciosos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Antiinfecciosos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Antiinfecciosos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    public javax.swing.JButton jbtnAñadirAmoxicilina;
    public javax.swing.JButton jbtnAñadirAzitro;
    public javax.swing.JButton jbtnAñadirCefalex;
    private javax.swing.JButton jbttnRegresar;
    private javax.swing.JButton jbttnSeguirComprando1;
    public javax.swing.JButton jbttnVerCarrito;
    public javax.swing.JLabel jlblAmoxicilina;
    public javax.swing.JLabel jlblAzitro;
    public javax.swing.JLabel jlblCefalex;
    public javax.swing.JSpinner jspnAmoxic;
    public javax.swing.JSpinner jspnAzitro;
    public javax.swing.JSpinner jspnCefalex;
    // End of variables declaration//GEN-END:variables
}
