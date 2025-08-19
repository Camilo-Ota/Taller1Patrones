package com.balitechy.spacewar.main;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class BackgroundRenderer {

    // Renderiza el fondo del juego
    public void render(Graphics g, Canvas c) throws IOException {
        BufferedImage background = null;
        SpritesImageLoader bg;

        // Cargar imagen del fondo
        bg = new SpritesImageLoader("/bg.png");
        bg.loadImage();

        // Obtener y dibujar fondo ajustado al canvas
        background = bg.getImage(0, 0, 640, 480);
        g.drawImage(background, 0, 0, c.getWidth(), c.getHeight(), c);
    }
}
