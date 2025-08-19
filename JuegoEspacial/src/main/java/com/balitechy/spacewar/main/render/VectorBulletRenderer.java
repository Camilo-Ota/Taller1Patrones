package com.balitechy.spacewar.main.render;

import com.balitechy.spacewar.main.Bullet;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Renderizador de balas con vectores.
 * Las dibuja como círculos blancos.
 * 
 */
public class VectorBulletRenderer implements BulletRenderer {

    /**
     * Dibuja una bala en la posición dada.
     */
    @Override
    public void render(Graphics g, double x, double y) {
        // Color blanco
        g.setColor(Color.WHITE);
        // Dibuja la bala como círculo
        g.fillOval((int) x, (int) y, Bullet.WIDTH, Bullet.HEIGHT);
    }
}
