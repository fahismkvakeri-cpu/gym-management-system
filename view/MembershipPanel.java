package view;

import model.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class MembershipPanel extends BasePanel implements ActionListener {

    private JTextField planNameField, durationField, costField;
    private JTextArea descriptionField, benefitsField;

    private JButton saveBtn, clearBtn, backBtn; // Form buttons
    private JButton addPlanBtn, updateBtn, deleteBtn, exitBtn; // Display buttons

    private JButton searchBtn, resetBtn;
    private JTextField searchField;
    private TableRowSorter<DefaultTableModel> rowSorter;

    private JTable planTable;
    private DefaultTableModel tableModel;
    private DatabaseConnection dbConnection;

    // For update flow - use ID for robustness
    private int currentPlanId = -1;

    public MembershipPanel() {
        super();
        dbConnection = new DatabaseConnection();

        JPanel formPanel = createMembershipFormPanel();
        JPanel displayPanel = createMembershipDisplayPanel();

        mainPanel.add(displayPanel, "Display");
        mainPanel.add(formPanel, "Form");

        showPanel("Display");

        addPlanBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);
        searchBtn.addActionListener(e -> performSearch());
        resetBtn.addActionListener(e -> { searchField.setText(""); rowSorter.setRowFilter(null); });

        loadMembershipData();
        addTableSelectionListener();
    }

    private JPanel createMembershipFormPanel() {
        JPanel panel = new JPanel(new GridLayout(0,2,10,10));
        panel.setBorder(BorderFactory.createTitledBorder("Membership Plan"));

        panel.add(new JLabel("Plan Name:")); planNameField = new JTextField(); panel.add(planNameField);
        panel.add(new JLabel("Duration (months):")); durationField = new JTextField(); panel.add(durationField);
        panel.add(new JLabel("Cost:")); costField = new JTextField(); panel.add(costField);
        panel.add(new JLabel("Description:")); descriptionField = new JTextArea(3,1); panel.add(new JScrollPane(descriptionField));
        panel.add(new JLabel("Benefits:")); benefitsField = new JTextArea(3,1); panel.add(new JScrollPane(benefitsField));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        saveBtn = new JButton("Save");
        clearBtn = new JButton("Clear");
        backBtn = new JButton("Back");

        buttonPanel.add(saveBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(backBtn);

        JPanel container = new JPanel(new BorderLayout());
        container.add(panel, BorderLayout.CENTER);
        container.add(buttonPanel, BorderLayout.SOUTH);

        return container;
    }

    private JPanel createMembershipDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        String[] columns = {"ID", "Plan Name","Duration","Cost","Description","Benefits"};
        tableModel = new DefaultTableModel(columns,0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        planTable = new JTable(tableModel);
        planTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Row sorter + search
        rowSorter = new TableRowSorter<>(tableModel);
        planTable.setRowSorter(rowSorter);

        JScrollPane scrollPane = new JScrollPane(planTable);
        scrollPane.setPreferredSize(new Dimension(1100, 400));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        resetBtn = new JButton("Reset");
        top.add(new JLabel("Search by Plan:"));
        top.add(searchField);
        top.add(searchBtn);
        top.add(resetBtn);
        panel.add(top, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        addPlanBtn = new JButton("Add Plan");
        updateBtn = new JButton("Update Plan");
        deleteBtn = new JButton("Delete Plan");
        exitBtn = new JButton("Exit");

        buttonPanel.add(addPlanBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(exitBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void performSearch() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            rowSorter.setRowFilter(null);
        } else {
            try {
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)"+ Pattern.quote(text), 1));
            } catch (PatternSyntaxException pse) {
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)"+ Pattern.quote(text), 1));
            }
        }
    }

    private void loadMembershipData() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT * FROM membership_plans ORDER BY id";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);

            while (rs.next()) {
                int id = rs.getInt("id");
                Object durationObj = rs.getObject("duration_months");
                Object costObj = rs.getObject("cost");

                Object[] row = {
                    id,
                    rs.getString("plan_name"),
                    durationObj == null ? "" : durationObj.toString(),
                    costObj == null ? "" : costObj.toString(),
                    rs.getString("description"),
                    rs.getString("benefits")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    private void saveOrUpdateMembership() {
        if (planNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Plan Name is required!");
            return;
        }

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        if (currentPlanId == -1) { // Insert new plan
            String sql = "INSERT INTO membership_plans (plan_name, duration_months, cost, description, benefits) " +
                    "VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement st = con.prepareStatement(sql)) {
                st.setString(1, planNameField.getText().trim());
                String durTxt = durationField.getText().trim();
                if (durTxt.isEmpty()) st.setObject(2, null);
                else st.setInt(2, Integer.parseInt(durTxt));

                String costTxt = costField.getText().trim();
                if (costTxt.isEmpty()) st.setObject(3, null);
                else st.setDouble(3, Double.parseDouble(costTxt));

                st.setString(4, descriptionField.getText());
                st.setString(5, benefitsField.getText());

                st.executeUpdate();
                JOptionPane.showMessageDialog(this, "Membership plan added successfully!");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error saving membership plan: " + e.getMessage());
                return;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid number format: " + e.getMessage());
                return;
            }
        } else { // Update existing plan
            String sql = "UPDATE membership_plans SET plan_name=?, duration_months=?, cost=?, description=?, benefits=? " +
                    "WHERE id=?";
            try (PreparedStatement st = con.prepareStatement(sql)) {
                st.setString(1, planNameField.getText().trim());
                String durTxt = durationField.getText().trim();
                if (durTxt.isEmpty()) st.setObject(2, null);
                else st.setInt(2, Integer.parseInt(durTxt));

                String costTxt = costField.getText().trim();
                if (costTxt.isEmpty()) st.setObject(3, null);
                else st.setDouble(3, Double.parseDouble(costTxt));

                st.setString(4, descriptionField.getText());
                st.setString(5, benefitsField.getText());
                st.setInt(6, currentPlanId);

                int rowsAffected = st.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Membership plan updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update membership plan!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error updating membership plan: " + e.getMessage());
                return;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid number format: " + e.getMessage());
                return;
            }
        }

        clearForm();
        loadMembershipData();
        showPanel("Display");
    }

    private void deleteMembership() {
        int selectedRow = planTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a plan to delete!");
            return;
        }

        int modelRow = planTable.convertRowIndexToModel(selectedRow);
        int planId = (int) tableModel.getValueAt(modelRow, 0);
        String planName = (String) tableModel.getValueAt(modelRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete the '" + planName + "' plan?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            Connection con = dbConnection.getConnection();
            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database connection is not available.");
                return;
            }

            String sql = "DELETE FROM membership_plans WHERE id=?";
            try (PreparedStatement st = con.prepareStatement(sql)) {
                st.setInt(1, planId);
                int rowsAffected = st.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Membership plan deleted successfully!");
                    loadMembershipData();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete membership plan!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting membership plan: " + e.getMessage());
            }
        }
    }

    private void addTableSelectionListener() {
        planTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && planTable.getSelectedRow() != -1) {
                int selectedRow = planTable.getSelectedRow();
                int modelRow = planTable.convertRowIndexToModel(selectedRow);

                currentPlanId = (int) tableModel.getValueAt(modelRow, 0);
                planNameField.setText(getStringValue(modelRow, 1));
                durationField.setText(getStringValue(modelRow, 2));
                costField.setText(getStringValue(modelRow, 3));
                descriptionField.setText(getStringValue(modelRow, 4));
                benefitsField.setText(getStringValue(modelRow, 5));
            }
        });
    }

    private String getStringValue(int modelRow, int col) {
        Object val = tableModel.getValueAt(modelRow, col);
        return val == null ? "" : val.toString();
    }

    private void clearForm() {
        planNameField.setText("");
        durationField.setText("");
        costField.setText("");
        descriptionField.setText("");
        benefitsField.setText("");
        currentPlanId = -1;
    }

    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == addPlanBtn) {
            clearForm();
            showPanel("Form");
        } else if (src == backBtn) {
            showPanel("Display");
        } else if (src == clearBtn) {
            clearForm();
        } else if (src == exitBtn) {
            if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        } else if (src == saveBtn) {
            saveOrUpdateMembership();
        } else if (src == updateBtn) {
            int selectedRow = planTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a plan to update.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showPanel("Form"); // Selection listener already populated the form
        } else if (src == deleteBtn) {
            deleteMembership();
        }
    }

    // helper parsers (not used here but handy)
    private Integer parseIntegerOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Integer.parseInt(s);
    }

    private Double parseDoubleOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Double.parseDouble(s);
    }

    public JTextField getPlanNameField() { return planNameField; }
    public JTextField getDurationField() { return durationField; }
    public JTextField getCostField() { return costField; }
    public JTextArea getDescriptionField() { return descriptionField; }
    public JTextArea getBenefitsField() { return benefitsField; }
    public JButton getSaveBtn() { return saveBtn; }
    public JButton getUpdateBtn() { return updateBtn; }
    public JButton getDeleteBtn() { return deleteBtn; }
    public JTable getPlanTable() { return planTable; }
}