package Clases;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PanelJuego extends JPanel implements KeyListener, ActionListener {

    private Pelota pelota;
    private Paleta paleta;
    private Ladrillo[] ladrillos;
    private Timer timer;
    private boolean juegoActivo = false;
    private int puntaje = 0;
    private int vidas = 3;
    private int nivel = 1;

    private boolean moverIzquierda = false;
    private boolean moverDerecha = false;

    public PanelJuego() {
        setFocusable(true);
        addKeyListener(this);

        paleta = new Paleta(350, 550);
        pelota = new Pelota(paleta.x + paleta.anchura / 2 - 7, paleta.y - 15);

        crearLadrillos();

        timer = new Timer(5, this);
    }

    private void crearLadrillos() {
        int filas = 0, columnas = 10;
        switch (nivel) {
            case 1: filas = 4; break;
            case 2: filas = 5; break;
            case 3: filas = 6; break;
            case 4: filas  = 7; break;
            case 5: filas = 8; break;
            
        }
        if(nivel == 4) {
        	int ma_col=9;
        	int latri= 0;
        	for(int fila = 0; fila<5; fila ++) {
        		int inicio = fila;
        		int fin = ma_col - filas;
        		
        		for(int col = inicio; col < fin ;col++) {
        			ladrillos[latri++] = new Ladrillo(60 + col * 70, 50 + fila * 30, fila);
        		}
        	}
        }
        if(nivel == 5) {
        	int fila_x=8;
        	int colx = 10;
        	ladrillos = new Ladrillo[fila_x*colx];
        	int index = 0; 
        	  for (int fila = 0; fila < fila_x; fila++) {
        	        for (int col = 0; col < colx; col++) {
        	            if (fila == col || fila + col == colx - 1) { // forma X
        	                ladrillos[index++] = new Ladrillo(60 + col * 70, 50 + fila * 30, fila);
        	            } else {
        	                ladrillos[index++] = new Ladrillo(0, 0, fila); // ladrillo invecil
        	                ladrillos[index-1].destruido = true; // no se dibuja ni colisiona
        	            }
        	            
        	              
        	        }
        	    }
        	
        }
        ladrillos = new Ladrillo[filas * columnas];
        for (int i = 0; i < ladrillos.length; i++) {
            int fila = i / columnas;
            int col = i % columnas;
            ladrillos[i] = new Ladrillo(60 + col * 70, 50 + fila * 30, fila);
            
        }
    }

    public void iniciarJuego() {
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        Point center = new Point(getWidth()/2, getHeight()/2);
        float[] dist = {0.0f, 1.0f};
        Color[] colors = {new Color(30,30,60), new Color(5,5,15)};
        g2d.setPaint(new RadialGradientPaint(center, getWidth(), dist, colors));
        g2d.fillRect(0,0,getWidth(), getHeight());

        pelota.dibujar(g);
        paleta.dibujar(g);

        for (Ladrillo l : ladrillos) {
            if (!l.destruido) l.dibujar(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Puntos: " + puntaje, 10, 20);
        g.drawString("Vidas: " + vidas, getWidth() - 80, 20);
        g.drawString("Nivel: " + nivel, getWidth()/2 - 30, 20);

        if (!juegoActivo) {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Presiona ESPACIO para lanzar la pelota", getWidth()/2 - 180, getHeight()/2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (moverIzquierda) paleta.mover(-5);
        if (moverDerecha) paleta.mover(5);

        if (!juegoActivo) {
            pelota.x = paleta.x + paleta.anchura / 2 - pelota.tamaño / 2;
            pelota.y = paleta.y - pelota.tamaño - 2;
        }

        if (juegoActivo) {
            pelota.mover(getWidth(), getHeight());
            pelota.rebotarPaleta(paleta);

            for (Ladrillo l : ladrillos) {
                if (pelota.rebotarLadrillo(l)) puntaje += 10;
            }

            boolean todosDestruidos = true;
            for (Ladrillo l : ladrillos) {
                if (!l.destruido) {
                    todosDestruidos = false;
                    break;
                }
            }

            if (todosDestruidos) {
                if (nivel < 5) {
                    nivel++;
                    crearLadrillos();
                    reiniciarPelota();
                } else {
                    juegoActivo = false;
                    JOptionPane.showMessageDialog(this, "¡Ganaste todos los niveles! Puntaje final: " + puntaje);
                    nivel = 1;
                    puntaje = 0;
                    vidas = 3;
                    crearLadrillos();
                    reiniciarPelota();
                }
            }

            if (pelota.y > getHeight()) {
                vidas--;
                if (vidas > 0) {
                    reiniciarPelota();
                } else {
                    juegoActivo = false;
                    JOptionPane.showMessageDialog(this, "¡Juego terminado! Puntaje: " + puntaje);
                    nivel = 1;
                    puntaje = 0;
                    vidas = 3;
                    crearLadrillos();
                    reiniciarPelota();
                }
            }
        }
        repaint();
    }

    private void reiniciarPelota() {
        juegoActivo = false;
        pelota.dx = 0;
        pelota.dy = 0;
        pelota.x = paleta.x + paleta.anchura / 2 - pelota.tamaño / 2;
        pelota.y = paleta.y - pelota.tamaño - 2;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) moverIzquierda = true;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) moverDerecha = true;
        if (e.getKeyCode() == KeyEvent.VK_SPACE && !juegoActivo) {
            juegoActivo = true;
            pelota.lanzar();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) moverIzquierda = false;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) moverDerecha = false;
    }

    @Override public void keyTyped(KeyEvent e) {}
}
