package com.balitechy.spacewar.main.render;

import java.awt.Graphics;

/**
 * Interfaz que define cómo se dibujan las balas del juego.
 * Las clases que la usen dirán de qué forma se ven las balas.
 *
 */
public interface BulletRenderer {

    /**
     * Dibuja una bala en la pantalla del juego.
     * Cada clase decide cómo mostrar la bala.
     *
     * @param g Sirve para dibujar.
     * @param x Posición horizontal de la bala.
     * @param y Posición vertical de la bala.
     */
    void render(Graphics g, double x, double y);
}
