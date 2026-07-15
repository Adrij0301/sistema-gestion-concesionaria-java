package gui.Algoritmos;

import java.awt.Color;
import java.awt.Graphics;


public class dibujoBurbuja extends javax.swing.JPanel implements Runnable {

    /**
     * Creates new form arreglodibujado
     *
     * @param arreglo
     */
    public dibujoBurbuja(int[] arreglo) {
        initComponents();
        this.arreglo = arreglo;
    }
    int[] arreglo;

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        int x = 50;
        int n = arreglo.length;
        int maxValue = getMaxValue(arreglo); // Obtener el valor máximo del arreglo
        g.setColor(Color.black);
        for (int i = 0; i < n; i++) {
            int barHeight = (int) ((arreglo[i] * getHeight() * 0.5) / maxValue); // Calcular la altura proporcional
            int y = getHeight() - barHeight - 50; // Calcular la posición vertical del rectángulo

            g.drawRect(x, y, 20, barHeight);
            g.drawString(Integer.toString(arreglo[i]), x, y + barHeight + 15); // Mostrar el valor del arreglo debajo de la barra
            x += 30;
        }
    }

// Método auxiliar para obtener el valor máximo del arreglo
    private int getMaxValue(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setOpaque(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
    public void run() {
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    // Intercambiar elementos
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    //repintamos todo
                    repaint();
                    try {
                        //un sleep
                        Thread.sleep(100);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        }

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
