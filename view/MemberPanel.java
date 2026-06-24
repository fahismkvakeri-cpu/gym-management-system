package view;

import model.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
/*package view;

import model.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MemberPanel extends BasePanel implements ActionListener {
    private JTextField nameField, contactField, ageField, emailField, emergencyField;
    private JTextArea addressField, noteArea;
    private JComboBox<String> planBox, workoutTimeBox, dietBox, goalBox;
    private JTextField heightField, weightField, healthField, trainerField;
    private JButton saveBtn, updateBtn, deleteBtn, clearBtn, addMemberBtn, exitBtn, backBtn;
    private JTable memberTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private DatabaseConnection dbConnection;

    public MemberPanel() {
        super();
        
        Dimension fieldsize = new Dimension(100,20);
        dbConnection = new DatabaseConnection();
        
        JPanel addMemberPanel = createAddMemberPanel();
        JPanel displayPanel = createDisplayPanel();

        mainPanel.add(displayPanel, "Display");
        mainPanel.add(addMemberPanel, "AddMember");

        showPanel("Display");

        addMemberBtn.addActionListener(this);
        backBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        loadMemberData();
        addTableSelectionListener();
        
    }

    private JPanel createAddMemberPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JPanel formPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        
        JPanel personalPanel = createTitledPanel("Personal Information");
        personalPanel.setLayout(new GridLayout(0, 2, 5, 15));

        personalPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        personalPanel.add(nameField);

        
        personalPanel.add(new JLabel("Contact:"));
        contactField = new JTextField();
        personalPanel.add(contactField);
        
        personalPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        personalPanel.add(ageField);
        
        personalPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        personalPanel.add(emailField);
        
        personalPanel.add(new JLabel("Address:"));
        addressField = new JTextArea(3, 1);
        addressField.setPreferredSize(new Dimension(100, 90));
        personalPanel.add(new JScrollPane(addressField));
        
        personalPanel.add(new JLabel("Emergency:"));
        emergencyField = new JTextField();
        personalPanel.add(emergencyField);

        personalPanel.add(new JLabel());
personalPanel.add(new JLabel());
personalPanel.add(new JLabel());
personalPanel.add(new JLabel());
personalPanel.add(new JLabel());
personalPanel.add(new JLabel());
personalPanel.add(new JLabel());

        
        JPanel membershipPanel = createTitledPanel("Membership & Health");
        membershipPanel.setLayout(new GridLayout(0, 2, 5, 5));
        
        membershipPanel.add(new JLabel("Plan:"));
        planBox = new JComboBox<>(new String[]{"Standard", "Premium", "Family", "VIP"});
        membershipPanel.add(planBox);
        
        membershipPanel.add(new JLabel("Height:"));
        heightField = new JTextField();
        membershipPanel.add(heightField);
        
        membershipPanel.add(new JLabel("Weight:"));
        weightField = new JTextField();
        membershipPanel.add(weightField);
        
        membershipPanel.add(new JLabel("Health:"));
        healthField = new JTextField();
        membershipPanel.add(healthField);
        
        membershipPanel.add(new JLabel("Trainer:"));
        trainerField = new JTextField();
        membershipPanel.add(trainerField);

        JPanel fitnessPanel = createTitledPanel("Fitness & Preferences");
        fitnessPanel.setLayout(new GridLayout(0, 2, 5, 5));
        
        fitnessPanel.add(new JLabel("Workout Time:"));
        workoutTimeBox = new JComboBox<>(new String[]{"Morning", "Afternoon", "Evening", "Flexible"});
        fitnessPanel.add(workoutTimeBox);
        
        fitnessPanel.add(new JLabel("Diet:"));
        dietBox = new JComboBox<>(new String[]{"None", "Vegetarian", "Vegan", "Keto"});
        fitnessPanel.add(dietBox);
        
        fitnessPanel.add(new JLabel("Goal:"));
        goalBox = new JComboBox<>(new String[]{"Weight Loss", "Muscle Gain", "Fitness", "Endurance", "Flexibility", "Health"});
        fitnessPanel.add(goalBox);
        
        fitnessPanel.add(new JLabel("Notes:"));
        noteArea = new JTextArea(3, 1);
        fitnessPanel.add(new JScrollPane(noteArea));

        formPanel.add(personalPanel);
        formPanel.add(membershipPanel);
        formPanel.add(fitnessPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        saveBtn = new JButton("Save");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");
        clearBtn = new JButton("Clear");
        backBtn = new JButton("Back");
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(backBtn);

        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] columns = {"Name", "Contact", "Age", "Email", "Address", "Emergency", "Plan", 
                           "Height", "Weight", "Health", "Trainer", "Workout", "Diet", "Goal", "Notes", "Joining Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        memberTable = new JTable(tableModel);
        memberTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        JScrollPane scrollPane = new JScrollPane(memberTable);
        scrollPane.setPreferredSize(new Dimension(1100, 400));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Reset");
        
        searchPanel.add(new JLabel("Search by Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(resetBtn);
        panel.add(searchPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addMemberBtn = new JButton("Add/Edit");
        exitBtn = new JButton("Exit");
        
        buttonPanel.add(addMemberBtn);
        buttonPanel.add(exitBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        searchBtn.addActionListener(e -> searchMember());
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            loadMemberData();
        });

        return panel;
    }


    private void loadMemberData() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT * FROM members";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                    rs.getString("name"),
                    rs.getString("contact"),
                    rs.getObject("age"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getString("emergency_contact"),
                    rs.getString("plan"),
                    rs.getObject("height"),
                    rs.getObject("weight"),
                    rs.getString("health_conditions"),
                    rs.getString("trainer"),
                    rs.getString("workout_time"),
                    rs.getString("diet"),
                    rs.getString("goal"),
                    rs.getString("notes"),
                    rs.getString("joining_date")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unexpected error loading data: " + e.getMessage());
        }
    }

    private void searchMember() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadMemberData();
            return;
        }

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT * FROM members WHERE name LIKE ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, "%" + searchTerm + "%");
            try (ResultSet rs = st.executeQuery()) {
                tableModel.setRowCount(0);

                while (rs.next()) {
                    Object[] row = {
                        rs.getString("name"),
                        rs.getString("contact"),
                        rs.getObject("age"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("emergency_contact"),
                        rs.getString("plan"),
                        rs.getObject("height"),
                        rs.getObject("weight"),
                        rs.getString("health_conditions"),
                        rs.getString("trainer"),
                        rs.getString("workout_time"),
                        rs.getString("diet"),
                        rs.getString("goal"),
                        rs.getString("notes"),
                        rs.getString("joining_date")
                    };
                    tableModel.addRow(row);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error searching: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unexpected error searching: " + e.getMessage());
        }
    }

    private void saveMember() {
        if (nameField.getText().isEmpty() || contactField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Contact are required!");
            return;
        }

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "INSERT INTO members (name, contact, age, email, address, emergency_contact, " +
                    "plan, height, weight, health_conditions, trainer, workout_time, diet, goal, notes, joining_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, nameField.getText());
            st.setString(2, contactField.getText());
            st.setObject(3, parseIntegerOrNull(ageField.getText()));
            st.setString(4, emailField.getText());
            st.setString(5, addressField.getText());
            st.setString(6, emergencyField.getText());
            st.setString(7, (String) planBox.getSelectedItem());
            st.setObject(8, parseDoubleOrNull(heightField.getText()));
            st.setObject(9, parseDoubleOrNull(weightField.getText()));
            st.setString(10, healthField.getText());
            st.setString(11, trainerField.getText());
            st.setString(12, (String) workoutTimeBox.getSelectedItem());
            st.setString(13, (String) dietBox.getSelectedItem());
            st.setString(14, (String) goalBox.getSelectedItem());
            st.setString(15, noteArea.getText());
            st.setString(16, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            
            st.executeUpdate();
            JOptionPane.showMessageDialog(this, "Member added successfully!");
            
            clearForm();
            loadMemberData();
            showPanel("Display");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error saving member: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format: " + e.getMessage());
        }
    }

    private void updateMember() {
        int selectedRow = memberTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to update!");
            return;
        }

        Object contactObj = memberTable.getValueAt(selectedRow, 1);
        String contact = contactObj == null ? "" : contactObj.toString();

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "UPDATE members SET name=?, age=?, email=?, address=?, emergency_contact=?, " +
                    "plan=?, height=?, weight=?, health_conditions=?, trainer=?, workout_time=?, " +
                    "diet=?, goal=?, notes=? WHERE contact=?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, nameField.getText());
            st.setObject(2, parseIntegerOrNull(ageField.getText()));
            st.setString(3, emailField.getText());
            st.setString(4, addressField.getText());
            st.setString(5, emergencyField.getText());
            st.setString(6, (String) planBox.getSelectedItem());
            st.setObject(7, parseDoubleOrNull(heightField.getText()));
            st.setObject(8, parseDoubleOrNull(weightField.getText()));
            st.setString(9, healthField.getText());
            st.setString(10, trainerField.getText());
            st.setString(11, (String) workoutTimeBox.getSelectedItem());
            st.setString(12, (String) dietBox.getSelectedItem());
            st.setString(13, (String) goalBox.getSelectedItem());
            st.setString(14, noteArea.getText());
            st.setString(15, contact);
            
            int rowsAffected = st.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Member updated successfully!");
                loadMemberData();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update member!");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating member: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format: " + e.getMessage());
        }
    }

    private void deleteMember() {
        int selectedRow = memberTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to delete!");
            return;
        }

        Object contactObj = memberTable.getValueAt(selectedRow, 1);
        String contact = contactObj == null ? "" : contactObj.toString();

        int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete this member?", "Confirm Delete", 
                JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            Connection con = dbConnection.getConnection();
            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database connection is not available.");
                return;
            }

            String sql = "DELETE FROM members WHERE contact=?";
            try (PreparedStatement st = con.prepareStatement(sql)) {
                st.setString(1, contact);
                int rowsAffected = st.executeUpdate();
                
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Member deleted successfully!");
                    loadMemberData();
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete member!");
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting member: " + e.getMessage());
            }
        }
    }

    private void addTableSelectionListener() {
        memberTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && memberTable.getSelectedRow() != -1) {
                int selectedRow = memberTable.getSelectedRow();

                Object v0 = memberTable.getValueAt(selectedRow, 0);
                Object v1 = memberTable.getValueAt(selectedRow, 1);
                Object v2 = memberTable.getValueAt(selectedRow, 2);
                Object v3 = memberTable.getValueAt(selectedRow, 3);
                Object v4 = memberTable.getValueAt(selectedRow, 4);
                Object v5 = memberTable.getValueAt(selectedRow, 5);
                Object v6 = memberTable.getValueAt(selectedRow, 6);
                Object v7 = memberTable.getValueAt(selectedRow, 7);
                Object v8 = memberTable.getValueAt(selectedRow, 8);
                Object v9 = memberTable.getValueAt(selectedRow, 9);
                Object v10 = memberTable.getValueAt(selectedRow, 10);
                Object v11 = memberTable.getValueAt(selectedRow, 11);
                Object v12 = memberTable.getValueAt(selectedRow, 12);
                Object v13 = memberTable.getValueAt(selectedRow, 13);
                Object v14 = memberTable.getValueAt(selectedRow, 14);

                nameField.setText(v0 == null ? "" : v0.toString());
                contactField.setText(v1 == null ? "" : v1.toString());
                ageField.setText(v2 == null ? "" : v2.toString());
                emailField.setText(v3 == null ? "" : v3.toString());
                addressField.setText(v4 == null ? "" : v4.toString());
                emergencyField.setText(v5 == null ? "" : v5.toString());
                planBox.setSelectedItem(v6);
                heightField.setText(v7 == null ? "" : v7.toString());
                weightField.setText(v8 == null ? "" : v8.toString());
                healthField.setText(v9 == null ? "" : v9.toString());
                trainerField.setText(v10 == null ? "" : v10.toString());
                workoutTimeBox.setSelectedItem(v11);
                dietBox.setSelectedItem(v12);
                goalBox.setSelectedItem(v13);
                noteArea.setText(v14 == null ? "" : v14.toString());
            }
        });
    }

    private void clearForm() {
        nameField.setText("");
        contactField.setText("");
        ageField.setText("");
        emailField.setText("");
        addressField.setText("");
        emergencyField.setText("");
        planBox.setSelectedIndex(0);
        heightField.setText("");
        weightField.setText("");
        healthField.setText("");
        trainerField.setText("");
        workoutTimeBox.setSelectedIndex(0);
        dietBox.setSelectedIndex(0);
        goalBox.setSelectedIndex(0);
        noteArea.setText("");
    }

    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == addMemberBtn) {
            clearForm();
            showPanel("AddMember");
        } else if (src == backBtn) {
            showPanel("Display");
        } else if (src == clearBtn) {
            clearForm();
        } else if (src == exitBtn) {
            if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm", 
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        } else if (src == saveBtn) {
            saveMember();
        } else if (src == updateBtn) {
            updateMember();
        } else if (src == deleteBtn) {
            deleteMember();
        }
    }

    // helper parsers return null when field empty
    private Integer parseIntegerOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Integer.parseInt(s);
    }

    private Double parseDoubleOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Double.parseDouble(s);
    }

    
    public JTextField getNameField() { return nameField; }
    public JTextField getContactField() { return contactField; }
    public JTextField getAgeField() { return ageField; }
    public JTextField getEmailField() { return emailField; }
    public JTextArea getAddressField() { return addressField; }
    public JTextField getEmergencyField() { return emergencyField; }
    public JComboBox<String> getPlanBox() { return planBox; }
    public JTextField getHeightField() { return heightField; }
    public JTextField getWeightField() { return weightField; }
    public JTextField getHealthField() { return healthField; }
    public JTextField getTrainerField() { return trainerField; }
    public JComboBox<String> getWorkoutTimeBox() { return workoutTimeBox; }
    public JComboBox<String> getDietBox() { return dietBox; }
    public JComboBox<String> getGoalBox() { return goalBox; }
    public JTextArea getNoteArea() { return noteArea; }
    public JTable getMemberTable() { return memberTable; }
}*/

