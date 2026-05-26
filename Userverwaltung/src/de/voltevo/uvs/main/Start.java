package de.voltevo.uvs.main;

import javax.swing.SwingUtilities;
import de.voltevo.uvs.client.LoginView;
import de.voltevo.uvs.client.controller.LoginController;
import de.voltevo.uvs.client.controller.RegisterController;

public class Start {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			LoginView view = new LoginView();
			new RegisterController(view);
			new LoginController(view);
			view.setVisible(true);
		});
	}
}
