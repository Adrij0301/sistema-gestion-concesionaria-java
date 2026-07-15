package gui.Algoritmos;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;

public class DibujoCarrera extends javax.swing.JPanel implements Runnable {

    private BufferedImage[] ImgAuto; // Arreglo de imágenes de los carros
    private int[] PosicionAuto; // Arreglo de posiciones de los carros
    private boolean carreraTerminada;

    public DibujoCarrera() {
        loadCarImages(); // Cargar las imágenes de los carros
        IniciarPosicionAutos(); // Inicializar las posiciones de los carros
        carreraTerminada = false;
    }

    private void loadCarImages() {
        ImgAuto = new BufferedImage[7]; // Número de imágenes de los carros
        try {
            // Cargar las imágenes de los carros desde archivos
            ImgAuto[0] = ImageIO.read(getClass().getResource("auto0.png"));
            ImgAuto[1] = ImageIO.read(getClass().getResource("auto1.png"));
            ImgAuto[2] = ImageIO.read(getClass().getResource("auto2.png"));
            ImgAuto[3] = ImageIO.read(getClass().getResource("auto3.png"));
            ImgAuto[4] = ImageIO.read(getClass().getResource("auto4.png"));
            ImgAuto[5] = ImageIO.read(getClass().getResource("auto5.png"));
            ImgAuto[6] = ImageIO.read(getClass().getResource("auto6.png"));
        } catch (IOException e) {
        }
    }

    private void IniciarPosicionAutos() {
        int NoAutos = 7; // Número de carros en la carrera
        PosicionAuto = new int[NoAutos];

        // Inicializar todas las posiciones en 0
        for (int i = 0; i < NoAutos; i++) {
            PosicionAuto[i] = 0;
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        try {
            BufferedImage backgroundImage = ImageIO.read(getClass().getResource("BgCarrera.png"));
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
        } catch (IOException e) {
        }

        int y = 50;

        for (int i = 0; i < PosicionAuto.length; i++) {
            int carPosition = PosicionAuto[i];
            BufferedImage carImage = ImgAuto[i];

            // Verificar si la imagen del carro es nula
            if (carImage == null) {
                System.out.println("Error");
                continue; // Pasar a la siguiente iteración del bucle
            }

            // Dibujar la imagen del carro en la posición correspondiente
            g.drawImage(carImage, carPosition, y, null);

            // Dibujar el número de carro al lado de la imagen
            g.drawString(String.valueOf(i + 1), carPosition + carImage.getWidth() + 10, y + carImage.getHeight() / 2);

            y += 80; // Incrementar la posición vertical para el siguiente carro
        }
    }

    public void iniciarCarrera() {
        Thread thread = new Thread(this); // Crear un nuevo hilo para la animación
        thread.start(); // Iniciar el hilo
    }

    public void reiniciarAutos() {
        if (!carreraTerminada) {
            IniciarPosicionAutos(); // Reiniciar las posiciones de los carros
            repaint(); // Repintar el panel para mostrar los cambios
        }
    }

    @Override
    public void run() {
        while (true) {
            // Mover los carros de manera aleatoria
            for (int i = 0; i < PosicionAuto.length; i++) {
                int movement = (int) (Math.random() * 10); // Movimiento aleatorio entre 0 y 9
                PosicionAuto[i] += movement; // Actualizar la posición del carro

                if (PosicionAuto[i] >= 650) {
                    // El carro ha llegado a la meta
                    JOptionPane.showMessageDialog(this, "EL CARRO " + (i + 1) + " GANO!");
                    return;
                }
            }

            // Repintar el panel para mostrar los cambios en la posición de los carros
            repaint();

            try {
                Thread.sleep(40); // Velocidad de los carros
            } catch (InterruptedException ex) {
                return;
            }
        }

    }

    public void setCarreraTerminada(boolean terminada) {
        carreraTerminada = terminada;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
