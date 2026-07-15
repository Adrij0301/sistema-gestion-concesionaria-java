package gui.cliente.tarjetas;

import clases.Validaciones;
import dao.DAO_Cliente;
import dao.DAO_Tarjeta;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelos.Cliente;
import modelos.Tarjeta;

public class DLG_CreateTarjeta extends javax.swing.JDialog implements Runnable {

    public DLG_CreateTarjeta(java.awt.Frame parent, boolean modal) {
        super(parent, modal);

        initComponents();

        setLocationRelativeTo(parent);

        jButton1.setEnabled(false);

        hilo.start();
    }
    private final Thread hilo
            = new Thread(this);

    private final DAO_Tarjeta dao
            = new DAO_Tarjeta();

    private boolean guardandoTarjeta = false;

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jTextFieldIdCliente = new javax.swing.JTextField();
        jTextFieldBanco = new javax.swing.JTextField();
        jTextFieldNoTarjeta = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 252, -1));

        jButton1.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Btn.png"))); // NOI18N
        jButton1.setText("GUARDAR");
        jButton1.setContentAreaFilled(false);
        jButton1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, -1, -1));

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

        jTextFieldIdCliente.setEditable(false);
        getContentPane().add(jTextFieldIdCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 210, 86, -1));
        getContentPane().add(jTextFieldBanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 250, 187, -1));
        getContentPane().add(jTextFieldNoTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 280, 187, -1));

        jLabel5.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("CREAR TARJETA");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 350, 80));

        jLabel7.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel7.setText("Llene los campos correctamente");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 90, -1, -1));

        jLabel9.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel9.setText("Selecciona el cliente");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, -1, -1));

        jLabel10.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel10.setText("Cliente");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 216, -1, 20));

        jLabel11.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel11.setText("ID");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 220, -1, -1));

        jLabel3.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel3.setText("Banco");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 250, -1, 20));

        jLabel12.setFont(new java.awt.Font("Futurist Fixed-width", 0, 12)); // NOI18N
        jLabel12.setText("No.Tarjeta");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, -1, 20));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/bg.png"))); // NOI18N
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 350, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        Cliente cliente
                = (Cliente) jComboBox1.getSelectedItem();

        if (cliente == null) {
            jTextFieldIdCliente.setText("");
            jButton1.setEnabled(false);
            return;
        }

        jTextFieldIdCliente.setText(
                String.valueOf(cliente.getId())
        );

        jButton1.setEnabled(
                !guardandoTarjeta
        );
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (guardandoTarjeta) {
            return;
        }

        Cliente cliente
                = (Cliente) jComboBox1.getSelectedItem();

        if (cliente == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un cliente.",
                    "Cliente no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {
            String banco
                    = Validaciones.validarBanco(
                            jTextFieldBanco.getText()
                    );

            String numeroTarjeta
                    = Validaciones.validarNumeroTarjeta(
                            jTextFieldNoTarjeta.getText()
                    );

            Tarjeta tarjeta
                    = new Tarjeta(
                            cliente.getId(),
                            banco,
                            numeroTarjeta
                    );

            guardandoTarjeta = true;
            jButton1.setEnabled(false);

            boolean registrada
                    = dao.registrarTarjeta(
                            tarjeta
                    );

            if (registrada) {
                JOptionPane.showMessageDialog(
                        this,
                        "Tarjeta registrada correctamente.\n"
                        + "Terminación: "
                        + numeroTarjeta.substring(12),
                        "Registro completado",
                        JOptionPane.INFORMATION_MESSAGE
                );

                limpiacajas();

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        dao.getUltimoError(),
                        "No se pudo registrar la tarjeta",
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
            guardandoTarjeta = false;

            jButton1.setEnabled(
                    jComboBox1.getSelectedItem() != null
            );
        }


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (hilo.isAlive()) {
            hilo.interrupt();
        }

        dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<Cliente> jComboBox1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField jTextFieldBanco;
    private javax.swing.JTextField jTextFieldIdCliente;
    private javax.swing.JTextField jTextFieldNoTarjeta;
    // End of variables declaration//GEN-END:variables

    @Override
    public void run() {
        DefaultComboBoxModel<Cliente> modelo
                = new DAO_Cliente().listaClientes();

        if (Thread.currentThread().isInterrupted()) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            jComboBox1.setModel(modelo);

            jButton1.setEnabled(
                    modelo.getSize() > 0
            );
        });
    }

    private void limpiacajas() {
        jTextFieldBanco.setText("");
        jTextFieldNoTarjeta.setText("");

        Cliente cliente
                = (Cliente) jComboBox1.getSelectedItem();

        if (cliente == null) {
            jTextFieldIdCliente.setText("");
        } else {
            jTextFieldIdCliente.setText(
                    String.valueOf(cliente.getId())
            );
        }

        jTextFieldBanco.requestFocusInWindow();

    }
}
