package Clases;

import java.awt.*;

public class Pelota {
    int x, y, dx = 0, dy = 0;
    int tamaño = 15;

    public Pelota(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover(int ancho_panel, int alto_panel) {
        x += dx;
        y += dy;

        if (x < 0 || x > ancho_panel - tamaño) dx = -dx;
        if (y < 0) dy = -dy;
    }

    public void dibujar(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        GradientPaint grad = new GradientPaint(x, y, Color.WHITE, x + tamaño, y + tamaño, Color.LIGHT_GRAY);
        g2d.setPaint(grad);
        g2d.fillOval(x, y, tamaño, tamaño);
        g2d.setColor(Color.BLACK);
        g2d.drawOval(x, y, tamaño, tamaño);
    }

    public void rebotarPaleta(Paleta p) {
        if (y + tamaño >= p.y && x + tamaño >= p.x && x <= p.x + p.anchura) {
            dy = -Math.abs(dy);
            double puntoColision = ((x + tamaño / 2.0) - p.x) / p.anchura;
            dx = (int) ((puntoColision - 0.5) * 6);
        }
    }

    public boolean rebotarLadrillo(Ladrillo l) {
        if (!l.destruido && x + tamaño >= l.x && x <= l.x + l.anchura && y + tamaño >= l.y && y <= l.y + l.altura) {
 
            int centroX = x + tamaño / 2;
            int centroY = y + tamaño / 2;

            if (centroY > l.y && centroY < l.y + l.altura) {
    
                dx = -dx;
            } else {
  
                dy = -dy;
            }

            return true;
        }
        return false;
    }

    public void detener() {
        dx = 0;
        dy = 0;
    }

    public void lanzar() {
        dx = (Math.random() > 0.5) ? 5 : -5;
        dy = -5;
    }
}
