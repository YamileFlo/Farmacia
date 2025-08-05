package Vista;

public class Antiinflamatorios extends javax.swing.JFrame {

    public Antiinflamatorios() {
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
        jspnIbuprofeno = new javax.swing.JSpinner();
        jLabel15 = new javax.swing.JLabel();
        jlblIbuprofeno = new javax.swing.JLabel();
        jbtnAñadirIbuprofeno = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jspnNovalg = new javax.swing.JSpinner();
        jLabel17 = new javax.swing.JLabel();
        jlblNovalg = new javax.swing.JLabel();
        jbtnAñadirNovalg = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jspnDiclofe = new javax.swing.JSpinner();
        jLabel14 = new javax.swing.JLabel();
        jlblDiclofe = new javax.swing.JLabel();
        jbtnAñadirDiclofe = new javax.swing.JButton();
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

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ibuprofeno.png"))); // NOI18N
        jPanel5.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 180, 130));

        jspnIbuprofeno.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnIbuprofeno.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel5.add(jspnIbuprofeno, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setText("S/. 1.40");
        jPanel5.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblIbuprofeno.setBackground(new java.awt.Color(255, 255, 255));
        jlblIbuprofeno.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblIbuprofeno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblIbuprofeno.setText("Ibuprofeno 400 mg x 10 Tabs");
        jPanel5.add(jlblIbuprofeno, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirIbuprofeno.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirIbuprofeno.setText("Añadir al carrito");
        jbtnAñadirIbuprofeno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirIbuprofenoActionPerformed(evt);
            }
        });
        jPanel5.add(jbtnAñadirIbuprofeno, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 260, 200, 260));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/antiinflaNoval.png"))); // NOI18N
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 180, 130));

        jspnNovalg.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnNovalg.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel6.add(jspnNovalg, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17.setText("S/. 5.50");
        jPanel6.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblNovalg.setBackground(new java.awt.Color(255, 255, 255));
        jlblNovalg.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblNovalg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblNovalg.setText("NOVALGINA 500 mg x 10 Tabs");
        jPanel6.add(jlblNovalg, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirNovalg.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirNovalg.setText("Añadir al carrito");
        jbtnAñadirNovalg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirNovalgActionPerformed(evt);
            }
        });
        jPanel6.add(jbtnAñadirNovalg, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 260, 200, 260));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/diclofenaco.png"))); // NOI18N
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 180, 130));

        jspnDiclofe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jspnDiclofe.setModel(new javax.swing.SpinnerNumberModel(1, 1, 10, 1));
        jPanel4.add(jspnDiclofe, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, -1, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("S/. 6.30");
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 50, -1));

        jlblDiclofe.setBackground(new java.awt.Color(255, 255, 255));
        jlblDiclofe.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblDiclofe.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblDiclofe.setText("Diclofenaco 50 mg x 30 Tabs");
        jPanel4.add(jlblDiclofe, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 180, -1));

        jbtnAñadirDiclofe.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnAñadirDiclofe.setText("Añadir al carrito");
        jbtnAñadirDiclofe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnAñadirDiclofeActionPerformed(evt);
            }
        });
        jPanel4.add(jbtnAñadirDiclofe, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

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

    private void jbtnAñadirIbuprofenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirIbuprofenoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirIbuprofenoActionPerformed

    private void jbtnAñadirNovalgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirNovalgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirNovalgActionPerformed

    private void jbtnAñadirDiclofeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnAñadirDiclofeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnAñadirDiclofeActionPerformed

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
            java.util.logging.Logger.getLogger(Antiinflamatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Antiinflamatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Antiinflamatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Antiinflamatorios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Antiinflamatorios().setVisible(true);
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
    public javax.swing.JButton jbtnAñadirDiclofe;
    public javax.swing.JButton jbtnAñadirIbuprofeno;
    public javax.swing.JButton jbtnAñadirNovalg;
    private javax.swing.JButton jbttnRegresar;
    private javax.swing.JButton jbttnSeguirComprando1;
    public javax.swing.JButton jbttnVerCarrito;
    public javax.swing.JLabel jlblDiclofe;
    public javax.swing.JLabel jlblIbuprofeno;
    public javax.swing.JLabel jlblNovalg;
    public javax.swing.JSpinner jspnDiclofe;
    public javax.swing.JSpinner jspnIbuprofeno;
    public javax.swing.JSpinner jspnNovalg;
    // End of variables declaration//GEN-END:variables
}
