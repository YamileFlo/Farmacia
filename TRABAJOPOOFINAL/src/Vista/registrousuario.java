package Vista;

public class registrousuario extends javax.swing.JFrame {


    public registrousuario() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jlblREGISTOPRODUCTOS = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jtxtIdUsuario = new javax.swing.JTextField();
        jtxtnombre = new javax.swing.JTextField();
        jtxtapellido = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jtxtcorreo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jpfContraseña = new javax.swing.JPasswordField();
        jPanel5 = new javax.swing.JPanel();
        jbtnRegistrar = new javax.swing.JButton();
        jbtnConsultar = new javax.swing.JButton();
        jbtnActualizar = new javax.swing.JButton();
        jbtnEliminar = new javax.swing.JButton();
        jbtnSALIR1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtblregisusuario = new javax.swing.JTable();
        jlblCantidad = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(97, 183, 183));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jlblREGISTOPRODUCTOS.setBackground(new java.awt.Color(255, 255, 255));
        jlblREGISTOPRODUCTOS.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jlblREGISTOPRODUCTOS.setForeground(new java.awt.Color(255, 255, 255));
        jlblREGISTOPRODUCTOS.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblREGISTOPRODUCTOS.setText("REGISTRO DE CLIENTES");
        jPanel3.add(jlblREGISTOPRODUCTOS, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 60));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 60));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setText("IdUsuario");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, -1, -1));

        jLabel4.setText("Nombre:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 60, -1));

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Apellido:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, -1, -1));
        jPanel2.add(jtxtIdUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, 110, -1));

        jtxtnombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtnombreActionPerformed(evt);
            }
        });
        jPanel2.add(jtxtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 160, -1));

        jtxtapellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtapellidoActionPerformed(evt);
            }
        });
        jPanel2.add(jtxtapellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 160, -1));

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Correo:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 30, -1, -1));

        jtxtcorreo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtcorreoActionPerformed(evt);
            }
        });
        jPanel2.add(jtxtcorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 30, 260, -1));

        jLabel1.setText("Contraseña:");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 80, 80, -1));
        jPanel2.add(jpfContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 80, 160, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 740, 150));

        jPanel5.setBackground(new java.awt.Color(204, 204, 204));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Controles", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel5.setToolTipText("");
        jPanel5.setName("Controles:"); // NOI18N
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnRegistrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/nuevo.png"))); // NOI18N
        jbtnRegistrar.setText("REGISTRAR");
        jbtnRegistrar.setBorder(null);
        jbtnRegistrar.setContentAreaFilled(false);
        jbtnRegistrar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jbtnRegistrar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnRegistrar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnRegistrarActionPerformed(evt);
            }
        });
        jPanel5.add(jbtnRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 0, 90, 80));

        jbtnConsultar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/modificar.png"))); // NOI18N
        jbtnConsultar.setText("CONSULTAR");
        jbtnConsultar.setBorder(null);
        jbtnConsultar.setContentAreaFilled(false);
        jbtnConsultar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnConsultar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnConsultarActionPerformed(evt);
            }
        });
        jPanel5.add(jbtnConsultar, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, -1, -1));

        jbtnActualizar.setBackground(new java.awt.Color(204, 204, 204));
        jbtnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/guardar.png"))); // NOI18N
        jbtnActualizar.setText("ACTUALIZAR");
        jbtnActualizar.setBorder(null);
        jbtnActualizar.setFocusable(false);
        jbtnActualizar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnActualizar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnActualizarActionPerformed(evt);
            }
        });
        jPanel5.add(jbtnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 0, 90, 70));

        jbtnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/Eliminar.png"))); // NOI18N
        jbtnEliminar.setText("ELIMINAR");
        jbtnEliminar.setBorderPainted(false);
        jbtnEliminar.setContentAreaFilled(false);
        jbtnEliminar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnEliminar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnEliminarActionPerformed(evt);
            }
        });
        jPanel5.add(jbtnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 0, 110, 70));

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 820, 90));

        jbtnSALIR1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnSALIR1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/exit.png"))); // NOI18N
        jbtnSALIR1.setText("SALIR");
        jbtnSALIR1.setContentAreaFilled(false);
        jbtnSALIR1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnSALIR1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnSALIR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnSALIR1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbtnSALIR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 70, -1, -1));

        jtblregisusuario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jtblregisusuario);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, 820, 230));

        jlblCantidad.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblCantidad.setForeground(new java.awt.Color(0, 102, 51));
        jlblCantidad.setText("CANTIDAD DE REGISTROS:");
        getContentPane().add(jlblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 590, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnSALIR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnSALIR1ActionPerformed
        
    }//GEN-LAST:event_jbtnSALIR1ActionPerformed

    private void jtxtnombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtnombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtnombreActionPerformed

    private void jtxtapellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtapellidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtapellidoActionPerformed

    private void jtxtcorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtcorreoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtcorreoActionPerformed

    private void jbtnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnRegistrarActionPerformed

    }//GEN-LAST:event_jbtnRegistrarActionPerformed

    private void jbtnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnConsultarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnConsultarActionPerformed

    private void jbtnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnActualizarActionPerformed

    private void jbtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnEliminarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbtnEliminarActionPerformed

//    /**
//     * @param args the command line arguments
//     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ClassNotFoundException ex) {
//            java.util.logging.Logger.getLogger(registrousuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(registrousuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(registrousuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(registrousuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new registrousuario().setVisible(true);
//            }
//        });
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JButton jbtnActualizar;
    public javax.swing.JButton jbtnConsultar;
    public javax.swing.JButton jbtnEliminar;
    public javax.swing.JButton jbtnRegistrar;
    public javax.swing.JButton jbtnSALIR1;
    public javax.swing.JLabel jlblCantidad;
    private javax.swing.JLabel jlblREGISTOPRODUCTOS;
    public javax.swing.JPasswordField jpfContraseña;
    public javax.swing.JTable jtblregisusuario;
    public javax.swing.JTextField jtxtIdUsuario;
    public javax.swing.JTextField jtxtapellido;
    public javax.swing.JTextField jtxtcorreo;
    public javax.swing.JTextField jtxtnombre;
    // End of variables declaration//GEN-END:variables
}
