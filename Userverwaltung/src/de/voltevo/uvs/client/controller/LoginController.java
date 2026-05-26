package de.voltevo.uvs.client.controller;

import de.voltevo.uvs.client.HomePageEdit;
import de.voltevo.uvs.client.HomePageView;
import de.voltevo.uvs.client.LoginView;
import de.voltevo.uvs.controller.UserLoginController;
import de.voltevo.uvs.model.Login;
import de.voltevo.uvs.model.User;

public class LoginController {

	private LoginView view;
	private UserLoginController loginController;

	public LoginController(LoginView view) {
		this.view = view;
		this.loginController = new UserLoginController();
		initController();
	}

	private void initController() {
		view.setLoginAction(e -> handleLogin());
	}

	private void handleLogin() {
        String username = view.getUsernameField();
        String passwort = view.getPasswordField();

        if (username.isEmpty() || passwort.isEmpty()) {
            view.showErrors("Alle Felder Pflicht!");
            return;
        }

        Login login = loginController.selectUserloginByUsername(username);

        if (login == null) {
            view.showErrors("User wurde nicht gefunden");
            return;
        }

        if (!passwort.equals(login.getPassword())) {
            view.showErrors("Falsches Passwort oder Benutzername");
            return;
        }

        view.dispose();

        User user  = login.getUser();

        HomePageView hpView = new HomePageView(view);
        hpView.setUserData(login.getUsername(), user.getName(), user.getVorname());

        HomePageEdit edit = hpView.getInnerPanel();
        new HomePageViewController(hpView, edit, user);

        hpView.setVisible(true);
    }
}