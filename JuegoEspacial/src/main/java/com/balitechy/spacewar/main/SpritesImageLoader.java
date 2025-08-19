package com.balitechy.spacewar.main;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

// Carga y maneja imágenes del juego
public class SpritesImageLoader {
	private String path;        // Ruta de la imagen
	private BufferedImage image; // Imagen cargada

	// Inicializa con la ruta de la imagen
	public SpritesImageLoader(String path) {
		this.path = path;
	}

	// Carga la imagen desde el archivo
	public BufferedImage loadImage() throws IOException {
		image = ImageIO.read(getClass().getResource(path));
		return image;
	}

	// Devuelve una subimagen de la imagen cargada
	public BufferedImage getImage(int top, int left, int width, int height) {
		return image.getSubimage(top, left, width, height);
	}
}
