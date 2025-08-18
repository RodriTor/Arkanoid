package Clases;

import java.awt.*;

public class Ladrillo {
    int x, y;
    int anchura = 60, altura = 20;
    boolean destruido = false;
    Color color;

    public Ladrillo(int x, int y, int fila) {
        this.x = x;
        this.y = y;
        switch (fila) {
            case 0: color = Color.RED; break;
            case 1: color = Color.ORANGE; break;
            case 2: color = Color.YELLOW; break;
            case 3: color = Color.GREEN; break;
            case 4: color = Color.BLUE; break;
            case 5: color = new Color(148, 0, 211); break;
            default: color = Color.GRAY; break;
        }
    }

    public void dibujar(Graphics g) {
        if (!destruido) {
            Graphics2D g2d = (Graphics2D) g;
            Color colorClaro = color.brighter();
            GradientPaint grad = new GradientPaint(x, y, colorClaro, x + anchura, y + altura, color);
            g2d.setPaint(grad);
            g2d.fillRect(x, y, anchura, altura);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, y, anchura, altura);
        }
    }
}
