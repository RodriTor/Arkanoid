package Clases;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Mi Arkanoid");
        PanelJuego panel = new PanelJuego();

        ventana.setSize(800, 600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false);
        ventana.add(panel);
        ventana.setVisible(true);

        panel.iniciarJuego();
    }
}