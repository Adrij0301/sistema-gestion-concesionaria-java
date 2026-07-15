package gui.cliente;

import dao.DAO_Cliente;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelos.Administrador;
import modelos.Cliente;
import clases.Validaciones;
import javax.swing.DefaultComboBoxModel;

public class DLG_UpdateCliente extends javax.swing.JDialog implements Runnable {

    private final Administrador a;
    private final Thread hilo
            = new Thread(this);

    private final DAO_Cliente dao
            = new DAO_Cliente();

    private boolean actualizandoCliente = false;

    public DLG_UpdateCliente(java.awt.Frame parent, boolean modal, Administrador a) {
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

        jLabel2 = new javax.swing.JLabel();
        jComboBoxCliente = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        jTextFieldApellido = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldNombre = new javax.swing.JTextField();
        jTextFieldId = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel2.setText("Selecciona el cliente");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, -1, -1));

        jComboBoxCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxClienteActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 252, -1));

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
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 350, -1));
        getContentPane().add(jTextFieldApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 290, 187, -1));

        jLabel4.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel4.setText("Apellido (s)");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 290, -1, 20));

        jLabel3.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel3.setText("Nombre (s)");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 250, -1, 20));
        getContentPane().add(jTextFieldNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 250, 187, -1));

        jTextFieldId.setEditable(false);
        getContentPane().add(jTextFieldId, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, 86, -1));

        jLabel5.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel5.setText("ID");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, 30, 20));

        jLabel6.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("ACTUALIZAR");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 350, 60));

        jLabel7.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("CLIENTE");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 350, 80));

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
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 390, 350, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bg.png"))); // NOI18N
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 350, 450));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (actualizandoCliente) {
            return;
        }

        Cliente clienteSeleccionado
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        if (clienteSeleccionado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un cliente.",
                    "Cliente no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {
            String nombre
                    = Validaciones.validarNombre(
                            jTextFieldNombre.getText(),
                            "Nombre"
                    );

            String apellido
                    = Validaciones.validarNombre(
                            jTextFieldApellido.getText(),
                            "Apellido"
                    );

            Cliente clienteActualizado
                    = new Cliente(
                            clienteSeleccionado.getId(),
                            nombre,
                            apellido
                    );

            actualizandoCliente = true;
            jButton2.setEnabled(false);

            boolean actualizado
                    = dao.actualizarCliente(
                            clienteActualizado,
                            a
                    );

            if (actualizado) {
                JOptionPane.showMessageDialog(
                        this,
                        "Cliente actualizado correctamente.",
                        "Actualización completada",
                        JOptionPane.INFORMATION_MESSAGE
                );

                recargarClientes(
                        clienteActualizado.getId()
                );

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        dao.getUltimoError(),
                        "No se pudo actualizar el cliente",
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
            actualizandoCliente = false;

            jButton2.setEnabled(
                    jComboBoxCliente.getSelectedItem()
                    != null
            );
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBoxClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxClienteActionPerformed
        Cliente cliente
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        if (cliente == null) {
            limpiacajas();
            jButton2.setEnabled(false);
            return;
        }

        jTextFieldId.setText(
                String.valueOf(cliente.getId())
        );

        jTextFieldNombre.setText(
                cliente.getNombre()
        );

        jTextFieldApellido.setText(
                cliente.getApellido()
        );

        jButton2.setEnabled(true);
    }//GEN-LAST:event_jComboBoxClienteActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (hilo.isAlive()) {
            hilo.interrupt();
        }

        dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void recargarClientes(
            int idClienteSeleccionado
    ) {
        DefaultComboBoxModel<Cliente> modelo
                = new DAO_Cliente().listaClientes();

        jComboBoxCliente.setModel(modelo);

        if (modelo.getSize() == 0) {
            limpiacajas();
            jButton2.setEnabled(false);
            return;
        }

        for (int i = 0;
                i < modelo.getSize();
                i++) {

            Cliente cliente
                    = modelo.getElementAt(i);

            if (cliente.getId()
                    == idClienteSeleccionado) {

                jComboBoxCliente
                        .setSelectedIndex(i);

                return;
            }
        }

        jComboBoxCliente.setSelectedIndex(0);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<Cliente> jComboBoxCliente;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField jTextFieldApellido;
    private javax.swing.JTextField jTextFieldId;
    private javax.swing.JTextField jTextFieldNombre;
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

            boolean hayClientes
                    = modelo.getSize() > 0;

            jButton2.setEnabled(hayClientes);
        });
    }

    private void limpiacajas() {
        jTextFieldId.setText("");
        jTextFieldNombre.setText("");
        jTextFieldApellido.setText("");
    }
}
