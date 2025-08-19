package Clases;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;


public class PanelJuego extends JPanel implements KeyListener, ActionListener {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Pelota pelota;
    private Paleta paleta;
    private Ladrillo[] ladrillos;
    private Timer timer;
    private boolean juegoActivo = false;
    private int puntaje = 0;
    private int vidas = 3;
    private int nivel = 1;
    private Font luckyGuyFont;
    private BufferedImage fondo;
    
    private boolean moverIzquierda = false;
    private boolean moverDerecha = false;

    public PanelJuego() {
        setFocusable(true);
        addKeyListener(this);
        setLayout(new BorderLayout());
        cargarFuente();
        
        paleta = new Paleta(350, 550);
        pelota = new Pelota(paleta.x + paleta.anchura / 2 - 7, paleta.y - 15);

        crearLadrillos();
        timer = new Timer(5, this);
        
        try{
        	fondo = ImageIO.read(new File("imagen/imagen1.png"));
        }catch (IOException e) {
            e.printStackTrace();
            fondo = null;
        }
    }
    
    private void cargarFuente() {
        try {
            luckyGuyFont = Font.createFont(Font.TRUETYPE_FONT, new FileInputStream(new File("LuckyGuy.ttf"))).deriveFont(Font.PLAIN, 16);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(luckyGuyFont);
        } catch (IOException | FontFormatException e) {
            e.printStackTrace();
            luckyGuyFont = new Font("Arial", Font.BOLD, 16);
        }
    }
    
    private void saltarNivel() {
        if (nivel < 10) {
            nivel++;
            crearLadrillos();
            reiniciarPelota();
            juegoActivo = false;
        }
    }

    private void crearLadrillos() {
        int filas, columnas = 10;
        
        switch (nivel) {
            case 1:
                filas = 4;
                ladrillos = crearLadrillosEstandar(filas, columnas, 1);
                break;
            case 2:
                filas = 5;
                ladrillos = crearLadrillosEstandar(filas, columnas, 1);
                break;
            case 3:
                filas = 4;
                ladrillos = crearLadrillosEstandar(filas, columnas, 2);
                break;
            case 4:
                filas = 3;
                ladrillos = crearLadrillosEstandar(filas, columnas, 3);
                break;
            case 5: 
                ladrillos = crearLadrillosTriangulo(10, 1);
                break;
            case 6: 
                ladrillos = crearLadrillosTriangulo(10, 2);
                break;
            case 7: 
                ladrillos = crearLadrillosForma(10, 8, new int[][]{{0, 4}, {1, 3}, {1, 5}, {2, 2}, {2, 6}, {3, 1}, {3, 7}, {4, 0}, {4, 8}, {5, 1}, {5, 7}, {6, 2}, {6, 6}, {7, 3}, {7, 5}, {8, 4}}, 1);
                break;
            case 8: 
                ladrillos = crearLadrillosForma(10, 8, new int[][]{{0,0}, {0,1}, {0,2}, {0,3}, {0,4}, {0,5}, {0,6}, {0,7}, {0,8}, {0,9}, {1,0}, {1,9}, {2,0}, {2,9}, {3,0}, {3,9}, {4,0}, {4,9}, {5,0}, {5,9}, {6,0}, {6,9}, {7,0}, {7,1}, {7,2}, {7,3}, {7,4}, {7,5}, {7,6}, {7,7}, {7,8}, {7,9}}, 2);
                break;
            case 9: 
                filas = 8;
                columnas = 10;
                ladrillos = crearLadrillosX(filas, columnas, 3);
                break;
            case 10: // Forma de 'X' con 2 golpes
                filas = 8;
                columnas = 10;
                ladrillos = crearLadrillosX(filas, columnas, 2);
                break;
            default:
                ladrillos = new Ladrillo[0];
                break;
        }
    }
    
    private Ladrillo[] crearLadrillosEstandar(int filas, int columnas, int golpes) {
        Ladrillo[] tempLadrillos = new Ladrillo[filas * columnas];
        for (int i = 0; i < tempLadrillos.length; i++) {
            int fila = i / columnas;
            int col = i % columnas;
            tempLadrillos[i] = new Ladrillo(60 + col * 70, 50 + fila * 30, fila, golpes);
        }
        return tempLadrillos;
    }
    
