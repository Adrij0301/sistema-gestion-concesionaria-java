package gui.Algoritmos;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame();
                DibujoCarrera panel = new DibujoCarrera();
                frame.add(panel);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(800, 650);
                frame.setVisible(true);
                Thread thread = new Thread(panel);
                thread.start();
            }
        });
    }
}
