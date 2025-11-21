package com.indus;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class UserForm extends JFrame {

    JTextField txtName, txtEmail;
    JTextArea txtOutput;
    UserRepository repo = new UserRepository();

    public UserForm() {
        setTitle("JDBC Demo Application");
        setSize(450, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        JLabel lblName = new JLabel("Name:");
        JLabel lblEmail = new JLabel("Email:");
        txtName = new JTextField();
        txtEmail = new JTextField();
        JButton btnSave = new JButton("Insert User");
        JButton btnLoad = new JButton("Load Users");

        formPanel.add(lblName);  formPanel.add(txtName);
        formPanel.add(lblEmail); formPanel.add(txtEmail);
        formPanel.add(btnSave);  formPanel.add(btnLoad);

        // Output area
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtOutput);

        add(formPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Button Actions
        btnSave.addActionListener(e -> {
            repo.addUser(txtName.getText(), txtEmail.getText());
            JOptionPane.showMessageDialog(this, "User Inserted!");
        });

        btnLoad.addActionListener(e -> {
            List<String> users = repo.getAllUsers();
            txtOutput.setText("");
            users.forEach(u -> txtOutput.append(u + "\n"));
        });
    }

    public static void main(String[] args) {
        new UserForm().setVisible(true);
    }
}
