package com.balitechy.spacewar.main.render;

/**
 * Fbrica que crea renderizadores con sprites.
 * Hace los renders del jugador, las balas y el fondo usando imágenes. * 
 */
public class SpriteRendererFactory implements RendererFactory {

    /**
     * Crea el renderizador del jugador con sprite.
     */
    @Override
    public PlayerRenderer createPlayerRenderer() {
        return new SpritePlayerRenderer();
    }

    /**
     * Crea el renderizador de las balas con sprite.
     */
    @Override
    public BulletRenderer createBulletRenderer() {
        return new SpriteBulletRenderer();
    }

    /**
     * Crea el renderizador del fondo con sprite.
     */
    @Override
    public BackgroundRenderer createBackgroundRenderer() {
        return new SpriteBackgroundRenderer();
    }
}
