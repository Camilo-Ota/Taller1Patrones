package com.balitechy.spacewar.main.render;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;

/**
 * Renderizador de fondo simple con vectores.
 * Pinta el fondo negro y un círculo blanco arriba a la izquierda.
 * 
 */
public class VectorBackgroundRenderer implements BackgroundRenderer {

    /**
     * Dibuja el fondo y el círculo.
     */
    @Override
    public void render(Graphics g, Canvas c) {
        // Fondo negro
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, c.getWidth(), c.getHeight());

        // Círculo blanco arriba a la izquierda
        g.setColor(Color.WHITE);
        g.drawOval(10, 10, 200, 200);
    }
}
