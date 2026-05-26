package de.voltevo.uvs.client;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegisterView extends JFrame {

	private JTextField vornameField;
	private JTextField nameField;
	private JTextField usernameField;
	private JPasswordField password1Field;
	private JPasswordField password2Field;
	private JButton registerButton;

	private JLabel messageLable = new JLabel("");
	private Border errorBorder = BorderFactory.createLineBorder(Color.RED, 2);

	public RegisterView(JFrame parent) {
		setTitle("Registrieren");
		setSize(500, 500);
		setLocationRelativeTo(parent);
		initComponents();
	}

	private void initComponents() {
		JPanel panel = new JPanel();
		panel.setLayout(new GridBagLayout());
		panel.setBackground(Color.WHITE);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);

		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Vorname: "), gbc);
		gbc.gridx = 1;
		vornameField = new JTextField(15);
		panel.add(vornameField, gbc);

		vornameField.getBorder();

		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Nachname: "), gbc);
		gbc.gridx = 1;
		nameField = new JTextField(15);
		panel.add(nameField, gbc);

		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(new JLabel("Benutzername: "), gbc);
		gbc.gridx = 1;
		usernameField = new JTextField(15);
		panel.add(usernameField, gbc);

		gbc.gridx = 0;
		gbc.gridy = 3;
		panel.add(new JLabel("Passwort: "), gbc);
		gbc.gridx = 1;
		password1Field = new JPasswordField(10);
		panel.add(password1Field, gbc);

		gbc.gridx = 0;
		gbc.gridy = 4;
		panel.add(new JLabel("Passwort: "), gbc);
		gbc.gridx = 1;
		password2Field = new JPasswordField(10);
		panel.add(password2Field, gbc);

		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(Color.WHITE);
		registerButton = new JButton("Registrieren");
		messageLable.setForeground(Color.RED);

		buttonPanel.add(messageLable);
		buttonPanel.add(registerButton);
		gbc.gridx = 1;
		gbc.gridy = 5;
		panel.add(buttonPanel, gbc);

		add(panel);

	}

	public String getVorname() {
		return vornameField.getText();
	}

	public String getName() {
		return nameField.getText();
	}

	public String getUsername() {
		return usernameField.getText();
	}

	public String getPassword1() {
		return new String(password1Field.getPassword());
	}

	public String getPassword2() {
		return new String(password2Field.getPassword());
	}

	public void setRegisterAction(ActionListener action) {
		registerButton.addActionListener(action);
	}

	public void showErros(String message) {
		nameField.setBorder(errorBorder);
		vornameField.setBorder(errorBorder);
		usernameField.setBorder(errorBorder);
		password1Field.setBorder(errorBorder);
		password2Field.setBorder(errorBorder);
		messageLable.setText(message);

	}

}
