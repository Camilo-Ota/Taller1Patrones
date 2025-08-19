package com.balitechy.spacewar.main.render;

/**
 * Fábrica que crea los renderizadores con estilo vectorial y colorido.
 * Se encarga de hacer los renders para el jugador, las balas y el fondo.
 */
public class ColorfulVectorRendererFactory implements RendererFactory {

    /**
     * Crea el render del jugador (triángulo naranja).
     */
    @Override
    public PlayerRenderer createPlayerRenderer() {
        return new ColorfulVectorPlayerRenderer();
    }

    /**
     * Crea el render de las balas (óvalos aguamarina).
     */
    @Override
    public BulletRenderer createBulletRenderer() {
        return new ColorfulVectorBulletRenderer();
    }

    /**
     * Crea el render del fondo (gris oscuro con círculo amarillo).
     */
    @Override
    public BackgroundRenderer createBackgroundRenderer() {
        return new ColorfulVectorBackgroundRenderer();
    }
}
