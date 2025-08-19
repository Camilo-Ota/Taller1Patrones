package com.balitechy.spacewar.main.render;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import com.balitechy.spacewar.main.SpritesImageLoader;

/**
 * Renderizador de balas con sprite.
 * Dibuja la imagen de la bala en la posición indicada.
 */
public class SpriteBulletRenderer implements BulletRenderer {

    private BufferedImage bulletImage;

    public SpriteBulletRenderer() {
        SpritesImageLoader loader = new SpritesImageLoader("/bullet.png");
        try {
            loader.loadImage();
            // Ajusta el tamaño según tu sprite de bala
            bulletImage = loader.getImage(0, 0, 11, 21);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void render(Graphics g, double x, double y) {
        if (bulletImage != null) {
            g.drawImage(bulletImage, (int) x, (int) y, null);
        }
    }
}
