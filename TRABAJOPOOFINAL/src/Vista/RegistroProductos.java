package Vista;

public class RegistroProductos extends javax.swing.JFrame {
   
    public RegistroProductos() {
        initComponents();

    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jbtnSalir4 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jlblREGISTOPRODUCTOS = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jtxtCodigo = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jtxtNombre = new javax.swing.JTextField();
        jtxtPresent = new javax.swing.JTextField();
        jtxtPrecio = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jtxtFechaVenc = new javax.swing.JTextField();
        jcbxCategoria = new javax.swing.JComboBox<>();
        jtxtstock = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jbtnGUARDAR = new javax.swing.JButton();
        jbtnMODIFICAR = new javax.swing.JButton();
        jbtnELIMINAR = new javax.swing.JButton();
        jbtnConsultar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtblListaProductos = new javax.swing.JTable();
        jlblcantidadproducts = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnSalir4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnSalir4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/exit.png"))); // NOI18N
        jbtnSalir4.setText("SALIR");
        jbtnSalir4.setContentAreaFilled(false);
        jbtnSalir4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnSalir4.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnSalir4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnSalir4ActionPerformed(evt);
            }
        });
        getContentPane().add(jbtnSalir4, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(97, 183, 183));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jlblREGISTOPRODUCTOS.setBackground(new java.awt.Color(255, 255, 255));
        jlblREGISTOPRODUCTOS.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jlblREGISTOPRODUCTOS.setForeground(new java.awt.Color(255, 255, 255));
        jlblREGISTOPRODUCTOS.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jlblREGISTOPRODUCTOS.setText("REGISTRO DE PRODUCTOS");
        jPanel3.add(jlblREGISTOPRODUCTOS, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 60));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 60));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jtxtCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 30, 100, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("ID:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Nombre:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 50, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Categoria:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, -1, -1));
        jPanel2.add(jtxtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 70, 220, -1));
        jPanel2.add(jtxtPresent, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 160, 160, -1));
        jPanel2.add(jtxtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 110, 100, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Stock:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 70, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Presentación:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Precio:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 110, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Fecha Vencimiento:");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 150, -1, -1));
        jPanel2.add(jtxtFechaVenc, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 150, 150, -1));

        jcbxCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECCIONE", "PASTILLAS", "JARABES", "INYECTABLES", "GOTAS", "CREMAS", "METODOS", "ASEO", " ", " " }));
        jPanel2.add(jcbxCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 120, 200, -1));
        jPanel2.add(jtxtstock, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 62, 100, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 740, 190));

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CONTROLES", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnGUARDAR.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnGUARDAR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/guardar.png"))); // NOI18N
        jbtnGUARDAR.setText("GUARDAR");
        jbtnGUARDAR.setContentAreaFilled(false);
        jbtnGUARDAR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnGUARDAR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnGUARDAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnGUARDARActionPerformed(evt);
            }
        });
        jPanel1.add(jbtnGUARDAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 110, 80));

        jbtnMODIFICAR.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnMODIFICAR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/modificar.png"))); // NOI18N
        jbtnMODIFICAR.setText("MODIFICAR");
        jbtnMODIFICAR.setContentAreaFilled(false);
        jbtnMODIFICAR.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jbtnMODIFICAR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnMODIFICAR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnMODIFICAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnMODIFICARActionPerformed(evt);
            }
        });
        jPanel1.add(jbtnMODIFICAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 0, -1, 80));

        jbtnELIMINAR.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnELIMINAR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/Eliminar.png"))); // NOI18N
        jbtnELIMINAR.setText("ELIMINAR");
        jbtnELIMINAR.setContentAreaFilled(false);
        jbtnELIMINAR.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnELIMINAR.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnELIMINAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnELIMINARActionPerformed(evt);
            }
        });
        jPanel1.add(jbtnELIMINAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 0, -1, 80));

        jbtnConsultar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jbtnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/buscar.png"))); // NOI18N
        jbtnConsultar.setText("CONSULTAR");
        jbtnConsultar.setContentAreaFilled(false);
        jbtnConsultar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jbtnConsultar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jbtnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnConsultarActionPerformed(evt);
            }
        });
        jPanel1.add(jbtnConsultar, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 0, 120, 80));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 820, 80));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Lista de Productos:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 380, 160, -1));

        jtblListaProductos.setModel(new javax.swing.table.DefaultTableModel(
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
        jtblListaProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jtblListaProductosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jtblListaProductos);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, 820, 180));

        jlblcantidadproducts.setBackground(new java.awt.Color(0, 102, 0));
        jlblcantidadproducts.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jlblcantidadproducts.setForeground(new java.awt.Color(0, 153, 102));
        jlblcantidadproducts.setText("Cantidad de Registros: ");
        getContentPane().add(jlblcantidadproducts, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 610, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnGUARDARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnGUARDARActionPerformed

    }//GEN-LAST:event_jbtnGUARDARActionPerformed

    private void jbtnMODIFICARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnMODIFICARActionPerformed

    }//GEN-LAST:event_jbtnMODIFICARActionPerformed

    private void jbtnELIMINARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnELIMINARActionPerformed
        
    }//GEN-LAST:event_jbtnELIMINARActionPerformed

    private void jbtnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnConsultarActionPerformed
       
    }//GEN-LAST:event_jbtnConsultarActionPerformed

    private void jtblListaProductosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtblListaProductosMouseClicked

    }//GEN-LAST:event_jtblListaProductosMouseClicked

    private void jbtnSalir4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnSalir4ActionPerformed

    }//GEN-LAST:event_jbtnSalir4ActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    public javax.swing.JScrollPane jScrollPane2;
    public javax.swing.JButton jbtnConsultar;
    public javax.swing.JButton jbtnELIMINAR;
    public javax.swing.JButton jbtnGUARDAR;
    public javax.swing.JButton jbtnMODIFICAR;
    public javax.swing.JButton jbtnSalir4;
    public javax.swing.JComboBox<String> jcbxCategoria;
    private javax.swing.JLabel jlblREGISTOPRODUCTOS;
    public javax.swing.JLabel jlblcantidadproducts;
    public javax.swing.JTable jtblListaProductos;
    public javax.swing.JTextField jtxtCodigo;
    public javax.swing.JTextField jtxtFechaVenc;
    public javax.swing.JTextField jtxtNombre;
    public javax.swing.JTextField jtxtPrecio;
    public javax.swing.JTextField jtxtPresent;
    public javax.swing.JTextField jtxtstock;
    // End of variables declaration//GEN-END:variables
}
