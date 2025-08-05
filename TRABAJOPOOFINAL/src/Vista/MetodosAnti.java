package Vista;

import java.awt.Color;

public class MetodosAnti extends javax.swing.JFrame {

    public MetodosAnti() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        FONDO = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jbtnPRESERVATIVOS = new javax.swing.JButton();
        jlblPRESERVATIVOS = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jbtnPILDORAS = new javax.swing.JButton();
        jlblPILDORAS = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jlblINYECTABLES = new javax.swing.JLabel();
        jbtnINYECTABLES = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jbtnTEST = new javax.swing.JButton();
        jlblTEST = new javax.swing.JLabel();
        jbttnSeguirComprando1 = new javax.swing.JButton();
        jbttnVerCarrito = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondMet.png"))); // NOI18N
        jLabel3.setToolTipText("");
        jLabel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 0));
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 990, 110));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/InicioFondoLogo.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 990, 130));

        FONDO.setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().add(FONDO, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 990, 680));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnPRESERVATIVOS.setBackground(new java.awt.Color(153, 153, 153));
        jbtnPRESERVATIVOS.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnPRESERVATIVOS.setText("PRESERVATIVOS");
        jbtnPRESERVATIVOS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnPRESERVATIVOSActionPerformed(evt);
            }
        });
        jPanel6.add(jbtnPRESERVATIVOS, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 160, -1));

        jlblPRESERVATIVOS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/PRESERVATIVOS.png"))); // NOI18N
        jPanel6.add(jlblPRESERVATIVOS, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 180, 140));

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 290, 200, 200));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnPILDORAS.setBackground(new java.awt.Color(153, 153, 153));
        jbtnPILDORAS.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnPILDORAS.setText("PILDORAS");
        jbtnPILDORAS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnPILDORASActionPerformed(evt);
            }
        });
        jPanel7.add(jbtnPILDORAS, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 160, -1));

        jlblPILDORAS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/PILDORAS.png"))); // NOI18N
        jPanel7.add(jlblPILDORAS, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 180, 140));

        getContentPane().add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 290, 200, 200));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jlblINYECTABLES.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/INYECTABLES.png"))); // NOI18N
        jPanel8.add(jlblINYECTABLES, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 180, 140));

        jbtnINYECTABLES.setBackground(new java.awt.Color(153, 153, 153));
        jbtnINYECTABLES.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnINYECTABLES.setText("INYECTABLES");
        jbtnINYECTABLES.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnINYECTABLESActionPerformed(evt);
            }
        });
        jPanel8.add(jbtnINYECTABLES, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 160, -1));

        getContentPane().add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 290, 200, 200));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnTEST.setBackground(new java.awt.Color(153, 153, 153));
        jbtnTEST.setFont(new java.awt.Font("Rockwell", 1, 14)); // NOI18N
        jbtnTEST.setText("TEST DE EMBARAZO");
        jbtnTEST.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnTESTActionPerformed(evt);
            }
        });
        jPanel1.add(jbtnTEST, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, -1, -1));

        jlblTEST.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/TESTEMB.png"))); // NOI18N
        jPanel1.add(jlblTEST, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 180, 140));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 290, 200, 200));

        jbttnSeguirComprando1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbttnSeguirComprando1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/home (1).png"))); // NOI18N
        jbttnSeguirComprando1.setText("VOLVER A INICIO");
        jbttnSeguirComprando1.setBorder(null);
        jbttnSeguirComprando1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbttnSeguirComprando1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbttnSeguirComprando1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 540, 230, 70));

        jbttnVerCarrito.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jbttnVerCarrito.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Past (1) (2).png"))); // NOI18N
        jbttnVerCarrito.setText("VER CARRITO");
        jbttnVerCarrito.setBorder(null);
        jbttnVerCarrito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbttnVerCarritoActionPerformed(evt);
            }
        });
        getContentPane().add(jbttnVerCarrito, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 540, 260, 80));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondoMet.png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 990, 420));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnPRESERVATIVOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnPRESERVATIVOSActionPerformed
        Preservativos pres= new Preservativos();
        pres.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbtnPRESERVATIVOSActionPerformed

    private void jbtnPILDORASActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnPILDORASActionPerformed
        PildoraDiaSig pild= new PildoraDiaSig();
        pild.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbtnPILDORASActionPerformed

    private void jbtnINYECTABLESActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnINYECTABLESActionPerformed
        InyecAnti iny= new InyecAnti();
        iny.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbtnINYECTABLESActionPerformed

    private void jbtnTESTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnTESTActionPerformed
        TestEmba test= new TestEmba();
        test.setVisible(true);
        dispose();
    }//GEN-LAST:event_jbtnTESTActionPerformed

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
            java.util.logging.Logger.getLogger(MetodosAnti.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MetodosAnti.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MetodosAnti.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MetodosAnti.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MetodosAnti().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel FONDO;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel6;
    public javax.swing.JPanel jPanel7;
    public javax.swing.JPanel jPanel8;
    public javax.swing.JButton jbtnINYECTABLES;
    public javax.swing.JButton jbtnPILDORAS;
    public javax.swing.JButton jbtnPRESERVATIVOS;
    public javax.swing.JButton jbtnTEST;
    private javax.swing.JButton jbttnSeguirComprando1;
    public javax.swing.JButton jbttnVerCarrito;
    private javax.swing.JLabel jlblINYECTABLES;
    private javax.swing.JLabel jlblPILDORAS;
    private javax.swing.JLabel jlblPRESERVATIVOS;
    private javax.swing.JLabel jlblTEST;
    // End of variables declaration//GEN-END:variables
}
