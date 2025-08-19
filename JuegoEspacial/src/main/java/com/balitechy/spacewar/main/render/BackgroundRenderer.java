package com.balitechy.spacewar.main.render;

import java.awt.Canvas;
import java.awt.Graphics;

/**
 * Interfaz que establece el método encargado de dibujar el fondo del juego.
 * Es implementada por las clases que ofrecen diferentes maneras de mostrar
 * el fondo en pantalla.
 *
 */
public interface BackgroundRenderer {

    /**
     * Método para pintar el fondo sobre el lienzo del juego.
     * Cada clase que implemente esta interfaz deberá definir la forma en que
     * se representará el fondo con su propio estilo.
     *
     * @param g Objeto `Graphics` usado para realizar los trazos en el lienzo.
     * @param c Objeto `Canvas` que define la superficie donde se dibuja el fondo.
     */
    void render(Graphics g, Canvas c);
}
