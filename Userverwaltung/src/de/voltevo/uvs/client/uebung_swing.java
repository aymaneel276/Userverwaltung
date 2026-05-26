package de.voltevo.uvs.client;

import javax.swing.*;

public class uebung_swing {
	public static void main(String[] args) {
		/**
		 * Erstellung eines Fensters (JFrame) mit einem Titel
		 */
		JFrame frame = new JFrame("Fenster");
		/**
		 * Erstellung eines Buttons mit Beschriftung
		 */
		JButton button = new JButton("Klicken");
		/**
		 * Hinzufügen des Buttons zum Fenster
		 */
		frame.add(button);
		/**
		 * Festlegen der Fenstergröße (Breite x Höhe in Pixel)
		 */
		frame.setSize(300, 200);
		/**
		 * Festlegen der Buttongröße (Breite x Höhe in Pixel)
		 */
		button.setSize(100, 50);
		/**
		 * Beendet das Programm, wenn das Fenster geschlossen wird
		 */
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		/**
		 * Macht das Fenster sichtbar
		 */
		frame.setVisible(true);

	}

}
