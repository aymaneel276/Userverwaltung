package de.voltevo.uvs.client.controller;

import de.voltevo.uvs.client.LoginView;
import de.voltevo.uvs.client.RegisterView;
import de.voltevo.uvs.controller.UserController;
import de.voltevo.uvs.controller.UserLoginController;
import de.voltevo.uvs.model.Login;
import de.voltevo.uvs.model.User;

public class RegisterController {

    private UserController userController;
    private UserLoginController userLoginController;
    private LoginView view;

    public RegisterController(LoginView view) {
        this.view = view;
        this.userController = new UserController();
        this.userLoginController = new UserLoginController();
        initController();
    }

    private void initController() {
        view.redirectToRegisterViewAction(e -> handleRegister());
    }

    private void handleRegister() {
        RegisterView registerView = new RegisterView(view);

        registerView.setRegisterAction(e -> {
            String username = registerView.getUsername();
            String name = registerView.getName();
            String vorname = registerView.getVorname();
            String password1 = registerView.getPassword1();
            String password2 = registerView.getPassword2();

            if (username.isEmpty() || name.isEmpty() || vorname.isEmpty() ||
                password1.isEmpty() || password2.isEmpty()) {
                registerView.showErros("Alle Felder sind Pflicht!");
                return;
            }

            if (!password1.equals(password2)) {
                registerView.showErros("Passwörter nicht identisch!");
                return;
            }

            User user = new User(username, name, vorname);
            if (!userController.createNewUser(user)) {
                registerView.showErros(username + " konnte nicht gespeichert werden!");
                return;
            }

            Login login = new Login(username, password1);
            if (!userLoginController.createNewUserLoginData(login)) {
                registerView.showErros("Login Daten konnten nicht gespeichert werden!");
                return;
            }

            view.showSuccess("User erfolgreich gespeichert!");
            registerView.setVisible(false);
        });

        registerView.setVisible(true);
    }
}
