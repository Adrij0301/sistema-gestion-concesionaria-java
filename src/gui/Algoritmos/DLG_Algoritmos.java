package gui.Algoritmos;

public class DLG_Algoritmos extends javax.swing.JDialog {

    public DLG_Algoritmos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(this);

        jPanel2.add(arregloBurbuja);
        jPanel3.add(arregloSeleccion);
        jPanel4.add(arregloInsercion);
        jPanel5.add(arregloHeapSort);
    }

    dibujoBurbuja arregloBurbuja = new dibujoBurbuja(generaArreglo());
    dibujoSeleccion arregloSeleccion = new dibujoSeleccion(generaArreglo());
    dibujoInsercion arregloInsercion = new dibujoInsercion(generaArreglo());
    dibujoHeapSort arregloHeapSort = new dibujoHeapSort(generaArreglo());

    public int[] generaArreglo() {
        int[] arreglo = new int[15];
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = (int) (Math.random() * 100);
        }
        return arreglo;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 720));
        setPreferredSize(new java.awt.Dimension(1295, 740));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setOpaque(false);

        jButton1.setText("ordenar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("genera");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2)
                .addContainerGap(579, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, 660));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("burbuja"));
        jPanel2.setOpaque(false);
        jPanel2.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 40, 550, 320));

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Seleccion"));
        jPanel3.setOpaque(false);
        jPanel3.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 370, 550, 320));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Insercion"));
        jPanel4.setOpaque(false);
        jPanel4.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 40, 550, 320));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("HeapSort"));
        jPanel5.setOpaque(false);
        jPanel5.setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 370, 550, 320));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondoAlgoritmo.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setPreferredSize(new java.awt.Dimension(1280, 720));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        Thread burbuja = new Thread(arregloBurbuja);
        burbuja.start();
        Thread seleccion = new Thread(arregloSeleccion);
        seleccion.start();
        Thread insercion = new Thread(arregloInsercion);
        insercion.start();
        Thread heapsort = new Thread(arregloHeapSort);
        heapsort.start();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        //burbuja
        arregloBurbuja = new dibujoBurbuja(generaArreglo());
        jPanel2.removeAll();
        jPanel2.add(arregloBurbuja);
        jPanel2.revalidate();
        jPanel2.repaint();
        //seleccion
        arregloSeleccion = new dibujoSeleccion(generaArreglo());
        jPanel3.removeAll();
        jPanel3.add(arregloSeleccion);
        jPanel3.revalidate();
        jPanel3.repaint();
        //insercion
        arregloInsercion = new dibujoInsercion(generaArreglo());
        jPanel4.removeAll();
        jPanel4.add(arregloInsercion);
        jPanel4.revalidate();
        jPanel4.repaint();
        //heapsort
        arregloHeapSort = new dibujoHeapSort(generaArreglo());
        jPanel5.removeAll();
        jPanel5.add(arregloHeapSort);
        jPanel5.revalidate();
        jPanel5.repaint();
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    // End of variables declaration//GEN-END:variables
}
