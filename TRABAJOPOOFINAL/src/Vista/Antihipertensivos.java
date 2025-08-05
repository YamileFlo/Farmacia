package Vista;

public class Antihipertensivos extends javax.swing.JFrame {

    public Antihipertensivos() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jspnAmlodi = new javax.swing.JSpinner();
        jLabel16 = new javax.swing.JLabel();
        jlblAmlodi = new javax.swing.JLabel();
        jbtnAñadirAmlodi = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jspnCaptopril = new javax.swing.JSpinner();
        jLabel18 = new javax.swing.JLabel();
        jlblCaptopril = new javax.swing.JLabel();
        jbtnAñadirCaptopril = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jspnEnalapril = new javax.swing.JSpinner();
        jLabel15 = new javax.swing.JLabel();
        jlblEnalapril = new javax.swing.JLabel();
        jbtnAñadirEnalapril = new javax.swing.JButton();
        jbttnVerCarrito = new javax.swing.JButton();
        jbttnSeguirComprando1 = new javax.swing.JButton();
        jbttnRegresar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/InicioFondoLogo.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 990, 130));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondPast.png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 990, 110));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/amlodantihiper.png"))); // NOI18N
        jPanel6.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 180, 130));

        jspnAmlodi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnAmlodi.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel6.add(jspnAmlodi, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel16.setText("S/. 3.50");
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblAmlodi.setBackground(new java.awt.Color(255, 255, 255));
        jlblAmlodi.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblAmlodi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblAmlodi.setText("Amlodipino 10 Mg x 10 Tabs");
        jPanel6.add(jlblAmlodi, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirAmlodi.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirAmlodi.setText("Añadir al carrito");
        jbtnAñadirAmlodi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirAmlodiActionPerformed(evt);
            }
        });
        jPanel6.add(jbtnAñadirAmlodi, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 260, 200, 260));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/captopril.png"))); // NOI18N
        jPanel7.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 180, 130));

        jspnCaptopril.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnCaptopril.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel7.add(jspnCaptopril, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel18.setText("S/. 0.80");
        jPanel7.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblCaptopril.setBackground(new java.awt.Color(255, 255, 255));
        jlblCaptopril.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblCaptopril.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblCaptopril.setText("Captopril 25 mg x 10 Tabs");
        jPanel7.add(jlblCaptopril, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirCaptopril.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirCaptopril.setText("Añadir al carrito");
        jbtnAñadirCaptopril.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirCaptoprilActionPerformed(evt);
            }
        });
        jPanel7.add(jbtnAñadirCaptopril, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 260, 200, 260));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/enalapril.png"))); // NOI18N
        jPanel5.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 180, 130));

        jspnEnalapril.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnEnalapril.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel5.add(jspnEnalapril, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setText("S/. 4.00");
        jPanel5.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblEnalapril.setBackground(new java.awt.Color(255, 255, 255));
        jlblEnalapril.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblEnalapril.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblEnalapril.setText("Enalapril 5 mg x 20 Tabs");
        jPanel5.add(jlblEnalapril, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirEnalapril.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirEnalapril.setText("Añadir al carrito");
        jbtnAñadirEnalapril.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirEnalaprilActionPerformed(evt);
            }
        });
        jPanel5.add(jbtnAñadirEnalapril, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 260, 200, 260));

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

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondopastillas.png"))); // NOI18N
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 990, 420));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnAñadirAmlodiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirAmlodiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirAmlodiActionPerformed

    private void jbtnAñadirCaptoprilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirCaptoprilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirCaptoprilActionPerformed

    private void jbtnAñadirEnalaprilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirEnalaprilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirEnalaprilActionPerformed

    private void jbttnVerCarritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnVerCarritoActionPerformed
        Carrito crr= new Carrito();
        crr.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnVerCarritoActionPerformed

    private void jbttnSeguirComprando1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnSeguirComprando1ActionPerformed
        Principal pr= new Principal();
        pr.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnSeguirComprando1ActionPerformed

    private void jbttnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnRegresarActionPerformed
        Pastillas past= new Pastillas();
        past.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnRegresarActionPerformed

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
            java.util.logging.Logger.getLogger(Antihipertensivos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Antihipertensivos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Antihipertensivos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Antihipertensivos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Antihipertensivos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    public javax.swing.JButton jbtnAñadirAmlodi;
    public javax.swing.JButton jbtnAñadirCaptopril;
    public javax.swing.JButton jbtnAñadirEnalapril;
    private javax.swing.JButton jbttnRegresar;
    private javax.swing.JButton jbttnSeguirComprando1;
    public javax.swing.JButton jbttnVerCarrito;
    public javax.swing.JLabel jlblAmlodi;
    public javax.swing.JLabel jlblCaptopril;
    public javax.swing.JLabel jlblEnalapril;
    public javax.swing.JSpinner jspnAmlodi;
    public javax.swing.JSpinner jspnCaptopril;
    public javax.swing.JSpinner jspnEnalapril;
    // End of variables declaration//GEN-END:variables
}
