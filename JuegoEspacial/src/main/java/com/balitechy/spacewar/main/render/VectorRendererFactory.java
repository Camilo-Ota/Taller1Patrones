package com.balitechy.spacewar.main.render;

/**
 * Fábrica que crea renderizadores vectoriales.
 * Hace los renders del jugador, las balas y el fondo con formas simples.
 * 
 */
public class VectorRendererFactory implements RendererFactory {

    /**
     * Crea el renderizador del jugador (triángulo blanco).
     */
    @Override
    public PlayerRenderer createPlayerRenderer() {
        return new VectorPlayerRenderer();
    }

    /**
     * Crea el renderizador de las balas (círculos blancos).
     */
    @Override
    public BulletRenderer createBulletRenderer() {
        return new VectorBulletRenderer();
    }

    /**
     * Crea el renderizador del fondo (negro con círculo blanco).
     */
    @Override
    public BackgroundRenderer createBackgroundRenderer() {
        return new VectorBackgroundRenderer();
    }
}