public class MemberPanel extends BasePanel implements ActionListener {

    // Add Member Form components    
    private JTextField nameField, contactField, ageField, emailField, emergencyField;    
    private JTextArea addressField, noteArea;        
    private JComboBox<String> planBox, workoutTimeBox, dietBox, goalBox;    
    private JTextField heightField, weightField, healthField, trainerField;    
    private JButton saveBtn, clearBtn, backBtn;

    // Display Panel components    
    private JTable memberTable;    
    private DefaultTableModel tableModel;    
    private JButton addMemberBtn, exitBtn, updateBtn, deleteBtn;

    // Search components
    private JTextField searchField;
    private JButton searchBtn;
    private TableRowSorter<DefaultTableModel> rowSorter;
    
    // Member ID field for updates
    private int currentMemberId = -1;

    // Database
    private DatabaseConnection dbConnection;

    public MemberPanel() {    
        super();
        dbConnection = new DatabaseConnection();

        JPanel addMemberPanel = createAddMemberPanel();    
        JPanel displayPanel = createDisplayPanel();    

        mainPanel.add(displayPanel, "Display");    
        mainPanel.add(addMemberPanel, "Form");

        showPanel("Display");

        // Register listeners
        addMemberBtn.addActionListener(this);
        backBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        loadMemberData();
        addTableSelectionListener();
    }    

