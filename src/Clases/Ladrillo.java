package Clases;

import java.awt.*;

public class Ladrillo {
    int x, y;
    int anchura = 60, altura = 20;
    boolean destruido = false;

    public Ladrillo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, anchura, altura);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, anchura, altura);
    }
}
