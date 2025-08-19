package com.balitechy.spacewar.main.render;

import com.balitechy.spacewar.main.Bullet;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Clase que dibuja las balas.
 * Las pinta en naranja con forma de óvalo.
 *
 */
public class ColorfulVectorBulletRenderer implements BulletRenderer {

    /**
     * Dibuja una bala azul en la posición indicada.
     *
     * @param g Sirve para dibujar.
     * @param x Posición X de la bala.
     * @param y Posición Y de la bala.
     */
    @Override
    public void render(Graphics g, double x, double y) {
        // Poner color azul
        g.setColor(Color.ORANGE);
        // Dibujar la bala como un óvalo en (x, y)
        g.fillOval((int) x, (int) y, Bullet.WIDTH, Bullet.HEIGHT);
    }
}