    // -------------------- ADD MEMBER FORM --------------------    
    private JPanel createAddMemberPanel() {    
        JPanel panel = new JPanel(new BorderLayout());    
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JPanel formPanel = new JPanel(new GridLayout(1, 3, 10, 10));    

        // PERSONAL INFO    
        JPanel personalPanel = createTitledPanel("Personal Information");    
        personalPanel.setLayout(new GridLayout(0, 2, 5, 5));

        personalPanel.add(new JLabel("Name:")); nameField = new JTextField(); personalPanel.add(nameField);
        personalPanel.add(new JLabel("Contact:")); contactField = new JTextField(); personalPanel.add(contactField);
        personalPanel.add(new JLabel("Age:")); ageField = new JTextField(); personalPanel.add(ageField);
        personalPanel.add(new JLabel("Email:")); emailField = new JTextField(); personalPanel.add(emailField);
        personalPanel.add(new JLabel("Address:")); addressField = new JTextArea(3, 1); personalPanel.add(new JScrollPane(addressField));
        personalPanel.add(new JLabel("Emergency:")); emergencyField = new JTextField(); personalPanel.add(emergencyField);

        // MEMBERSHIP & FITNESS    
        JPanel membershipPanel = createTitledPanel("Membership & Health");    
        membershipPanel.setLayout(new GridLayout(0,2,5,5));
        membershipPanel.add(new JLabel("Plan:")); planBox = new JComboBox<>(new String[]{"Standard","Premium","Family","VIP"}); membershipPanel.add(planBox);
        membershipPanel.add(new JLabel("Height:")); heightField = new JTextField(); membershipPanel.add(heightField);
        membershipPanel.add(new JLabel("Weight:")); weightField = new JTextField(); membershipPanel.add(weightField);
        membershipPanel.add(new JLabel("Health:")); healthField = new JTextField(); membershipPanel.add(healthField);
        membershipPanel.add(new JLabel("Trainer:")); trainerField = new JTextField(); membershipPanel.add(trainerField);

        JPanel fitnessPanel = createTitledPanel("Fitness & Preferences");    
        fitnessPanel.setLayout(new GridLayout(0,2,5,5));
        fitnessPanel.add(new JLabel("Workout Time:")); workoutTimeBox = new JComboBox<>(new String[]{"Morning","Afternoon","Evening","Flexible"}); fitnessPanel.add(workoutTimeBox);
        fitnessPanel.add(new JLabel("Diet:")); dietBox = new JComboBox<>(new String[]{"None","Vegetarian","Vegan","Keto"}); fitnessPanel.add(dietBox);
        fitnessPanel.add(new JLabel("Goal:")); goalBox = new JComboBox<>(new String[]{"Weight Loss","Muscle Gain","Fitness","Endurance","Flexibility","Health"}); fitnessPanel.add(goalBox);
        fitnessPanel.add(new JLabel("Notes:")); noteArea = new JTextArea(3,1); fitnessPanel.add(new JScrollPane(noteArea));

        formPanel.add(personalPanel); formPanel.add(membershipPanel); formPanel.add(fitnessPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));    
        saveBtn = new JButton("Save"); clearBtn = new JButton("Clear"); backBtn = new JButton("Back");
        buttonPanel.add(saveBtn); buttonPanel.add(clearBtn); buttonPanel.add(backBtn);

