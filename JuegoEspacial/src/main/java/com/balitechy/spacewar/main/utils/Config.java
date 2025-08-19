package com.balitechy.spacewar.main.utils;

import com.balitechy.spacewar.main.render.RendererFactory;
import com.balitechy.spacewar.main.render.SpriteRendererFactory;
import com.balitechy.spacewar.main.render.VectorRendererFactory;
import com.balitechy.spacewar.main.render.ColorfulVectorRendererFactory;

/**
 * Clase para configurar el estilo del renderizado del juego.
 * Devuelve la fábrica de renders según el estilo elegido.
 */
public class Config {

    /**
     * Devuelve la fábrica de renderizadores según el estilo dado.
     *
     * @param style Puede ser "sprite", "vector" o "colorful-vector".
     * @return La fábrica correspondiente.
     * @throws IllegalArgumentException Si el estilo no existe.
     */
    public static RendererFactory getRendererFactory(String style) {
        switch (style) {
            case "sprite":
                return new SpriteRendererFactory();
            case "vector":
                return new VectorRendererFactory();
            case "colorful-vector":
                return new ColorfulVectorRendererFactory();
            default:
                throw new IllegalArgumentException("Estilo no válido: " + style);
        }
    }
}
