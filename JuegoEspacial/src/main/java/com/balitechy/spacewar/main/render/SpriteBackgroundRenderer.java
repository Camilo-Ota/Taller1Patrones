package com.balitechy.spacewar.main.render;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import com.balitechy.spacewar.main.SpritesImageLoader;

/**
 * Renderizador de fondo que usa una imagen.
 * Carga una imagen desde los recursos y la dibuja en la pantalla. *
 */
public class SpriteBackgroundRenderer implements BackgroundRenderer {
    // Imagen que será el fondo
    private BufferedImage image;

    /**
     * Constructor: carga la imagen de fondo desde "/bg.png".
     */
    public SpriteBackgroundRenderer() {
        SpritesImageLoader loader = new SpritesImageLoader("/bg.png");
        try {
            loader.loadImage();
            image = loader.getImage(0, 0, 640, 480);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Dibuja el fondo en el lienzo con la imagen cargada.
     */
    @Override
    public void render(Graphics g, Canvas c) {
        g.drawImage(image, 0, 0, c.getWidth(), c.getHeight(), c);
    }
}
