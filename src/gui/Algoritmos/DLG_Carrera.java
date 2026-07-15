package gui.Algoritmos;

import java.awt.BorderLayout;

public class DLG_Carrera extends javax.swing.JDialog {

    private DibujoCarrera dibujoCarrera;

    public DLG_Carrera(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(this);

        dibujoCarrera = new DibujoCarrera();
        jPanel1.setLayout(new BorderLayout());
        jPanel1.add(dibujoCarrera, BorderLayout.CENTER);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BotonReiniciarCarros = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        BotonEmpezarCarrera = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BotonReiniciarCarros.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        BotonReiniciarCarros.setForeground(new java.awt.Color(255, 255, 255));
        BotonReiniciarCarros.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Btn.png"))); // NOI18N
        BotonReiniciarCarros.setText("REINICIAR");
        BotonReiniciarCarros.setContentAreaFilled(false);
        BotonReiniciarCarros.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BotonReiniciarCarros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonReiniciarCarrosActionPerformed(evt);
            }
        });
        getContentPane().add(BotonReiniciarCarros, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 760, 310, -1));

        jButton3.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Btn.png"))); // NOI18N
        jButton3.setText("SALIR");
        jButton3.setBorder(null);
        jButton3.setContentAreaFilled(false);
        jButton3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 760, 300, -1));

        jPanel1.setPreferredSize(new java.awt.Dimension(800, 650));

        BotonEmpezarCarrera.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        BotonEmpezarCarrera.setForeground(new java.awt.Color(255, 255, 255));
        BotonEmpezarCarrera.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Btn.png"))); // NOI18N
        BotonEmpezarCarrera.setText("EMPEZAR");
        BotonEmpezarCarrera.setContentAreaFilled(false);
        BotonEmpezarCarrera.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BotonEmpezarCarrera.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonEmpezarCarreraActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(230, 230, 230)
                .addComponent(BotonEmpezarCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(260, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(607, Short.MAX_VALUE)
                .addComponent(BotonEmpezarCarrera)
                .addContainerGap())
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 800, -1));

        jLabel1.setFont(new java.awt.Font("Futurist Fixed-width", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("CARRERITAS");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 840, 78));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/BgDimension5.png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 840, 810));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonEmpezarCarreraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonEmpezarCarreraActionPerformed
        dibujoCarrera.iniciarCarrera();
    }//GEN-LAST:event_BotonEmpezarCarreraActionPerformed

    private void BotonReiniciarCarrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonReiniciarCarrosActionPerformed
        dibujoCarrera.reiniciarAutos();
    }//GEN-LAST:event_BotonReiniciarCarrosActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonEmpezarCarrera;
    private javax.swing.JButton BotonReiniciarCarros;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
