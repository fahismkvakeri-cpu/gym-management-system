package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginBtn;
    private JButton cancelBtn;

    public LoginPage() {
        setTitle("Gym Pulse Connect - Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        // Header
        JLabel headerLabel = new JLabel("Please Login", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        add(headerLabel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        userField = new JTextField(15);
        formPanel.add(userField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        passField = new JPasswordField(15);
        formPanel.add(passField, gbc);

        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(formPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        loginBtn = new JButton("Login");
        cancelBtn = new JButton("Cancel");
        buttonPanel.add(loginBtn);
        buttonPanel.add(cancelBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add action listeners
        loginBtn.addActionListener(this);
        cancelBtn.addActionListener(this);
        
        // Allow login with Enter key
        this.getRootPane().setDefaultButton(loginBtn);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
            performLogin();
        } else if (e.getSource() == cancelBtn) {
            System.exit(0);
        }
    }

    private void performLogin() {
        String username = userField.getText();
        String password = new String(passField.getPassword());

        // Simple hardcoded authentication
        if (username.equals("admin") && password.equals("admin")) {
            dispose(); // Close login window
            new MainUI().setVisible(true); // Open main application
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}