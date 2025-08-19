package Clases;

import java.awt.*;

public class Ladrillo {
    int x, y;
    int anchura = 60, altura = 20;
    boolean destruido = false;
    private int golpesRestantes;

  
    private Color colorClaro, colorOscuro;
    public Color color;

    public Ladrillo(int x, int y, int fila, int golpes) {
        this.x = x;
        this.y = y;
        this.golpesRestantes = golpes;
        setColorPorGolpes(golpes);
    }

    private void setColorPorGolpes(int golpes) {
        switch (golpes) {
            case 1: // ladrillo naranja
                colorClaro = new Color(255, 140, 0);
                colorOscuro = new Color(200, 100, 50);
                break;
            case 2: // hormigón
                colorClaro = new Color(200, 200, 200);
                colorOscuro = new Color(150, 150, 150);
                break;
            case 3: // acero
                colorClaro = new Color(180, 180, 200);
                colorOscuro = new Color(80, 80, 100);
                break;
            default: // rojo metálico
                colorClaro = new Color(255, 80, 80);
                colorOscuro = new Color(180, 0, 0);
                break;
        }
        color = colorOscuro;
    }

    public void recibirGolpe() {
        golpesRestantes--;
        if (golpesRestantes <= 0) {
            destruido = true;
        } else {
            setColorPorGolpes(golpesRestantes);
        }
    }

    public void dibujar(Graphics g) {
        if (!destruido) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            GradientPaint grad;
            if (colorClaro.equals(new Color(255,140,0))) { // ladrillo naranja
                grad = new GradientPaint(x, y, colorClaro, x + anchura, y + altura, colorOscuro);
                g2d.setPaint(grad);
                g2d.fillRoundRect(x, y, anchura, altura, 8, 8);

                g2d.setColor(new Color(200, 100, 50, 120)); 
                int filas = 2;
                int columnas = 3;
                int altoFila = altura / filas;
                int anchoColumna = anchura / columnas;

                //ESTO LO ACTUALIZE DARLE LINEAS DESFASADAS TIPO PARED DE LADRILLOS
                for (int f = 0; f < filas; f++) {
                    int yFila = y + f * altoFila;
                    g2d.drawLine(x, yFila, x + anchura, yFila); // horizontal

                    int desfase = (f % 2 == 0) ? 0 : anchoColumna / 2; // desfase alterno
                    for (int c = 0; c < columnas; c++) {
                        int xLinea = x + desfase + c * anchoColumna;
                        if (xLinea < x + anchura)
                            g2d.drawLine(xLinea, yFila, xLinea, yFila + altoFila);
                    }
                }

            } else if (colorClaro.equals(new Color(200, 200, 200))) { 
                grad = new GradientPaint(x, y, colorClaro, x, y + altura, colorOscuro);
                g2d.setPaint(grad);
                g2d.fillRoundRect(x, y, anchura, altura, 8, 8);


                g2d.setColor(new Color(160, 160, 160, 80));
                for (int i = 0; i < anchura; i += 4) {
                    for (int j = 0; j < altura; j += 4) {
                        if (Math.random() > 0.7) g2d.fillRect(x + i, y + j, 1, 1);
                    }
                }

            } else { 
                grad = new GradientPaint(x, y, colorClaro, x + anchura, y + altura, colorOscuro);
                g2d.setPaint(grad);
                g2d.fillRoundRect(x, y, anchura, altura, 8, 8);

               
                GradientPaint brillo = new GradientPaint(x, y, new Color(255, 255, 255, 120), x + anchura/2, y + altura/2, new Color(255, 255, 255, 0));
                g2d.setPaint(brillo);
                g2d.fillRoundRect(x, y, anchura, altura, 8, 8);

                // líneas verticales ligeras para textura metálica
                g2d.setColor(new Color(255, 255, 255, 30));
                for (int i = 0; i < anchura; i += 5) {
                    g2d.drawLine(x + i, y, x + i, y + altura);
                }
            }

         
            g2d.setColor(new Color(255, 255, 255, 80));
            g2d.drawRect(x, y, anchura, altura);
            g2d.setColor(Color.BLACK);
            g2d.drawRoundRect(x, y, anchura, altura, 8, 8);
        }
    }

    // Getters y setters == LEER, ESCRIBIR
    public boolean estaDestruido() { return destruido; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getAnchura() { return anchura; }
    public int getAltura() { return altura; }
    public void setDestruido(boolean d) { destruido = d; }
}
