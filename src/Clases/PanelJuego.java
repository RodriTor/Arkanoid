package Clases;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;

public class PanelJuego extends JPanel implements KeyListener, ActionListener {

    private Pelota pelota;
    private Paleta paleta;
    private Ladrillo[] ladrillos;
    private Timer timer;
    // esto son los flag para que el movimiento sea mas fluido 
    private boolean  izqui_preci = false;
    private boolean  dere_preci = false;

    public PanelJuego() {
        setFocusable(true);
        addKeyListener(this);

        pelota = new Pelota(400, 500);
        paleta = new Paleta(350, 550);

        ladrillos = new Ladrillo[30];
        for (int i = 0; i < ladrillos.length; i++) {
            int fila = i / 10;
            int col = i % 10;
            ladrillos[i] = new Ladrillo(60 + col * 70, 50 + fila * 30);
        }

        timer = new Timer(10, this);
    }

    public void iniciarJuego() {
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        pelota.dibujar(g);
        paleta.dibujar(g);

        for (Ladrillo l : ladrillos) {
            if (!l.destruido) {
                l.dibujar(g);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        pelota.mover(getWidth(), getHeight());
        	pelota.rebotarPaleta(paleta);
        for (Ladrillo l : ladrillos) {
            if (!l.destruido) {
                pelota.rebotarLadrillo(l);
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paleta.mover(-20);
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paleta.mover(20);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}