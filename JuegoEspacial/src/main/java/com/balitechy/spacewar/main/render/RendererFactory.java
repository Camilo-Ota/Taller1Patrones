package com.balitechy.spacewar.main.render;

/**
 * Interfaz que crea los renderizadores del juego.
 * Se encarga de hacer los renders para el jugador, las balas y el fondo.
 * 
 */
public interface RendererFactory {

    /**
     * Crea el renderizador del jugador.
     */
    PlayerRenderer createPlayerRenderer();

    /**
     * Crea el renderizador de las balas.
     */
    BulletRenderer createBulletRenderer();

    /**
     * Crea el renderizador del fondo.
     */
    BackgroundRenderer createBackgroundRenderer();
}
