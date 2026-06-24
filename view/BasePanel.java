package view;

import javax.swing.*;
import java.awt.*;

public class BasePanel extends JPanel {
    protected JPanel mainPanel;
    protected CardLayout cardLayout;

    public BasePanel() {
        setLayout(new BorderLayout());
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel, BorderLayout.CENTER);
    }

    protected void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }

    protected JPanel createTitledPanel(String title) {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY), title));
        return panel;
    }
}