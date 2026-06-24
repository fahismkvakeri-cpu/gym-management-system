package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainUI extends JFrame {
    private JPanel centerPanel;
    private JToggleButton memberBtn, trainerBtn, equipmentBtn, plansBtn, attendanceBtn, paymentBtn;
    private JLabel headerLabel;

    public MainUI() {
        setTitle("Gym Pulse Connect");
        
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top Title
        headerLabel = new JLabel("Gym Management System", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setOpaque(true);
        headerLabel.setBackground(new Color(60, 130, 200));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(headerLabel, BorderLayout.NORTH);

        // Center Panel with CardLayout
        centerPanel = new JPanel(new CardLayout());

        // Add different panels
        centerPanel.add(new MemberPanel(), "Member");
        centerPanel.add(new TrainerPanel(), "Trainer");
        centerPanel.add(new EquipmentPanel(), "Equipment");
        centerPanel.add(new MembershipPanel(), "Plans");
        centerPanel.add(new AttendancePanel(), "Attendance");
        centerPanel.add(new PaymentPanel(), "Payment");
        centerPanel.add(createHomePanel(), "Home");

        add(centerPanel, BorderLayout.CENTER);

        // Bottom Navigation (Toggle Buttons)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 10));
        buttonPanel.setBackground(new Color(240, 240, 240));

        JToggleButton homeBtn = createToggleButton("Home");
        memberBtn = createToggleButton("Members");
        trainerBtn = createToggleButton("Trainers");
        equipmentBtn = createToggleButton("Equipment");
        plansBtn = createToggleButton("Plans");
        attendanceBtn = createToggleButton("Attendance");
        paymentBtn = createToggleButton("Payments");

        JButton logoutBtn = createLogoutButton("Logout");
        JButton exitBtn = createExitButton("Exit");

        // Button Group (only one active)
        ButtonGroup group = new ButtonGroup();
        group.add(homeBtn);
        group.add(memberBtn);
        group.add(trainerBtn);
        group.add(equipmentBtn);
        group.add(plansBtn);
        group.add(attendanceBtn);
        group.add(paymentBtn);

        // Add to bottom panel
        buttonPanel.add(homeBtn);
        buttonPanel.add(memberBtn);
        buttonPanel.add(trainerBtn);
        buttonPanel.add(equipmentBtn);
        buttonPanel.add(plansBtn);
        buttonPanel.add(attendanceBtn);
        buttonPanel.add(paymentBtn);
        buttonPanel.add(logoutBtn);
        buttonPanel.add(exitBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Toggle Button Actions
        homeBtn.addActionListener(e -> showPanel("Home", "Gym Management System"));
        memberBtn.addActionListener(e -> showPanel("Member", "Member Management"));
        trainerBtn.addActionListener(e -> showPanel("Trainer", "Trainer Management"));
        equipmentBtn.addActionListener(e -> showPanel("Equipment", "Equipment Management"));
        plansBtn.addActionListener(e -> showPanel("Plans", "Membership Plans"));
        attendanceBtn.addActionListener(e -> showPanel("Attendance", "Attendance Records"));
        paymentBtn.addActionListener(e -> showPanel("Payment", "Payment Management"));

        // Default view
        homeBtn.setSelected(true);
        showPanel("Home", "Gym Management System");
    }

    private JToggleButton createToggleButton(String text) {
        JToggleButton button = new JToggleButton(text);
        button.setPreferredSize(new Dimension(120, 40));
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());

        button.addActionListener(e -> {
            if (button.isSelected()) {
                button.setBackground(new Color(30, 100, 150));
            } else {
                button.setBackground(new Color(70, 130, 180));
            }
        });
        return button;
    }

    private JButton createLogoutButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(100, 40));
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(new Color(255, 165, 0)); // An orange color to distinguish from Exit
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());

        button.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(MainUI.this,
                    "Are you sure you want to logout?", "Logout Confirmation",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose(); // Close the main UI window
                new LoginPage().setVisible(true); // Show the login page again
            }
        });
        return button;
    }

    private JButton createExitButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(100, 40));
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(new Color(220, 80, 60));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());

        button.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(MainUI.this,
                    "Are you sure you want to exit?", "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        return button;
    }

    // Rewritten createHomePanel: paint a background image safely (no setContentPane), fallback if missing
    private JPanel createHomePanel() {
        // Try multiple resource paths (adjust if your image is elsewhere)
        java.net.URL imgUrl = getClass().getResource("/image/gym_background.jpg");
        if (imgUrl == null) imgUrl = getClass().getResource("/gym_background.jpg");
        final Image bgImage = (imgUrl != null) ? new ImageIcon(imgUrl).getImage() : null;

        JPanel homePanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bgImage != null) {
                    g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        homePanel.setBackground(Color.WHITE);

        JLabel welcomeLabel = new JLabel("Welcome to Gym Management System", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 32));
        welcomeLabel.setForeground(new Color(60, 130, 200));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(50, 10, 30, 10));
        welcomeLabel.setOpaque(false);
        homePanel.add(welcomeLabel, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(2, 4, 20, 20)) {
            @Override
            protected void paintComponent(Graphics g) {
                // keep transparent so background image shows
                setOpaque(false);
                super.paintComponent(g);
            }
        };
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));
        statsPanel.setOpaque(false);

        // Example stat cards (disabled originally). Enable as needed.
        /*statsPanel.add(createStatCard("Total Members", "0", new Color(70, 130, 180)));
        statsPanel.add(createStatCard("Active Trainers", "0", new Color(60, 179, 113)));
        statsPanel.add(createStatCard("Total Equipment", "0", new Color(255, 165, 0)));
        statsPanel.add(createStatCard("Available Plans", "4", new Color(46, 204, 113)));
        statsPanel.add(createStatCard("Today's Attendance", "0", new Color(147, 112, 219)));
        statsPanel.add(createStatCard("Monthly Revenue", "0", new Color(220, 80, 60)));
        statsPanel.add(createStatCard("Pending Payments", "0", new Color(255, 105, 180)));
        statsPanel.add(createStatCard("Active Members", "0", new Color(30, 144, 255)));
*/
        homePanel.add(statsPanel, BorderLayout.CENTER);

        return homePanel;
    }

    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setOpaque(false);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        ));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(color);

        JLabel valueLabel = new JLabel(value, JLabel.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(color);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private void showPanel(String panelName, String headerText) {
        CardLayout cl = (CardLayout) centerPanel.getLayout();
        cl.show(centerPanel, panelName);
        headerLabel.setText(headerText);
    }
}