package com.balitechy.spacewar.main;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// Maneja las entradas del teclado y las envía al juego
public class InputHandler extends KeyAdapter {
	private Game game;

	// Recibe la instancia del juego
	public InputHandler(Game game) {
		this.game = game;
	}

	// Cuando se presiona una tecla
	@Override
	public void keyPressed(KeyEvent e) {
		game.keyPressed(e);
	}

	// Cuando se suelta una tecla
	@Override
	public void keyReleased(KeyEvent e) {
		game.keyReleased(e);
	}
}
