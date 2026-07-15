package gui.cliente.direcciones;

import dao.DAO_Cliente;
import dao.DAO_Direccion;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelos.Cliente;
import modelos.Direccion;
import clases.Validaciones;
import javax.swing.DefaultComboBoxModel;

public class DLG_UpdateDireccion extends javax.swing.JDialog implements Runnable {

    public DLG_UpdateDireccion(java.awt.Frame parent, boolean modal) {
        super(parent, modal);

        initComponents();

        setLocationRelativeTo(parent);

        jButton2.setEnabled(false);

        hilo.start();
    }
    private final Thread hilo
            = new Thread(this);

    private final DAO_Direccion dao
            = new DAO_Direccion();

    private boolean actualizandoDireccion = false;

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jComboBoxCliente = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jComboBoxDireccion = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        jTextFieldIdDireccion = new javax.swing.JTextField();
        jTextFieldCalle = new javax.swing.JTextField();
        jTextFieldNumero = new javax.swing.JTextField();
        jTextFieldCp = new javax.swing.JTextField();
        jTextFieldCiudad = new javax.swing.JTextField();
        jTextFieldColonia = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jTextFieldIdCliente = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel3.setText("Selecciona el cliente");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 90, -1, -1));

        jComboBoxCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxClienteActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 290, -1));

        jLabel9.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel9.setText("Selecciona una direccion");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, -1, -1));

        jComboBoxDireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxDireccionActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 290, -1));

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
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 390, -1));

        jTextFieldIdDireccion.setEditable(false);
        getContentPane().add(jTextFieldIdDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 230, 80, -1));
        getContentPane().add(jTextFieldCalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 260, 200, -1));
        getContentPane().add(jTextFieldNumero, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 290, 200, -1));
        getContentPane().add(jTextFieldCp, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 320, 200, -1));
        getContentPane().add(jTextFieldCiudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 350, 200, -1));
        getContentPane().add(jTextFieldColonia, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 380, 200, -1));

        jLabel7.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel7.setText("Colonia");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, -1, 20));

        jLabel6.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel6.setText("Ciudad");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 350, -1, 20));

        jLabel5.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel5.setText("CP");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 320, -1, 20));

        jLabel2.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel2.setText("Numero");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 290, -1, 20));

        jLabel4.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel4.setText("Calle");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, -1, 20));

        jLabel8.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel8.setText("ID Cliente");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 200, -1, -1));

        jLabel10.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel10.setText("ID direccion");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 230, -1, -1));

        jTextFieldIdCliente.setEditable(false);
        getContentPane().add(jTextFieldIdCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 200, 79, -1));

        jLabel11.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("DIRECCION");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 390, 80));

        jLabel12.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("ACTUALIZAR");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 390, 60));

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
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 450, 390, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/BgDimension2.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 390, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (actualizandoDireccion) {
            return;
        }

        Cliente cliente
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        Direccion direccionSeleccionada
                = (Direccion) jComboBoxDireccion
                        .getSelectedItem();

        if (cliente == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un cliente.",
                    "Cliente no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (direccionSeleccionada == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona una dirección.",
                    "Dirección no seleccionada",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {
            String calle
                    = Validaciones.validarTextoObligatorio(
                            jTextFieldCalle.getText(),
                            "Calle",
                            50
                    );

            int numero
                    = Validaciones.convertirNumeroExterior(
                            jTextFieldNumero.getText()
                    );

            String cpTexto
                    = Validaciones.validarCodigoPostal(
                            jTextFieldCp.getText()
                    );

            String ciudad
                    = Validaciones.validarTextoObligatorio(
                            jTextFieldCiudad.getText(),
                            "Ciudad",
                            50
                    );

            String colonia
                    = Validaciones.validarTextoObligatorio(
                            jTextFieldColonia.getText(),
                            "Colonia",
                            50
                    );

            int cp
                    = Integer.parseInt(cpTexto);

            Direccion direccionActualizada
                    = new Direccion(
                            direccionSeleccionada.getId(),
                            cliente.getId(),
                            numero,
                            cp,
                            calle,
                            ciudad,
                            colonia
                    );

            actualizandoDireccion = true;
            jButton2.setEnabled(false);

            boolean actualizada
                    = dao.actualizarDireccion(
                            direccionActualizada
                    );

            if (actualizada) {
                JOptionPane.showMessageDialog(
                        this,
                        "Dirección actualizada correctamente.",
                        "Actualización completada",
                        JOptionPane.INFORMATION_MESSAGE
                );

                recargarDirecciones(
                        cliente.getId(),
                        direccionActualizada.getId()
                );

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        dao.getUltimoError(),
                        "No se pudo actualizar la dirección",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Datos no válidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } finally {
            actualizandoDireccion = false;

            jButton2.setEnabled(
                    jComboBoxDireccion.getSelectedItem()
                    != null
            );
        }

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBoxClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxClienteActionPerformed
        Cliente cliente
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        if (cliente == null) {
            jTextFieldIdCliente.setText("");

            jComboBoxDireccion.setModel(
                    new DefaultComboBoxModel<>()
            );

            limpiarCamposDireccion();
            jButton2.setEnabled(false);

            return;
        }

        jTextFieldIdCliente.setText(
                String.valueOf(cliente.getId())
        );

        recargarDirecciones(
                cliente.getId(),
                -1
        );
    }//GEN-LAST:event_jComboBoxClienteActionPerformed

    private void jComboBoxDireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxDireccionActionPerformed
        Direccion direccion
                = (Direccion) jComboBoxDireccion
                        .getSelectedItem();

        if (direccion == null) {
            limpiarCamposDireccion();
            jButton2.setEnabled(false);
            return;
        }

        jTextFieldIdDireccion.setText(
                String.valueOf(direccion.getId())
        );

        jTextFieldCalle.setText(
                direccion.getCalle()
        );

        jTextFieldNumero.setText(
                direccion.getNumero() == 0
                ? "S/N"
                : String.valueOf(
                        direccion.getNumero()
                )
        );

        jTextFieldCp.setText(
                String.format(
                        "%05d",
                        direccion.getCp()
                )
        );

        jTextFieldCiudad.setText(
                direccion.getCiudad()
        );

        jTextFieldColonia.setText(
                direccion.getColonia()
        );

        Cliente cliente
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        if (cliente != null) {
            jTextFieldIdCliente.setText(
                    String.valueOf(cliente.getId())
            );
        }

        jButton2.setEnabled(true);
    }//GEN-LAST:event_jComboBoxDireccionActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (hilo.isAlive()) {
            hilo.interrupt();
        }

        dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void recargarDirecciones(
            int idCliente,
            int idDireccionSeleccionada
    ) {
        DefaultComboBoxModel<Direccion> modelo
                = new DAO_Direccion()
                        .listaDireccion(idCliente);

        jComboBoxDireccion.setModel(modelo);

        if (modelo.getSize() == 0) {
            limpiarCamposDireccion();
            jButton2.setEnabled(false);
            return;
        }

        if (idDireccionSeleccionada > 0) {
            for (int i = 0;
                    i < modelo.getSize();
                    i++) {

                Direccion direccion
                        = modelo.getElementAt(i);

                if (direccion.getId()
                        == idDireccionSeleccionada) {

                    jComboBoxDireccion
                            .setSelectedIndex(i);

                    return;
                }
            }
        }

        jComboBoxDireccion.setSelectedIndex(0);
    }

    private void limpiarCamposDireccion() {
        jTextFieldIdDireccion.setText("");
        jTextFieldCalle.setText("");
        jTextFieldNumero.setText("");
        jTextFieldCp.setText("");
        jTextFieldCiudad.setText("");
        jTextFieldColonia.setText("");
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<Cliente> jComboBoxCliente;
    private javax.swing.JComboBox<Direccion> jComboBoxDireccion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField jTextFieldCalle;
    private javax.swing.JTextField jTextFieldCiudad;
    private javax.swing.JTextField jTextFieldColonia;
    private javax.swing.JTextField jTextFieldCp;
    private javax.swing.JTextField jTextFieldIdCliente;
    private javax.swing.JTextField jTextFieldIdDireccion;
    private javax.swing.JTextField jTextFieldNumero;
    // End of variables declaration//GEN-END:variables

    @Override
    public void run() {
        DefaultComboBoxModel<Cliente> modelo
                = new DAO_Cliente().listaClientes();

        if (Thread.currentThread().isInterrupted()) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            jComboBoxCliente.setModel(modelo);

            if (modelo.getSize() == 0) {
                jButton2.setEnabled(false);
                limpiarCamposDireccion();
            }
        });
    }

    private void limpiacajas() {
        jTextFieldIdCliente.setText("");
        limpiarCamposDireccion();
    }
}
