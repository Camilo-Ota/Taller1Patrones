package com.balitechy.spacewar.main.render;

import com.balitechy.spacewar.main.Player;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Clase que dibuja la nave del jugador.
 * La muestra como un triángulo MAGENTA.
 *
} */
public class ColorfulVectorPlayerRenderer implements PlayerRenderer {

    /**
     * Dibuja la nave del jugador en la posición indicada como un triángulo rojo.
     *
     * @param g Sirve para dibujar.
     * @param x Posición X de la nave.
     * @param y Posición Y de la nave.
     */
    @Override
    public void render(Graphics g, double x, double y) {
        // Poner color rojo
        g.setColor(Color.MAGENTA);

        // Puntos del triángulo que será la nave
        int[] xPoints = {(int) x, (int) (x + Player.WIDTH / 2), (int) (x + Player.WIDTH)};
        int[] yPoints = {(int) y, (int) (y - Player.HEIGHT), (int) y};

        // Dibujar la nave como triángulo
        g.fillPolygon(xPoints, yPoints, 3);
    }
}
