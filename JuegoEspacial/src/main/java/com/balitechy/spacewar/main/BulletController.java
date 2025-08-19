package com.balitechy.spacewar.main;

import java.awt.Graphics;
import java.util.LinkedList;
import com.balitechy.spacewar.main.render.BulletRenderer;

public class BulletController {
    // Lista de balas en el juego
    private LinkedList<Bullet> bullets = new LinkedList<>();

    // Actualiza balas y elimina las que salen de la pantalla
    public void tick() {
        bullets.removeIf(bullet -> bullet.getY() < 0);
        bullets.forEach(Bullet::tick);
    }

    // Dibuja las balas en pantalla
    public void render(Graphics g, BulletRenderer bulletRenderer) {
        bullets.forEach(bullet -> bulletRenderer.render(g, bullet.getX(), bullet.getY()));
    }

    // Añadir nueva bala
    public void addBullet(Bullet bullet) {
        bullets.add(bullet);
    }
}
