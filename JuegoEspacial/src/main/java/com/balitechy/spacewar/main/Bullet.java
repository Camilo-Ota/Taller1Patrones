package com.balitechy.spacewar.main;

public class Bullet {
    // Posición de la bala
    private double x, y;

    // Tamaño de la bala
    public static final int WIDTH = 11;
    public static final int HEIGHT = 21;

    // Constructor: inicializa la posición
    public Bullet(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Actualiza la posición (la bala sube)
    public void tick() {
        y -= 5;
    }

    // Obtener coordenada X
    public double getX() {
        return x;
    }

    // Obtener coordenada Y
    public double getY() {
        return y;
    }
}
