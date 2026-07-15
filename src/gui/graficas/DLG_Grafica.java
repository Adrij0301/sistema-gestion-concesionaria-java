package gui.graficas;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

import database.conexion;

public class DLG_Grafica extends javax.swing.JDialog {

    public DLG_Grafica(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        mostrarGrafica();
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelGraficaPastel = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        javax.swing.GroupLayout PanelGraficaPastelLayout = new javax.swing.GroupLayout(PanelGraficaPastel);
        PanelGraficaPastel.setLayout(PanelGraficaPastelLayout);
        PanelGraficaPastelLayout.setHorizontalGroup(
            PanelGraficaPastelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        PanelGraficaPastelLayout.setVerticalGroup(
            PanelGraficaPastelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );

        getContentPane().add(PanelGraficaPastel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 770, 400));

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
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 437, 840, 100));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/BgDimension6.png"))); // NOI18N
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 850, 550));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private int obtenerMarca(String marca, Connection conn) throws SQLException {
        int estadistico = 0; 
        try {
            Statement statement = conn.createStatement(); 
            String query = "SELECT COUNT(*) AS recuento FROM tiendacarros.autos WHERE marca = '" + marca + "'";
           
            ResultSet resultSet = statement.executeQuery(query); 
            if (resultSet.next()) {
                estadistico = resultSet.getInt("recuento"); 
            }
        } catch (SQLException e) {
            throw e;
        }
        return estadistico;
    }

    private DefaultPieDataset obtenerDataset() throws SQLException, Exception {
        DefaultPieDataset dataset = new DefaultPieDataset(); 

        conexion db = new conexion();
        Connection conn = null; 
        try {
            db.conectar(); 
            conn = db.conexion; 

            Statement statement = conn.createStatement(); 
            ResultSet resultSet = statement.executeQuery("SELECT DISTINCT marca FROM tiendacarros.autos");
            

            while (resultSet.next()) {
                String marca = resultSet.getString("marca"); 
                int count = obtenerMarca(marca, conn); 
                dataset.setValue(marca, count); 
            }
        } catch (SQLException e) {
            throw e;
        } finally {
            if (conn != null) {
                conn.close();
            }
        }

        return dataset;
    }

    private void mostrarGrafica() {
    try {
        DefaultPieDataset dataset = obtenerDataset();
        JFreeChart chart = ChartFactory.createPieChart("GRAFICA DE PASTEL", dataset, true, true, false);
        //Crea la grafica

        ChartPanel chartPanel = new ChartPanel(chart); 
        chartPanel.setPreferredSize(new Dimension(500, 500)); 

        PanelGraficaPastel.setLayout(new BorderLayout());
        PanelGraficaPastel.add(chartPanel, BorderLayout.CENTER);
    } catch (Exception e) {
    }
}



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelGraficaPastel;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
