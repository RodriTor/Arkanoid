package Clases;

import java.awt.*;

public class Pelota {
    int x, y, dx = 2, dy = -2;
    int tamaño = 15;

    public Pelota(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover(int ancho_panel, int alto_panel) {
        x += dx;
        y += dy;

        if (x < 0 || x > ancho_panel - tamaño) dx = -dx;
        if (y < 0 || y > alto_panel - tamaño) dy = -dy;
    }

// aqui cambie a graphics2d para que la pelota se mas redonda y sin bordes pixeliados 
    public void dibujar(Graphics g) {
    	Graphics2D g2d = (Graphics2D) g;
    	g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    	
        g2d.setColor(Color.WHITE);
        g2d.fillOval(x, y, tamaño, tamaño);
    }

    public void rebotarPaleta(Paleta p) {
        if (y + tamaño >= p.y && x + tamaño >= p.x && x <= p.x + p.anchura) {
            dy = -dy;
        }
    }

    public void rebotarLadrillo(Ladrillo l) {
        if (x + tamaño >= l.x && x <= l.x + l.anchura && y + tamaño >= l.y && y <= l.y + l.altura) {
            dy = -dy;
            l.destruido = true;
        }
    }
}

