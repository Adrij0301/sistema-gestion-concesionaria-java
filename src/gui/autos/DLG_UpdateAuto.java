package gui.autos;

import dao.DAO_Auto;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelos.Administrador;
import modelos.Auto;
import clases.Validaciones;
import java.math.BigDecimal;
import javax.swing.DefaultComboBoxModel;

public class DLG_UpdateAuto extends javax.swing.JDialog implements Runnable {

    private final Administrador a;
    private final Thread hilo = new Thread(this);
    private final DAO_Auto dao = new DAO_Auto();

    private boolean actualizandoAuto = false;

    public DLG_UpdateAuto(java.awt.Frame parent, boolean modal, Administrador a) {
        super(parent, modal);

        initComponents();

        this.a = a;

        setLocationRelativeTo(parent);

        jButton2.setEnabled(false);

        hilo.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBoxAuto = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jSpinnerStock = new javax.swing.JSpinner();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextFieldPrecio = new javax.swing.JTextField();
        jTextFieldModelo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextFieldMarca = new javax.swing.JTextField();
        jTextFieldId = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jComboBoxAuto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxAutoActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxAuto, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 220, -1));

        jLabel3.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel3.setText("Selecciona el auto");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, -1, -1));

        jButton2.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Btn.png"))); // NOI18N
        jButton2.setText("ACTUALIZAR");
        jButton2.setContentAreaFilled(false);
        jButton2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 350, -1));
        getContentPane().add(jSpinnerStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, 60, -1));

        jLabel6.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel6.setText("Stock");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 280, -1, 20));

        jLabel5.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel5.setText("Precio");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, -1, 20));
        getContentPane().add(jTextFieldPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 250, 213, -1));
        getContentPane().add(jTextFieldModelo, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 213, -1));

        jLabel4.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel4.setText("Modelo");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, -1, 20));

        jLabel2.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel2.setText("Marca");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, -1, 20));
        getContentPane().add(jTextFieldMarca, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 190, 98, -1));

        jTextFieldId.setEditable(false);
        getContentPane().add(jTextFieldId, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 160, 40, -1));

        jLabel7.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel7.setText("id");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 20, 20));

        jLabel8.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("ACTUALIZAR");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 350, 60));

        jLabel9.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("AUTO");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 350, 80));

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
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 350, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bg.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 350, 450));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (actualizandoAuto) {
            return;
        }

        Auto autoSeleccionado
                = (Auto) jComboBoxAuto.getSelectedItem();

        if (autoSeleccionado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un automóvil.",
                    "Automóvil no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {
            String marca
                    = Validaciones.validarMarcaModelo(
                            jTextFieldMarca.getText(),
                            "Marca"
                    );

            String modelo
                    = Validaciones.validarMarcaModelo(
                            jTextFieldModelo.getText(),
                            "Modelo"
                    );

            BigDecimal precioDecimal
                    = Validaciones.convertirPrecio(
                            jTextFieldPrecio.getText()
                    );

            int stock
                    = ((Number) jSpinnerStock.getValue())
                            .intValue();

            Validaciones.validarStock(stock);

            Auto autoActualizado = new Auto(
                    autoSeleccionado.getId(),
                    precioDecimal.floatValue(),
                    marca,
                    modelo,
                    stock
            );

            actualizandoAuto = true;
            jButton2.setEnabled(false);

            dao.updateAuto(
                    autoActualizado,
                    a
            );

            recargarAutos(
                    autoActualizado.getId()
            );

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Datos no válidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } finally {
            actualizandoAuto = false;

            jButton2.setEnabled(
                    jComboBoxAuto.getSelectedItem()
                    != null
            );
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBoxAutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxAutoActionPerformed
        Auto auto
                = (Auto) jComboBoxAuto.getSelectedItem();

        if (auto == null) {
            limpiacajas();
            jButton2.setEnabled(false);
            return;
        }

        jTextFieldId.setText(
                String.valueOf(auto.getId())
        );

        jTextFieldMarca.setText(
                auto.getMarca()
        );

        jTextFieldModelo.setText(
                auto.getModelo()
        );

        jTextFieldPrecio.setText(
                String.valueOf(auto.getPrecio())
        );

        jSpinnerStock.setValue(
                Math.max(0, auto.getStock())
        );

        jButton2.setEnabled(true);
    }//GEN-LAST:event_jComboBoxAutoActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (hilo.isAlive()) {
            hilo.interrupt();
        }

        dispose();
    }//GEN-LAST:event_jButton3ActionPerformed
    private void limpiacajas() {
        jTextFieldId.setText("");
        jTextFieldMarca.setText("");
        jTextFieldModelo.setText("");
        jTextFieldPrecio.setText("");
        jSpinnerStock.setValue(0);
    }

    private void recargarAutos(
            int idAutoSeleccionado
    ) {
        DefaultComboBoxModel<Auto> modelo
                = new DAO_Auto().listaAutos();

        jComboBoxAuto.setModel(modelo);

        if (modelo.getSize() == 0) {
            limpiacajas();
            jButton2.setEnabled(false);
            return;
        }

        for (int i = 0;
                i < modelo.getSize();
                i++) {

            Auto auto
                    = modelo.getElementAt(i);

            if (auto.getId()
                    == idAutoSeleccionado) {

                jComboBoxAuto.setSelectedIndex(i);
                return;
            }
        }

        jComboBoxAuto.setSelectedIndex(0);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<Auto> jComboBoxAuto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JSpinner jSpinnerStock;
    private javax.swing.JTextField jTextFieldId;
    private javax.swing.JTextField jTextFieldMarca;
    private javax.swing.JTextField jTextFieldModelo;
    private javax.swing.JTextField jTextFieldPrecio;
    // End of variables declaration//GEN-END:variables

    @Override
    public void run() {
        DefaultComboBoxModel<Auto> modelo
                = new DAO_Auto().listaAutos();

        if (Thread.currentThread().isInterrupted()) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            jComboBoxAuto.setModel(modelo);

            boolean hayAutos
                    = modelo.getSize() > 0;

            jButton2.setEnabled(hayAutos);
        });
    }
}
