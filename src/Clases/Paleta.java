package Clases;

import java.awt.*;

public class Paleta {
    int x, y;
    int anchura = 100, altura = 15;

    public Paleta(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Mover con teclado
 // mover horizontalmente la paleta
    public void mover(int dx) {
        x += dx;

        // Evitar que la paleta se salga del panel
        if (x < 0) x = 0;
        if (x > 800 - anchura) x = 800 - anchura; // 800 es el ancho del panel
    }

    // Reiniciar paleta
    public void reiniciar(int ancho_panel, int alto_panel) {
        x = ancho_panel / 2 - anchura / 2;
        y = alto_panel - 50; 
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, anchura, altura);
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, anchura, altura);
    }
    
}