        panel.add(formPanel, BorderLayout.CENTER); panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;    
    }    

    // -------------------- DISPLAY PANEL --------------------    
    private JPanel createDisplayPanel() {    
        JPanel panel = new JPanel(new BorderLayout());    
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Full columns for all member details (including ID as first column)
        String[] columns = {"ID", "Name","Contact","Age","Email","Address","Emergency","Plan","Height","Weight","Health","Trainer","Workout","Diet","Goal","Notes","Joining Date"};
        tableModel = new DefaultTableModel(columns,0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        memberTable = new JTable(tableModel);
        memberTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        rowSorter = new TableRowSorter<>(tableModel);
        memberTable.setRowSorter(rowSorter);

        JScrollPane scrollPane = new JScrollPane(memberTable);    
        scrollPane.setPreferredSize(new Dimension(1100,400));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Search panel    
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));    
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Reset");
        searchPanel.add(new JLabel("Search by Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(resetBtn);
        panel.add(searchPanel, BorderLayout.NORTH);

        // Button panel - Added Update and Delete buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));    
        addMemberBtn = new JButton("Add Member");
        updateBtn = new JButton("Update Member");
        deleteBtn = new JButton("Delete Member");
        exitBtn = new JButton("Exit");
        buttonPanel.add(addMemberBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(exitBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Register search button action        
        searchBtn.addActionListener(e -> {
            String text = searchField.getText().trim();
            if (text.isEmpty()) {
                rowSorter.setRowFilter(null);
            } else {
                try {
                    // Use Pattern.quote to escape user input; (?i) for case-insensitive
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(text), 1));
                } catch (PatternSyntaxException pse) {
                    // Fallback: set filter using quoted text if regex fails
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(text), 1));
                }
            }
        });

        resetBtn.addActionListener(e -> {
            searchField.setText("");
            rowSorter.setRowFilter(null);
        });

        return panel;
    }

    private void clearForm() {    
        currentMemberId = -1; // Reset member ID
        nameField.setText(""); contactField.setText(""); ageField.setText(""); emailField.setText("");    
        addressField.setText(""); emergencyField.setText(""); planBox.setSelectedIndex(0);    
        heightField.setText(""); weightField.setText(""); healthField.setText(""); trainerField.setText("");    
        workoutTimeBox.setSelectedIndex(0); dietBox.setSelectedIndex(0); goalBox.setSelectedIndex(0); noteArea.setText("");
    }    

    private void addTableSelectionListener() {
        memberTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && memberTable.getSelectedRow() != -1) {
                int viewRow = memberTable.getSelectedRow();
                int modelRow = memberTable.convertRowIndexToModel(viewRow);

                currentMemberId = (int) tableModel.getValueAt(modelRow, 0);
                nameField.setText(getString(modelRow, 1));
                contactField.setText(getString(modelRow, 2));
                ageField.setText(getString(modelRow, 3));
                emailField.setText(getString(modelRow, 4));
                addressField.setText(getString(modelRow, 5));
                emergencyField.setText(getString(modelRow, 6));
                planBox.setSelectedItem(getString(modelRow, 7));
                heightField.setText(getString(modelRow, 8));
                weightField.setText(getString(modelRow, 9));
                healthField.setText(getString(modelRow, 10));
                trainerField.setText(getString(modelRow, 11));
                workoutTimeBox.setSelectedItem(getString(modelRow, 12));
                dietBox.setSelectedItem(getString(modelRow, 13));
                goalBox.setSelectedItem(getString(modelRow, 14));
                noteArea.setText(getString(modelRow, 15));
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == addMemberBtn) {
            clearForm(); // Clear form for new entry
            showPanel("Form");
        } else if (src == backBtn) {
            showPanel("Display");
        } else if (src == clearBtn) {
            clearForm();
        } else if (src == exitBtn) {
            if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        } else if (src == updateBtn) {
            // Update button functionality
            int viewRow = memberTable.getSelectedRow();
            if (viewRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a member to update.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // Selection listener already populated the form. Just show it.
            showPanel("Form");
        } else if (src == deleteBtn) {
            deleteMember();
        } else if (src == saveBtn) {
            saveOrUpdateMember();
        }
    }

    private void loadMemberData() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT * FROM members ORDER BY id";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("contact"),
                    rs.getObject("age"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getString("emergency_contact"),
                    rs.getString("plan"),
                    rs.getObject("height"),
                    rs.getObject("weight"),
                    rs.getString("health_conditions"),
                    rs.getString("trainer"),
                    rs.getString("workout_time"),
                    rs.getString("diet"),
                    rs.getString("goal"),
                    rs.getString("notes"),
                    rs.getString("joining_date")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading member data: " + e.getMessage());
        }
    }

    private void saveOrUpdateMember() {
        if (nameField.getText().trim().isEmpty() || contactField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Contact are required!");
            return;
        }

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql;
        if (currentMemberId == -1) {
            sql = "INSERT INTO members (name, contact, age, email, address, emergency_contact, " +
                  "plan, height, weight, health_conditions, trainer, workout_time, diet, goal, notes, joining_date) " +
                  "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        } else {
            sql = "UPDATE members SET name=?, contact=?, age=?, email=?, address=?, emergency_contact=?, " +
                  "plan=?, height=?, weight=?, health_conditions=?, trainer=?, workout_time=?, " +
                  "diet=?, goal=?, notes=? WHERE id=?";
        }

        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, nameField.getText().trim());
            st.setString(2, contactField.getText().trim());
            st.setObject(3, parseIntegerOrNull(ageField.getText()));
            st.setString(4, emailField.getText().trim());
            st.setString(5, addressField.getText().trim());
            st.setString(6, emergencyField.getText().trim());
            st.setString(7, (String) planBox.getSelectedItem());
            st.setObject(8, parseDoubleOrNull(heightField.getText()));
            st.setObject(9, parseDoubleOrNull(weightField.getText()));
            st.setString(10, healthField.getText().trim());
            st.setString(11, trainerField.getText().trim());
            st.setString(12, (String) workoutTimeBox.getSelectedItem());
            st.setString(13, (String) dietBox.getSelectedItem());
            st.setString(14, (String) goalBox.getSelectedItem());
            st.setString(15, noteArea.getText().trim());

            if (currentMemberId == -1) {
                st.setString(16, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            } else {
                st.setInt(16, currentMemberId);
            }

            st.executeUpdate();
            JOptionPane.showMessageDialog(this, "Member " + (currentMemberId == -1 ? "added" : "updated") + " successfully!");

            clearForm();
            loadMemberData();
            showPanel("Display");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format in Age, Height, or Weight field.");
        }
    }

    private void deleteMember() {
        int viewRow = memberTable.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int modelRow = memberTable.convertRowIndexToModel(viewRow);
        int memberId = (int) tableModel.getValueAt(modelRow, 0);
        String memberName = getString(modelRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete member: " + memberName + "?",
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "DELETE FROM members WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, memberId);
            int rowsAffected = st.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Member deleted successfully.");
                loadMemberData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete member.", "Deletion Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting member: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getString(int modelRow, int col) {
        Object o = tableModel.getValueAt(modelRow, col);
        return o == null ? "" : o.toString();
    }

    private Integer parseIntegerOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Integer.parseInt(s);
    }

    private Double parseDoubleOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Double.parseDouble(s);
    }
}