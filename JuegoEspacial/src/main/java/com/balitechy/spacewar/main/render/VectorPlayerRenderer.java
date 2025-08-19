package com.balitechy.spacewar.main.render;

import com.balitechy.spacewar.main.Player;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Renderizador del jugador con vectores.
 * Lo dibuja como un triángulo blanco.
 * 
 */
public class VectorPlayerRenderer implements PlayerRenderer {

    /**
     * Dibuja al jugador en la posición indicada.
     */
    @Override
    public void render(Graphics g, double x, double y) {
        // Color blanco
        g.setColor(Color.WHITE);

        // Puntos del triángulo (la nave)
        int[] xPoints = {(int) x, (int) (x + Player.WIDTH / 2), (int) (x + Player.WIDTH)};
        int[] yPoints = {(int) y, (int) (y - Player.HEIGHT), (int) y};

        // Dibujar la nave
        g.fillPolygon(xPoints, yPoints, 3);
    }
}
