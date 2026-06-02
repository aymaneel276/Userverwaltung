package de.voltevo.uvs.client.controller;

import javax.swing.JOptionPane;

import de.voltevo.uvs.client.HomePageView;
import de.voltevo.uvs.client.LoginView;
import de.voltevo.uvs.controller.UserController;
import de.voltevo.uvs.controller.UserLoginController;
import de.voltevo.uvs.model.Login;
import de.voltevo.uvs.model.User;

public class HomePageViewController {

	private HomePageView view;
	private LoginView loginView;
	private User currentUser;
	private Login currentLogin;

	private UserController userController;
	private UserLoginController userLoginController;

	public HomePageViewController(HomePageView view, User user, Login login, LoginView loginView) {
		this.view = view;
		this.currentUser = user;
		this.currentLogin = login;
		this.loginView = loginView;

		this.userController = new UserController();
		this.userLoginController = new UserLoginController();

		initController();
	}

	private void initController() {

		view.setDeleteAction(e -> handleDelete());
		view.setEditAction(e -> handleEdit());
	}

	private void handleDelete() {
		int abfrage = JOptionPane.showConfirmDialog(null, "Wollen Sie den Benutzer löschen?", "Bestätigung",JOptionPane.YES_NO_OPTION);

		if (abfrage == JOptionPane.YES_OPTION) {
			userLoginController.deleteUserLoginByUsername(currentUser.getUsername());
			userController.deleteUserByUsername(currentUser.getUsername());

			view.dispose();

			new LoginController(loginView);
			loginView.setVisible(true);
		}
	}

	private void handleEdit() {

		EditUserView editView = new EditUserView(view);

		Login login = userLoginController.selectUserloginByUsername(currentUser.getUsername());

		editView.setData(currentUser.getUsername(), currentUser.getVorname(), currentUser.getName(),
				login.getPassword());

		editView.setVisible(true);

		editView.getSaveButton().addActionListener(e -> {

			currentUser.setUsername(editView.getUsername());
			currentUser.setVorname(editView.getVorname());
			currentUser.setName(editView.getName());

			login.setPassword(editView.getPassword());

			userController.updateUser(currentUser);

			userLoginController.updateUserPassword(login);

			JOptionPane.showMessageDialog(null, "User wurde gespeichert!");

			editView.dispose();
		});
	}
}
