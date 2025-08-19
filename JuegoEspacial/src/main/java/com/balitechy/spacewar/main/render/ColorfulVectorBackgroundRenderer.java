package com.balitechy.spacewar.main.render;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;

/**
 * Clase que dibuja el fondo con colores.
 * Pinta un fondo gris oscuro y un círculo amarillo arriba a la izquierda.
 *
 */
public class ColorfulVectorBackgroundRenderer implements BackgroundRenderer {

    /**
     * Dibuja el fondo del juego con gris oscuro y un círculo amarillo.
     *
     * @param g Sirve para dibujar.
     * @param c El lienzo donde se pinta.
     */
    @Override
    public void render(Graphics g, Canvas c) {
        // Pintar el fondo de gris oscuro
        g.setColor(new Color(30, 30, 30));
        g.fillRect(0, 0, c.getWidth(), c.getHeight());

        // Dibujar un círculo amarillo sin relleno arriba a la izquierda
        g.setColor(Color.YELLOW);
        g.drawOval(10, 10, 200, 200);
    }
}
