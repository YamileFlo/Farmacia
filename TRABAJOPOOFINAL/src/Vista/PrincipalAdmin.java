package Vista;

public class PrincipalAdmin extends javax.swing.JFrame {


    public PrincipalAdmin() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jdstadmin = new javax.swing.JDesktopPane();
        jbaner = new javax.swing.JLabel();
        jlblfondo = new javax.swing.JLabel();
        jmenu = new javax.swing.JMenuBar();
        jMenu5 = new javax.swing.JMenu();
        jmitemCerrarSesion = new javax.swing.JMenuItem();
        jmitemSalir = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        jmitemClientes = new javax.swing.JMenuItem();
        jmitemProductos = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        jmitemReporteVentas = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jdstadmin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbaner.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/BRALEX.jpeg"))); // NOI18N
        jdstadmin.add(jbaner, new org.netbeans.lib.awtextra.AbsoluteConstraints(-90, 20, 910, 90));

        jlblfondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/PrincFondo.png"))); // NOI18N
        jdstadmin.add(jlblfondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, -1, -1));

        getContentPane().add(jdstadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 470));

        jMenu5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/user_icon.png"))); // NOI18N
        jMenu5.setText("Usuario");
        jMenu5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jmitemCerrarSesion.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jmitemCerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/cerrarsesión.png"))); // NOI18N
        jmitemCerrarSesion.setText("Cerrar Sesión");
        jmitemCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmitemCerrarSesionActionPerformed(evt);
            }
        });
        jMenu5.add(jmitemCerrarSesion);

        jmitemSalir.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jmitemSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/exituser.png"))); // NOI18N
        jmitemSalir.setText("Salir");
        jmitemSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmitemSalirActionPerformed(evt);
            }
        });
        jMenu5.add(jmitemSalir);

        jmenu.add(jMenu5);

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/registro2.png"))); // NOI18N
        jMenu1.setText("Registro");
        jMenu1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jmitemClientes.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jmitemClientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/clientes.png"))); // NOI18N
        jmitemClientes.setText("Clientes");
        jmitemClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmitemClientesActionPerformed(evt);
            }
        });
        jMenu1.add(jmitemClientes);

        jmitemProductos.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jmitemProductos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/productos.png"))); // NOI18N
        jmitemProductos.setText("Productos");
        jmitemProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmitemProductosActionPerformed(evt);
            }
        });
        jMenu1.add(jmitemProductos);

        jmenu.add(jMenu1);

        jMenu4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/ventas.png"))); // NOI18N
        jMenu4.setText("Ventas");
        jMenu4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jmitemReporteVentas.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jmitemReporteVentas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGENES/registroVentas.png"))); // NOI18N
        jmitemReporteVentas.setText("Reporte de Ventas");
        jmitemReporteVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmitemReporteVentasActionPerformed(evt);
            }
        });
        jMenu4.add(jmitemReporteVentas);

        jmenu.add(jMenu4);

        setJMenuBar(jmenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jmitemCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmitemCerrarSesionActionPerformed

    }//GEN-LAST:event_jmitemCerrarSesionActionPerformed

    private void jmitemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmitemSalirActionPerformed

    }//GEN-LAST:event_jmitemSalirActionPerformed

    private void jmitemClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmitemClientesActionPerformed

    }//GEN-LAST:event_jmitemClientesActionPerformed

    private void jmitemProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmitemProductosActionPerformed

    }//GEN-LAST:event_jmitemProductosActionPerformed

    private void jmitemReporteVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmitemReporteVentasActionPerformed

    }//GEN-LAST:event_jmitemReporteVentasActionPerformed

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    public javax.swing.JLabel jbaner;
    public javax.swing.JDesktopPane jdstadmin;
    public javax.swing.JLabel jlblfondo;
    public javax.swing.JMenuBar jmenu;
    public javax.swing.JMenuItem jmitemCerrarSesion;
    public javax.swing.JMenuItem jmitemClientes;
    public javax.swing.JMenuItem jmitemProductos;
    public javax.swing.JMenuItem jmitemReporteVentas;
    public javax.swing.JMenuItem jmitemSalir;
    // End of variables declaration//GEN-END:variables
}
