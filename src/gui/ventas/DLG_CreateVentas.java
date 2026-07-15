package gui.ventas;

import dao.DAO_Auto;
import dao.DAO_Cliente;
import dao.DAO_Direccion;
import dao.DAO_Tarjeta;
import dao.DAO_Ventas;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import modelos.Administrador;
import modelos.Auto;
import modelos.Cliente;
import modelos.Direccion;
import modelos.Tarjeta;
import modelos.Venta;
import clases.Validaciones;


public class DLG_CreateVentas extends javax.swing.JDialog implements Runnable {


    public DLG_CreateVentas(
            java.awt.Frame parent,
            boolean modal,
            Administrador a
    ) {
        super(parent, modal);

        initComponents();

        this.a = a;

        setLocationRelativeTo(parent);

        jButton1.setEnabled(false);

        hilo.start();
    }
    private final Thread hilo
            = new Thread(this);

    private final Administrador a;

    private boolean guardandoVenta = false;


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JlbVentas = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBoxAuto = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jSpinnerStock = new javax.swing.JSpinner();
        jTextFieldModelo = new javax.swing.JTextField();
        jTextFieldPrecio = new javax.swing.JTextField();
        jTextFieldIdAuto = new javax.swing.JTextField();
        jTextFieldMarca = new javax.swing.JTextField();
        jComboBoxCliente = new javax.swing.JComboBox<>();
        jTextFieldIdCliente = new javax.swing.JTextField();
        jTextFieldNombre = new javax.swing.JTextField();
        jTextFieldApellido = new javax.swing.JTextField();
        jTextFieldIdDireccion = new javax.swing.JTextField();
        jTextFieldCalle = new javax.swing.JTextField();
        jTextFieldNumero = new javax.swing.JTextField();
        jTextFieldCp = new javax.swing.JTextField();
        jTextFieldCiudad = new javax.swing.JTextField();
        jTextFieldColonia = new javax.swing.JTextField();
        jTextFieldIdTarjeta = new javax.swing.JTextField();
        jTextFieldBanco = new javax.swing.JTextField();
        jTextFieldNoTarjeta = new javax.swing.JTextField();
        jComboBoxDireccion = new javax.swing.JComboBox<>();
        jComboBoxTarjeta = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1000, 500));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JlbVentas.setFont(new java.awt.Font("Futurist Fixed-width", 1, 36)); // NOI18N
        JlbVentas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JlbVentas.setText(" CREAR VENTA");
        JlbVentas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        JlbVentas.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        JlbVentas.setInheritsPopupMenu(false);
        getContentPane().add(JlbVentas, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 1000, 30));

        jLabel2.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel2.setText("Selecciona un auto");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, 150, 40));

        jComboBoxAuto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxAutoActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxAuto, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 210, -1));

        jLabel6.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel6.setText("Cantidad");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 330, 60, 20));
        getContentPane().add(jSpinnerStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 330, -1, -1));

        jTextFieldModelo.setEditable(false);
        getContentPane().add(jTextFieldModelo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 250, 209, -1));

        jTextFieldPrecio.setEditable(false);
        getContentPane().add(jTextFieldPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 290, 209, -1));

        jTextFieldIdAuto.setEditable(false);
        getContentPane().add(jTextFieldIdAuto, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 170, 209, -1));

        jTextFieldMarca.setEditable(false);
        getContentPane().add(jTextFieldMarca, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, 209, -1));

        jComboBoxCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxClienteActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 130, 210, -1));

        jTextFieldIdCliente.setEditable(false);
        getContentPane().add(jTextFieldIdCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 170, 54, -1));

        jTextFieldNombre.setEditable(false);
        getContentPane().add(jTextFieldNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 210, 150, -1));

        jTextFieldApellido.setEditable(false);
        getContentPane().add(jTextFieldApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 250, 150, -1));

        jTextFieldIdDireccion.setEditable(false);
        getContentPane().add(jTextFieldIdDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 170, 60, -1));

        jTextFieldCalle.setEditable(false);
        getContentPane().add(jTextFieldCalle, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 210, 180, -1));

        jTextFieldNumero.setEditable(false);
        getContentPane().add(jTextFieldNumero, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 290, 50, -1));

        jTextFieldCp.setEditable(false);
        getContentPane().add(jTextFieldCp, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 290, 80, -1));

        jTextFieldCiudad.setEditable(false);
        getContentPane().add(jTextFieldCiudad, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 250, 180, -1));

        jTextFieldColonia.setEditable(false);
        getContentPane().add(jTextFieldColonia, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 330, 180, -1));

        jTextFieldIdTarjeta.setEditable(false);
        getContentPane().add(jTextFieldIdTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 390, 40, -1));

        jTextFieldBanco.setEditable(false);
        getContentPane().add(jTextFieldBanco, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 430, 160, -1));

        jTextFieldNoTarjeta.setEditable(false);
        getContentPane().add(jTextFieldNoTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 430, 210, -1));

        jComboBoxDireccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxDireccionActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 130, 250, -1));

        jComboBoxTarjeta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxTarjetaActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBoxTarjeta, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 350, 220, -1));

        jButton1.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Btn.png"))); // NOI18N
        jButton1.setText("GUARDAR COMPRA");
        jButton1.setContentAreaFilled(false);
        jButton1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 390, 300, 30));

        jButton2.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Btn.png"))); // NOI18N
        jButton2.setText("SALIR");
        jButton2.setBorder(null);
        jButton2.setContentAreaFilled(false);
        jButton2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 430, -1, -1));

        jLabel23.setFont(new java.awt.Font("Futurist Fixed-width", 1, 12)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel23.setText("DATOS DEL AUTO");
        jLabel23.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 210, 20));

        jLabel24.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel24.setText("ID Auto");
        getContentPane().add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 170, 60, 20));

        jLabel25.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel25.setText("Marca");
        getContentPane().add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 210, 60, 20));

        jLabel26.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel26.setText("Modelo");
        getContentPane().add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, 60, 20));

        jLabel27.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel27.setText("Precio");
        getContentPane().add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 290, 60, 20));

        jLabel28.setBackground(new java.awt.Color(255, 255, 255));
        jLabel28.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel28.setText("Selecciona una direccion");
        getContentPane().add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 110, -1, -1));

        jLabel29.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel29.setText("Selecciona un cliente");
        getContentPane().add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 110, -1, -1));

        jLabel30.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel30.setText("Selecciona una tarjeta");
        getContentPane().add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 330, -1, -1));

        jLabel32.setFont(new java.awt.Font("Futurist Fixed-width", 1, 12)); // NOI18N
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel32.setText("TARJETA");
        getContentPane().add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 300, 210, -1));

        jLabel33.setFont(new java.awt.Font("Futurist Fixed-width", 1, 12)); // NOI18N
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel33.setText("DATOS DEL CLIENTE");
        getContentPane().add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 80, 240, -1));

        jLabel34.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel34.setText("Apellido");
        getContentPane().add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 250, -1, 20));

        jLabel35.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel35.setText("Nombre");
        getContentPane().add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 210, -1, 20));

        jLabel36.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel36.setText("ID Cliente");
        getContentPane().add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 170, -1, 20));

        jLabel37.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel37.setText("ID Direccion");
        getContentPane().add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 170, 60, 20));

        jLabel38.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel38.setText("Numero");
        getContentPane().add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 290, -1, 20));

        jLabel39.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel39.setText("Colonia");
        getContentPane().add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 330, 40, 20));

        jLabel40.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel40.setText("Ciudad");
        getContentPane().add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 250, 50, 20));

        jLabel41.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel41.setText("Calle");
        getContentPane().add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 210, 70, 20));

        jLabel42.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel42.setText("CP");
        getContentPane().add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 290, 40, 20));

        jLabel43.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel43.setText("ID Tarjeta");
        getContentPane().add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 390, -1, 20));

        jLabel44.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel44.setText("Banco");
        getContentPane().add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 430, -1, 20));

        jLabel45.setFont(new java.awt.Font("Futurist Fixed-width", 0, 10)); // NOI18N
        jLabel45.setText("No.Tarjeta");
        getContentPane().add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 430, 60, 20));

        jLabel46.setFont(new java.awt.Font("Futurist Fixed-width", 1, 12)); // NOI18N
        jLabel46.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel46.setText("DIRECCION");
        getContentPane().add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 80, 250, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/BgDimension4.png"))); // NOI18N
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBoxAutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxAutoActionPerformed
        Auto auto
                = (Auto) jComboBoxAuto
                        .getSelectedItem();

        if (auto == null) {
            jTextFieldIdAuto.setText("");
            jTextFieldMarca.setText("");
            jTextFieldModelo.setText("");
            jTextFieldPrecio.setText("");

            jSpinnerStock.setModel(
                    new SpinnerNumberModel(
                            0,
                            0,
                            0,
                            1
                    )
            );

            actualizarEstadoBotonGuardar();
            return;
        }

        jTextFieldIdAuto.setText(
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

        int stock
                = Math.max(
                        0,
                        auto.getStock()
                );

        int cantidadInicial
                = stock > 0 ? 1 : 0;

        jSpinnerStock.setModel(
                new SpinnerNumberModel(
                        cantidadInicial,
                        cantidadInicial,
                        stock,
                        1
                )
        );

        actualizarEstadoBotonGuardar();
    }//GEN-LAST:event_jComboBoxAutoActionPerformed

    private void jComboBoxClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxClienteActionPerformed
        Cliente cliente
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        if (cliente == null) {
            jTextFieldIdCliente.setText("");
            jTextFieldNombre.setText("");
            jTextFieldApellido.setText("");

            jComboBoxDireccion.setModel(
                    new DefaultComboBoxModel<>()
            );

            jComboBoxTarjeta.setModel(
                    new DefaultComboBoxModel<>()
            );

            actualizarEstadoBotonGuardar();
            return;
        }

        jTextFieldIdCliente.setText(
                String.valueOf(cliente.getId())
        );

        jTextFieldNombre.setText(
                cliente.getNombre()
        );

        jTextFieldApellido.setText(
                cliente.getApellido()
        );

        jComboBoxDireccion.setModel(
                new DAO_Direccion()
                        .listaDireccion(
                                cliente.getId()
                        )
        );

        jComboBoxTarjeta.setModel(
                new DAO_Tarjeta()
                        .listaTarjeta(
                                cliente.getId()
                        )
        );

        actualizarEstadoBotonGuardar();
    }//GEN-LAST:event_jComboBoxClienteActionPerformed

    private void jComboBoxDireccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxDireccionActionPerformed
        Direccion direccion
                = (Direccion) jComboBoxDireccion
                        .getSelectedItem();

        if (direccion == null) {
            jTextFieldIdDireccion.setText("");
            jTextFieldCalle.setText("");
            jTextFieldCiudad.setText("");
            jTextFieldColonia.setText("");
            jTextFieldCp.setText("");
            jTextFieldNumero.setText("");

            actualizarEstadoBotonGuardar();
            return;
        }

        jTextFieldIdDireccion.setText(
                String.valueOf(direccion.getId())
        );

        jTextFieldCalle.setText(
                direccion.getCalle()
        );

        jTextFieldCiudad.setText(
                direccion.getCiudad()
        );

        jTextFieldColonia.setText(
                direccion.getColonia()
        );

        jTextFieldCp.setText(
                String.format(
                        "%05d",
                        direccion.getCp()
                )
        );

        jTextFieldNumero.setText(
                direccion.getNumero() == 0
                ? "S/N"
                : String.valueOf(
                        direccion.getNumero()
                )
        );

        actualizarEstadoBotonGuardar();

    }//GEN-LAST:event_jComboBoxDireccionActionPerformed

    private void jComboBoxTarjetaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxTarjetaActionPerformed
        Tarjeta tarjeta
                = (Tarjeta) jComboBoxTarjeta
                        .getSelectedItem();

        if (tarjeta == null) {
            jTextFieldIdTarjeta.setText("");
            jTextFieldBanco.setText("");
            jTextFieldNoTarjeta.setText("");

            actualizarEstadoBotonGuardar();
            return;
        }

        jTextFieldIdTarjeta.setText(
                String.valueOf(tarjeta.getId())
        );

        jTextFieldBanco.setText(
                tarjeta.getBanco()
        );

        jTextFieldNoTarjeta.setText(
                DAO_Tarjeta.ocultarNumeroTarjeta(
                        tarjeta.getNoTarjeta()
                )
        );

        actualizarEstadoBotonGuardar();
    }//GEN-LAST:event_jComboBoxTarjetaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (guardandoVenta) {
            return;
        }

        if (a == null
                || a.getId() <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo identificar al administrador.",
                    "Administrador no válido",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Auto auto
                = (Auto) jComboBoxAuto
                        .getSelectedItem();

        Cliente cliente
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        Direccion direccion
                = (Direccion) jComboBoxDireccion
                        .getSelectedItem();

        Tarjeta tarjeta
                = (Tarjeta) jComboBoxTarjeta
                        .getSelectedItem();

        if (auto == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un automóvil.",
                    "Automóvil no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (cliente == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Selecciona un cliente.",
                    "Cliente no seleccionado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (direccion == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "El cliente no tiene una dirección seleccionada.",
                    "Dirección no seleccionada",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (tarjeta == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "El cliente no tiene una tarjeta seleccionada.",
                    "Tarjeta no seleccionada",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {
            int cantidad
                    = ((Number) jSpinnerStock.getValue())
                            .intValue();

            Validaciones.validarCantidadVenta(
                    cantidad
            );

            if (cantidad > auto.getStock()) {
                throw new IllegalArgumentException(
                        "Solo hay "
                        + auto.getStock()
                        + " unidades disponibles."
                );
            }

            Venta venta
                    = new Venta(
                            a.getId(),
                            cliente.getId(),
                            auto.getId(),
                            cantidad,
                            0.0f,
                            direccion.getId(),
                            tarjeta.getId()
                    );

            guardandoVenta = true;
            actualizarEstadoBotonGuardar();

            DAO_Ventas dao
                    = new DAO_Ventas();

            boolean guardada
                    = dao.registrarVenta(
                            venta,
                            a
                    );

            if (guardada) {
                JOptionPane.showMessageDialog(
                        this,
                        "Venta registrada correctamente.\n"
                        + "ID de venta: "
                        + venta.getId(),
                        "Venta completada",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        dao.getUltimoError(),
                        "No se pudo registrar la venta",
                        JOptionPane.ERROR_MESSAGE
                );
            }


            recargarAutomoviles(
                    auto.getId()
            );

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Datos no válidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } finally {
            guardandoVenta = false;
            actualizarEstadoBotonGuardar();
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (hilo.isAlive()) {
            hilo.interrupt();
        }

        dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void actualizarEstadoBotonGuardar() {
        Auto auto
                = (Auto) jComboBoxAuto
                        .getSelectedItem();

        Cliente cliente
                = (Cliente) jComboBoxCliente
                        .getSelectedItem();

        Direccion direccion
                = (Direccion) jComboBoxDireccion
                        .getSelectedItem();

        Tarjeta tarjeta
                = (Tarjeta) jComboBoxTarjeta
                        .getSelectedItem();

        boolean administradorValido
                = a != null
                && a.getId() > 0;

        boolean autoDisponible
                = auto != null
                && auto.getStock() > 0;

        boolean datosCompletos
                = administradorValido
                && autoDisponible
                && cliente != null
                && direccion != null
                && tarjeta != null;

        jButton1.setEnabled(
                datosCompletos
                && !guardandoVenta
        );
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel JlbVentas;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<Auto> jComboBoxAuto;
    private javax.swing.JComboBox<Cliente> jComboBoxCliente;
    private javax.swing.JComboBox<Direccion> jComboBoxDireccion;
    private javax.swing.JComboBox<Tarjeta> jComboBoxTarjeta;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JSpinner jSpinnerStock;
    private javax.swing.JTextField jTextFieldApellido;
    private javax.swing.JTextField jTextFieldBanco;
    private javax.swing.JTextField jTextFieldCalle;
    private javax.swing.JTextField jTextFieldCiudad;
    private javax.swing.JTextField jTextFieldColonia;
    private javax.swing.JTextField jTextFieldCp;
    private javax.swing.JTextField jTextFieldIdAuto;
    private javax.swing.JTextField jTextFieldIdCliente;
    private javax.swing.JTextField jTextFieldIdDireccion;
    private javax.swing.JTextField jTextFieldIdTarjeta;
    private javax.swing.JTextField jTextFieldMarca;
    private javax.swing.JTextField jTextFieldModelo;
    private javax.swing.JTextField jTextFieldNoTarjeta;
    private javax.swing.JTextField jTextFieldNombre;
    private javax.swing.JTextField jTextFieldNumero;
    private javax.swing.JTextField jTextFieldPrecio;
    // End of variables declaration//GEN-END:variables

    @Override
    public void run() {
        DefaultComboBoxModel<Auto> modeloAutos
                = new DAO_Auto().listaAutos();

        DefaultComboBoxModel<Cliente> modeloClientes
                = new DAO_Cliente().listaClientes();

        if (Thread.currentThread().isInterrupted()) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            jComboBoxAuto.setModel(
                    modeloAutos
            );

            jComboBoxCliente.setModel(
                    modeloClientes
            );

            actualizarEstadoBotonGuardar();
        });
    }

    private void recargarAutomoviles(
            int idAutoSeleccionado
    ) {

        DefaultComboBoxModel<Auto> modelo
                = new DAO_Auto().listaAutos();

        jComboBoxAuto.setModel(modelo);

        if (modelo.getSize() == 0) {
            actualizarEstadoBotonGuardar();
            return;
        }

        int indiceSeleccionado = 0;

        for (int i = 0;
                i < modelo.getSize();
                i++) {

            Auto auto
                    = modelo.getElementAt(i);

            if (auto.getId()
                    == idAutoSeleccionado) {

                indiceSeleccionado = i;
                break;
            }
        }

        jComboBoxAuto.setSelectedIndex(
                indiceSeleccionado
        );

        actualizarEstadoBotonGuardar();
    }

    private void limpiacajas() {
        jTextFieldIdAuto.setText("");
        jTextFieldMarca.setText("");
        jTextFieldModelo.setText("");
        jTextFieldPrecio.setText("");

        jTextFieldIdCliente.setText("");
        jTextFieldNombre.setText("");
        jTextFieldApellido.setText("");

        jTextFieldIdDireccion.setText("");
        jTextFieldCalle.setText("");
        jTextFieldCiudad.setText("");
        jTextFieldColonia.setText("");
        jTextFieldCp.setText("");
        jTextFieldNumero.setText("");

        jTextFieldIdTarjeta.setText("");
        jTextFieldBanco.setText("");
        jTextFieldNoTarjeta.setText("");

        jSpinnerStock.setModel(
                new SpinnerNumberModel(
                        0,
                        0,
                        0,
                        1
                )
        );

        if (jComboBoxAuto.getItemCount() > 0) {
            jComboBoxAuto.setSelectedIndex(0);
        }

        if (jComboBoxCliente.getItemCount() > 0) {
            jComboBoxCliente.setSelectedIndex(0);
        }

        actualizarEstadoBotonGuardar();

    }
}
