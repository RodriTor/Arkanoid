package Clases;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Arkanoid");
            PanelJuego panel = new PanelJuego();

            ventana.setSize(800, 600);
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setResizable(false);
            ventana.add(panel);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);

            panel.iniciarJuego();
            panel.requestFocusInWindow();
        });
    }
}
