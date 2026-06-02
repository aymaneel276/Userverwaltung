package de.voltevo.uvs.client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HomePageView extends JFrame {

	private JButton editButton;
	private JButton deleteButton;

	private JLabel messageLabel; 

	public HomePageView(JFrame parent) {
		setTitle("Homepage");
		setSize(500, 300);
		setLocationRelativeTo(parent);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		initComponents();
	}

	private void initComponents() {

		JPanel mainPanel = new JPanel(new BorderLayout());
		mainPanel.setBackground(Color.WHITE);

		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		topPanel.setBackground(Color.WHITE);

		editButton = new JButton("Edit");
		deleteButton = new JButton("Delete");

		topPanel.add(editButton);
		topPanel.add(deleteButton);

		messageLabel = new JLabel("");
		messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

		mainPanel.add(topPanel, BorderLayout.NORTH);
		mainPanel.add(messageLabel, BorderLayout.CENTER);

		add(mainPanel);
	}

	public void showMessage(String msg) {
		messageLabel.setText(msg);
	}

	public void setDeleteAction(ActionListener a) {
		deleteButton.addActionListener(a);
	}

	public void setEditAction(ActionListener a) {
		editButton.addActionListener(a);
	}
}
