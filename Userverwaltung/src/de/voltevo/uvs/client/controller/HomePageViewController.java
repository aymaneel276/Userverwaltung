package de.voltevo.uvs.client.controller;

import de.voltevo.uvs.client.HomePageEdit;
import de.voltevo.uvs.client.HomePageView;
import de.voltevo.uvs.controller.UserController;
import de.voltevo.uvs.controller.UserLoginController;
import de.voltevo.uvs.model.User;

public class HomePageViewController {

    private HomePageView view;
    private HomePageEdit edit;
    private User currentUser;
    private UserController userController;
    private UserLoginController userLoginController;

    public HomePageViewController(HomePageView view, HomePageEdit edit, User user) {
        this.view = view;
        this.edit = edit;
        this.currentUser = user;
        this.userController = new UserController();
        this.userLoginController = new UserLoginController();
        initController();
    }

    private void initController() {
        view.setDeleteAction(e -> handleDelete());
        view.setEditAction(e -> handleEdit());
    }

    private void handleDelete() {
        if (currentUser == null) {
            view.showErrors("User nicht vorhanden!");
            return;
        }
        userLoginController.deleteUserLoginByUsername(currentUser.getUsername());
        userController.deleteUserByUsername(currentUser.getUsername());
        view.showSuccess("User wurde gelöscht!");
    }

    private void handleEdit() {
        if (currentUser == null) {
            view.showErrors("User kann keine Daten anzeigen!");
            return;
        }

        currentUser.setUsername(edit.getUsername());        
        currentUser.setVorname(edit.getFirstnameField());
        currentUser.setName(edit.getLastnameField());

        userController.updateUser(currentUser);
        view.showSuccess("Benutzer wurde neu gespeichert!");
    }
}
