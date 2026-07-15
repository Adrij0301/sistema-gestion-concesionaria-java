package gui.registro;

import dao.DAO_Registro;
import java.awt.Component;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class DLG_ReadRegistro extends javax.swing.JDialog implements Runnable {

    public DLG_ReadRegistro(java.awt.Frame parent, boolean modal) {
        super(parent, modal);

        initComponents();

        setLocationRelativeTo(parent);

        jLabel8.setText(
                "REGISTRO DE ACTIVIDAD"
        );

        configurarTabla();

        hilo.start();
    }
    private final Thread hilo
            = new Thread(this);

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 440, 1000, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 980, 280));

        jLabel8.setFont(new java.awt.Font("Futurist Fixed-width", 1, 24)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("REPORTES");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 70));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/BgDimension4.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (hilo.isAlive()) {
            hilo.interrupt();
        }

        dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void configurarTabla() {
        jTable1.setRowHeight(25);

        jTable1.setFillsViewportHeight(true);

        jTable1.setAutoCreateRowSorter(true);

        jTable1.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        jTable1.getTableHeader()
                .setReorderingAllowed(false);

        jTable1.setAutoResizeMode(
                javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS
        );

        jTable1.setDefaultEditor(
                Object.class,
                null
        );

        jTable1.setDefaultRenderer(
                Object.class,
                crearRenderizador()
        );
    }

    private DefaultTableCellRenderer crearRenderizador() {
        return new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    javax.swing.JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column
            ) {
                Object valorMostrado = value;

                if (value == null
                        || value.toString()
                                .trim()
                                .isEmpty()) {

                    valorMostrado = "—";
                }

                Component componente
                        = super.getTableCellRendererComponent(
                                table,
                                valorMostrado,
                                isSelected,
                                hasFocus,
                                row,
                                column
                        );

                if (column == 0
                        || column == 5
                        || column == 6) {

                    setHorizontalAlignment(
                            SwingConstants.CENTER
                    );

                } else {

                    setHorizontalAlignment(
                            SwingConstants.LEFT
                    );
                }

                return componente;
            }
        };
    }

    private void configurarColumnas() {
        if (jTable1.getColumnCount() < 7) {
            return;
        }

        TableColumnModel columnas
                = jTable1.getColumnModel();

        columnas.getColumn(0)
                .setPreferredWidth(50);

        columnas.getColumn(1)
                .setPreferredWidth(140);

        columnas.getColumn(2)
                .setPreferredWidth(210);

        columnas.getColumn(3)
                .setPreferredWidth(190);

        columnas.getColumn(4)
                .setPreferredWidth(180);

        columnas.getColumn(5)
                .setPreferredWidth(80);

        columnas.getColumn(6)
                .setPreferredWidth(110);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

    @Override
    public void run() {
        DAO_Registro dao
                = new DAO_Registro();

        DefaultTableModel modelo
                = dao.tablaRegistro();

        String error
                = dao.getUltimoError();

        if (Thread.currentThread().isInterrupted()) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            if (!isDisplayable()) {
                return;
            }

            jTable1.setModel(modelo);

            configurarColumnas();

            if (error != null
                    && !error.isBlank()) {

                JOptionPane.showMessageDialog(
                        this,
                        error,
                        "Error de consulta",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
