
package Vista;

public class toallas extends javax.swing.JFrame {

   
    public toallas() {
        initComponents();
         this.setLocationRelativeTo(null);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jbttnRegresar = new javax.swing.JButton();
        jbttnSeguirComprando1 = new javax.swing.JButton();
        jbttnVerCarrito = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        PanelProductos = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/InicioFondoLogo.png"))); // NOI18N

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/BarnerToallas.png"))); // NOI18N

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

        PanelProductos.setBackground(new java.awt.Color(255, 231, 177));
        jScrollPane1.setViewportView(PanelProductos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 967, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(243, 243, 243))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 940, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jbttnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(139, 139, 139)
                        .addComponent(jbttnSeguirComprando1)
                        .addGap(130, 130, 130)
                        .addComponent(jbttnVerCarrito)))
                .addGap(252, 252, 252))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jbttnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jbttnSeguirComprando1, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jbttnVerCarrito, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbttnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnRegresarActionPerformed

    }//GEN-LAST:event_jbttnRegresarActionPerformed

    private void jbttnSeguirComprando1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnSeguirComprando1ActionPerformed

    }//GEN-LAST:event_jbttnSeguirComprando1ActionPerformed

    private void jbttnVerCarritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbttnVerCarritoActionPerformed

    }//GEN-LAST:event_jbttnVerCarritoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JPanel PanelProductos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JButton jbttnRegresar;
    public javax.swing.JButton jbttnSeguirComprando1;
    public javax.swing.JButton jbttnVerCarrito;
    // End of variables declaration//GEN-END:variables
}
