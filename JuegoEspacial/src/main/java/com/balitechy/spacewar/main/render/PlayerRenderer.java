package com.balitechy.spacewar.main.render;

import java.awt.Graphics;

/**
 * Interfaz para dibujar al jugador en el juego.
 * Las clases que la usen dirán cómo se ve el jugador.
 */
public interface PlayerRenderer {

    /**
     * Dibuja al jugador en la pantalla.
     *
     * @param g Sirve para dibujar.
     * @param x Posición X del jugador.
     * @param y Posición Y del jugador.
     */
    void render(Graphics g, double x, double y);
}
