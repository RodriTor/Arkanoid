package Clases;

import java.awt.*;

public class Paleta {
    int x, y;
    int anchura = 100, altura = 15;
    int dx = 0;

    public Paleta(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover(int dx) {
        x += dx;
        if (x < 0) x = 0;
        if (x > 800 - anchura) x = 800 - anchura;
    }

    public void dibujar(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        GradientPaint grad = new GradientPaint(x, y, new Color(100, 100, 100), x, y + altura, new Color(160, 160, 160));
        g2d.setPaint(grad);
        g2d.fillRoundRect(x, y, anchura, altura, 10, 10);
        g2d.setColor(new Color(255,220,0,180));
        int rayas = 4;
        for(int i = 0; i < rayas; i++) {
        	 int startX = x + i * (anchura / rayas);
             int startY = y;
             int endX = x + (i + 1) * (anchura / rayas);
             int endY = y + altura;
             g2d.drawLine(startX, startY, endX, endY);
        }
        g2d.setColor(Color.BLACK);
        g2d.drawRoundRect(x, y, anchura, altura, 10, 10);
    }
}
