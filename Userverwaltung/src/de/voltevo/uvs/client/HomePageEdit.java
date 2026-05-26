package de.voltevo.uvs.client;

import javax.swing.*;

public class HomePageEdit extends JPanel {

    private JTextField username;
    private JPasswordField password;
    private JTextField geburtsDatum;
    private JTextField vorname;
    private JTextField nachname;
    private JButton saveButton;

    public HomePageEdit() {
        setLayout(null);

        username = new JTextField();
        username.setBounds(150, 50, 200, 30);
        add(username);

        password = new JPasswordField();
        password.setBounds(150, 100, 200, 30);
        add(password);

        geburtsDatum = new JTextField();
        geburtsDatum.setBounds(150, 150, 200, 30);
        add(geburtsDatum);

        vorname = new JTextField();
        vorname.setBounds(150, 200, 200, 30);
        add(vorname);

        nachname = new JTextField();
        nachname.setBounds(150, 250, 200, 30);
        add(nachname);

        saveButton = new JButton("Speichern");
        saveButton.setBounds(380, 420, 90, 30);
        add(saveButton);
    }

    public String getUsername() { return username.getText(); }
    public char[] getPasswordField() { return password.getPassword(); }
    public String getGeburtsDatum() { return geburtsDatum.getText(); }
    public String getFirstnameField() { return vorname.getText(); }
    public String getLastnameField() { return nachname.getText(); }
}

