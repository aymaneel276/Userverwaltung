package de.voltevo.uvs.client.controller;

import javax.swing.*;
import java.awt.*;

public class EditUserView extends JFrame {

    private JTextField usernameField;
    private JTextField vornameField;
    private JTextField nameField;
    private JTextField passwordField;

    private JButton saveButton;

    public EditUserView(JFrame parent) {

        setTitle("User bearbeiten");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5,2,10,10));

        panel.add(new JLabel("Username"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Vorname"));
        vornameField = new JTextField();
        panel.add(vornameField);

        panel.add(new JLabel("Name"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Passwort"));
        passwordField = new JTextField();
        panel.add(passwordField);

        saveButton = new JButton("Speichern");

        panel.add(saveButton);

        add(panel);
    }

    public void setData(String username, String vorname, String name, String password) {
        usernameField.setText(username);
        vornameField.setText(vorname);
        nameField.setText(name);
        passwordField.setText(password);
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public String getUsername() {
        return usernameField.getText();
    }

    public String getVorname() {
        return vornameField.getText();
    }

    public String getName() {
        return nameField.getText();
    }

    public String getPassword() {
        return passwordField.getText();
    }
}