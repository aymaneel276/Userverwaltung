package de.voltevo.uvs.client;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionListener;

public class HomePageView extends JFrame {

    private JLabel username = new JLabel("");
    private JLabel name = new JLabel("");
    private JLabel vorname = new JLabel("");

    private JButton editButton;
    private JButton deleteButton;

    private HomePageEdit innerPanel;

    private JLabel messageLabel = new JLabel("");
    private JLabel message2Label = new JLabel("");

    private Border errorBorder = BorderFactory.createLineBorder(Color.RED, 2);
    private Border successBorder = BorderFactory.createLineBorder(Color.GREEN, 2);

    public HomePageView(JFrame parent) {
        setTitle("Homepage");
        setSize(500, 500);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(Color.WHITE);

        innerPanel = new HomePageEdit();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        outer.add(username, gbc);

        gbc.gridx = 1;
        outer.add(name, gbc);

        gbc.gridx = 2;
        outer.add(vorname, gbc);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 3;
        outer.add(buttonPanel, gbc);

        gbc.gridy = 2;
        outer.add(innerPanel, gbc);

        gbc.gridy = 3;
        outer.add(messageLabel, gbc);

        gbc.gridy = 4;
        outer.add(message2Label, gbc);

        add(outer);
    }

    public void setUserData(String username, String name, String vorname) {
        this.username.setText(username);
        this.name.setText(name);
        this.vorname.setText(vorname);
    }

    public HomePageEdit getInnerPanel() {
        return innerPanel;
    }

    public void showSuccess(String msg) {
        username.setBorder(successBorder);
        name.setBorder(successBorder);
        vorname.setBorder(successBorder);
        message2Label.setText(msg);
    }

    public void showErrors(String msg) {
        username.setBorder(errorBorder);
        name.setBorder(errorBorder);
        vorname.setBorder(errorBorder);
        message2Label.setText(msg);
    }

    public void setDeleteAction(ActionListener a) { deleteButton.addActionListener(a); }
    public void setEditAction(ActionListener a) { editButton.addActionListener(a); }
}
