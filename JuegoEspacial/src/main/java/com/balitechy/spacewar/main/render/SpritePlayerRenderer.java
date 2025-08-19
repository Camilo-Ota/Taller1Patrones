package com.balitechy.spacewar.main.render;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.balitechy.spacewar.main.Player;
import com.balitechy.spacewar.main.SpritesImageLoader;

/**
 * Renderizador del jugador con un sprite.
 * Carga la imagen del jugador y la dibuja en pantalla.
 */
public class SpritePlayerRenderer implements PlayerRenderer {
    // Imagen del jugador
    private BufferedImage image;

    /**
     * Constructor: carga el sprite del jugador desde "/sprites.png".
     */
    public SpritePlayerRenderer() {
        SpritesImageLoader loader = new SpritesImageLoader("/sprites.png");
        try {
            loader.loadImage();
            image = loader.getImage(219, 304, Player.WIDTH, Player.HEIGHT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Dibuja al jugador en la posición indicada.
     */
    @Override
    public void render(Graphics g, double x, double y) {
        g.drawImage(image, (int) x, (int) y, null);
    }
}