    private Ladrillo[] crearLadrillosTriangulo(int filas, int golpes) {
        int totalLadrillos = filas * (filas + 1) / 2;
        Ladrillo[] tempLadrillos = new Ladrillo[totalLadrillos];
        int index = 0;
        for (int fila = 0; fila < filas; fila++) {
            int ladrillosEnFila = filas - fila;
            int xOffset = (10 - ladrillosEnFila) * 35 + 60;
            for (int col = 0; col < ladrillosEnFila; col++) {
                tempLadrillos[index++] = new Ladrillo(xOffset + col * 70, 50 + fila * 30, fila, golpes);
            }
        }
        return tempLadrillos;
    }
    
    private Ladrillo[] crearLadrillosX(int filas, int columnas, int golpes) {
       java.util.List<Ladrillo> list = new java.util.ArrayList<>();
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                if (fila == col || fila + col == columnas - 1) {
						list.add(new Ladrillo(60+col*70, 50+fila*30, fila, golpes));
                } 
            }
        }
        return list.toArray(new Ladrillo[0]);
    }
    
    private Ladrillo[] crearLadrillosForma(int columnas, int filas, int[][] posiciones, int golpes) {
        Ladrillo[] tempLadrillos = new Ladrillo[columnas * filas];
        int index = 0;
        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
                boolean esLadrillo = false;
                for (int[] pos : posiciones) {
                    if (pos[0] == fila && pos[1] == col) {
                        esLadrillo = true;
                        break;
                    }
                }
                if (esLadrillo) {
                    tempLadrillos[index++] = new Ladrillo(60 + col * 70, 50 + fila * 30, fila, golpes);
                } else {
                    tempLadrillos[index++] = new Ladrillo(0, 0, fila, golpes);
                    tempLadrillos[index - 1].destruido = true;
                }
            }
        }
        return tempLadrillos;
    }


    public void iniciarJuego() {
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
     // DIBUJAR IMAGEN DE FONDO
        if (fondo != null) {
            g2d.drawImage(fondo, 0, 0, getWidth(), getHeight(), null);
        } else {
            // fallbak Sini carga laimagen
            g2d.setColor(new Color(30, 30, 60));
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }


        pelota.dibujar(g);
        paleta.dibujar(g);

        for (Ladrillo l : ladrillos) {
            if (!l.destruido) l.dibujar(g);
        }

        g.setColor(Color.WHITE);
        if (luckyGuyFont != null) {
            g.setFont(luckyGuyFont.deriveFont(Font.BOLD, 20));
        } else {
            g.setFont(new Font("Arial", Font.BOLD, 20));
        }
        g.drawString("Puntos: " + puntaje, 10, 20);
        g.drawString("Vidas: " + vidas, getWidth() - 100, 20);
        g.drawString("Nivel: " + nivel, getWidth() / 2 - 30, 20);

        if (!juegoActivo) {
            if (luckyGuyFont != null) {
                g.setFont(luckyGuyFont.deriveFont(Font.BOLD, 24));
            } else {
                g.setFont(new Font("Arial", Font.BOLD, 24));
            }
            g.drawString("Presiona ESPACIO para lanzar la pelota", getWidth() / 2 - 200, getHeight() / 2);
            g.drawString("Presiona 'S' para saltar de nivel", getWidth() / 2 - 150, getHeight() / 2 + 30);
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
                if (pelota.rebotarLadrillo(l)) {
                    l.recibirGolpe();
                    if(l.destruido) puntaje += 10;
                }
            }

            boolean todosDestruidos = true;
            for (Ladrillo l : ladrillos) {
                if (!l.destruido) {
                    todosDestruidos = false;
                    break;
                }
            }

            if (todosDestruidos) {
                if (nivel < 10) {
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
        if (e.getKeyCode() == KeyEvent.VK_S && !juegoActivo) {
            saltarNivel();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) moverIzquierda = false;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) moverDerecha = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
