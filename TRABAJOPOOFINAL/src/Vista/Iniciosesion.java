package Vista;


public class Iniciosesion extends javax.swing.JFrame {

    public Iniciosesion() {
        initComponents();
        this.setLocationRelativeTo(null);      
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpnliniciosesion = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtcorreo = new javax.swing.JTextPane();
        jbtnIniciarSesion = new javax.swing.JButton();
        jbtnRegistrarse = new javax.swing.JButton();
        txtcontraseña = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jpnliniciosesion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Contraseña:");
        jpnliniciosesion.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, -1, -1));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Correo:");
        jpnliniciosesion.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        jScrollPane1.setViewportView(txtcorreo);

        jpnliniciosesion.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 200, 30));

        jbtnIniciarSesion.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jbtnIniciarSesion.setText("Iniciar sesión");
        jbtnIniciarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jbtnIniciarSesionMouseClicked(evt);
            }
        });
        jbtnIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnIniciarSesionActionPerformed(evt);
            }
        });
        jpnliniciosesion.add(jbtnIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 300, -1, -1));

        jbtnRegistrarse.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jbtnRegistrarse.setText("Registrarse");
        jbtnRegistrarse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnRegistrarseActionPerformed(evt);
            }
        });
        jpnliniciosesion.add(jbtnRegistrarse, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 300, -1, -1));

        txtcontraseña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcontraseñaActionPerformed(evt);
            }
        });
        jpnliniciosesion.add(txtcontraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 200, 30));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/BralexFarmaLogo.jpeg"))); // NOI18N
        jpnliniciosesion.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 80, 200, 200));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondoInicio.jpg"))); // NOI18N
        jpnliniciosesion.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 380));

        getContentPane().add(jpnliniciosesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 380));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnIniciarSesionActionPerformed
        
    }//GEN-LAST:event_jbtnIniciarSesionActionPerformed

    private void jbtnRegistrarseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnRegistrarseActionPerformed

    }//GEN-LAST:event_jbtnRegistrarseActionPerformed

    private void txtcontraseñaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcontraseñaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcontraseñaActionPerformed

    private void jbtnIniciarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jbtnIniciarSesionMouseClicked

    }//GEN-LAST:event_jbtnIniciarSesionMouseClicked

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JButton jbtnIniciarSesion;
    public javax.swing.JButton jbtnRegistrarse;
    public javax.swing.JPanel jpnliniciosesion;
    public javax.swing.JPasswordField txtcontraseña;
    public javax.swing.JTextPane txtcorreo;
    // End of variables declaration//GEN-END:variables
}
