package de.voltevo.uvs.client;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {

	private JTextField usernameField;
	private JPasswordField passwordField;
	private JButton loginButton;
	private JButton registerButton;

	private JLabel messageLabel = new JLabel("");
	private JLabel message2Label = new JLabel("");

	private Border errorBorder = BorderFactory.createLineBorder(Color.RED, 2);
	private Border defaultBorder;

	public LoginView() {
		setTitle("Login");
		setSize(500, 500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		initComponents();
	}

	private void initComponents() {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(Color.WHITE);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);

		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Benutzername:"), gbc);

		gbc.gridx = 1;
		usernameField = new JTextField(15);
		panel.add(usernameField, gbc);
		defaultBorder = usernameField.getBorder();

		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Passwort:"), gbc);

		gbc.gridx = 1;
		passwordField = new JPasswordField(15);
		panel.add(passwordField, gbc);

		loginButton = new JButton("Login");
		registerButton = new JButton("Registrieren");

		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(Color.WHITE);
		buttonPanel.add(loginButton);
		buttonPanel.add(registerButton);

		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.gridwidth = 2;
		panel.add(buttonPanel, gbc);

		gbc.gridy = 3;
		panel.add(messageLabel, gbc);

		gbc.gridy = 4;
		panel.add(message2Label, gbc);

		add(panel);
	}

	public void setLoginAction(ActionListener a) {
		loginButton.addActionListener(a);
	}

	public void redirectToRegisterViewAction(ActionListener a) {
		registerButton.addActionListener(a);
	}

	public String getUsernameField() {
		return usernameField.getText();
	}

	public String getPasswordField() {
		return new String(passwordField.getPassword());
	}

	public void showSuccess(String msg) {
		usernameField.setBorder(defaultBorder);
		passwordField.setBorder(defaultBorder);
		message2Label.setText("");
		messageLabel.setText(msg);
	}

	public void showErrors(String msg) {
		usernameField.setBorder(errorBorder);
		passwordField.setBorder(errorBorder);
		messageLabel.setText("");
		message2Label.setText(msg);
	}
}
