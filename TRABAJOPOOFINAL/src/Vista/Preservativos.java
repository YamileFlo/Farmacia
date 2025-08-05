package Vista;

public class Preservativos extends javax.swing.JFrame {

    public Preservativos() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jbtnAñadirTest = new javax.swing.JButton();
        jlblTest = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jspnTest = new javax.swing.JSpinner();
        jPanel1 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jlblPreser = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jbtnAñadirPers = new javax.swing.JButton();
        jspnPreser = new javax.swing.JSpinner();
        jPanel2 = new javax.swing.JPanel();
        jlblPildora = new javax.swing.JLabel();
        jbtnAñadirPil = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jspnPil = new javax.swing.JSpinner();
        jPanel5 = new javax.swing.JPanel();
        jlblInyecc = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jbtnAñadirInyec = new javax.swing.JButton();
        jspnInyec = new javax.swing.JSpinner();
        jbttnVerCarrito = new javax.swing.JButton();
        jbttnSeguirComprando = new javax.swing.JButton();
        jbttnSeguirComprando1 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/InicioFondoLogo.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 990, 130));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondMet.png"))); // NOI18N
        jLabel3.setToolTipText("");
        jLabel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 0));
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 990, 110));

        jPanel4.setBackground(new java.awt.Color(225, 204, 204));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("S/. 5.80");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, -1, -1));

        jbtnAñadirTest.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirTest.setText("Añadir al carrito");
        jPanel3.add(jbtnAñadirTest, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        jlblTest.setBackground(new java.awt.Color(255, 255, 255));
        jlblTest.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblTest.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblTest.setText("Preservativo Prudence Clásico");
        jPanel3.add(jlblTest, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Preser5.png"))); // NOI18N
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 110, 130));

        jspnTest.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnTest.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel3.add(jspnTest, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jPanel4.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 20, 200, 260));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("S/. 4.40");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, 50, -1));

        jlblPreser.setBackground(new java.awt.Color(255, 255, 255));
        jlblPreser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblPreser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblPreser.setText("Preservativo Gents");
        jPanel1.add(jlblPreser, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Preser2.png"))); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 100, 120));

        jbtnAñadirPers.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirPers.setText("Añadir al carrito");
        jbtnAñadirPers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirPersActionPerformed(evt);
            }
        });
        jPanel1.add(jbtnAñadirPers, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        jspnPreser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnPreser.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel1.add(jspnPreser, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jPanel4.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, 200, 260));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jlblPildora.setBackground(new java.awt.Color(255, 255, 255));
        jlblPildora.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblPildora.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblPildora.setText("Preservativo durex Clásico");
        jPanel2.add(jlblPildora, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jbtnAñadirPil.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirPil.setText("Añadir al carrito");
        jbtnAñadirPil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirPilActionPerformed(evt);
            }
        });
        jPanel2.add(jbtnAñadirPil, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("S/. 7.80");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 60, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Preser3.png"))); // NOI18N
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 120, 120));

        jspnPil.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnPil.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel2.add(jspnPil, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jPanel4.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 200, 260));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jlblInyecc.setBackground(new java.awt.Color(255, 255, 255));
        jlblInyecc.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblInyecc.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblInyecc.setText("Preservativo Piel Clásico");
        jPanel5.add(jlblInyecc, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 140, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("S/. 4.50");
        jPanel5.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Preser4.png"))); // NOI18N
        jPanel5.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 130, 120));

        jbtnAñadirInyec.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirInyec.setText("Añadir al carrito");
        jPanel5.add(jbtnAñadirInyec, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        jspnInyec.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnInyec.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel5.add(jspnInyec, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jPanel4.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 20, 200, 260));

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
        jPanel4.add(jbttnVerCarrito, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 310, 220, 70));

        jbttnSeguirComprando.setBackground(new java.awt.Color(204, 204, 204));
        jbttnSeguirComprando.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbttnSeguirComprando.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/regresar.png"))); // NOI18N
        jbttnSeguirComprando.setText("REGRESAR");
        jbttnSeguirComprando.setBorder(null);
        jbttnSeguirComprando.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbttnSeguirComprandoActionPerformed(evt);
            }
        });
        jPanel4.add(jbttnSeguirComprando, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 310, 190, 70));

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
        jPanel4.add(jbttnSeguirComprando1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 310, 230, 70));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondPreser.png"))); // NOI18N
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 990, 420));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 990, 420));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnAñadirPersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirPersActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirPersActionPerformed

    private void jbtnAñadirPilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirPilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirPilActionPerformed

    private void jbttnVerCarritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnVerCarritoActionPerformed
        Carrito crr= new Carrito();
        crr.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnVerCarritoActionPerformed

    private void jbttnSeguirComprandoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnSeguirComprandoActionPerformed
        MetodosAnti metant= new MetodosAnti();
        metant.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnSeguirComprandoActionPerformed

    private void jbttnSeguirComprando1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnSeguirComprando1ActionPerformed
        Principal pr= new Principal();
        pr.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbttnSeguirComprando1ActionPerformed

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
            java.util.logging.Logger.getLogger(Preservativos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Preservativos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Preservativos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Preservativos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Preservativos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    public javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    public javax.swing.JButton jbtnAñadirInyec;
    public javax.swing.JButton jbtnAñadirPers;
    public javax.swing.JButton jbtnAñadirPil;
    public javax.swing.JButton jbtnAñadirTest;
    private javax.swing.JButton jbttnSeguirComprando;
    private javax.swing.JButton jbttnSeguirComprando1;
    public javax.swing.JButton jbttnVerCarrito;
    public javax.swing.JLabel jlblInyecc;
    public javax.swing.JLabel jlblPildora;
    public javax.swing.JLabel jlblPreser;
    public javax.swing.JLabel jlblTest;
    public javax.swing.JSpinner jspnInyec;
    public javax.swing.JSpinner jspnPil;
    public javax.swing.JSpinner jspnPreser;
    public javax.swing.JSpinner jspnTest;
    // End of variables declaration//GEN-END:variables
}
