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

public class TrainerPanel extends JPanel implements ActionListener {
    private JPanel mainPanel;
    private CardLayout cardLayout;

    // Form fields
    private JTextField fullNameField, ageField, contactField, emailField, dateOfBirthField;
    private JTextArea addressField, emergencyContactField;
    private JComboBox<String> genderBox;
    private JTextArea specializationsField, certificationsField, languagesField, awardsField;
    private JTextField experienceField, pastGymField;
    private JTextField workingHoursField, workingDaysField, preferredLocationField;
    private JCheckBox personalTrainingCheck, onlineCoachingCheck;
    private JComboBox<String> salaryTypeBox;
    private JTextField salaryField, bankAccountField, ifscField, dateJoinedField;

    private JButton saveBtn, clearBtn, backBtn;

    // Display / table
    private JTable trainerTable;
    private DefaultTableModel tableModel;
    private JButton addTrainerBtn, exitBtn, updateBtn, deleteBtn;

    // Search
    private JTextField searchField;
    private JButton searchBtn;
    private TableRowSorter<DefaultTableModel> rowSorter;

    // current id for update
    private int currentTrainerId = -1;

    // Database connection
    private DatabaseConnection dbConnection;

    public TrainerPanel() {
        setLayout(new BorderLayout());
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        JPanel addPanel = createAddTrainerPanel();
        JPanel displayPanel = createDisplayPanel();

        mainPanel.add(displayPanel, "Display");
        mainPanel.add(addPanel, "AddTrainer");

        cardLayout.show(mainPanel, "Display");
        add(mainPanel, BorderLayout.CENTER);

        dbConnection = new DatabaseConnection();

        // Wire buttons
        addTrainerBtn.addActionListener(this);
        backBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        // searchBtn wired in createDisplayPanel

        addTableSelectionListener();
        loadTrainerData();
    }

    private JPanel createAddTrainerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        JPanel formPanel = new JPanel(new GridLayout(1,3,10,10));

        JPanel personalPanel = createTitledPanel("Personal Information");
        personalPanel.setLayout(new GridLayout(0,2,5,5));
        personalPanel.add(new JLabel("Full Name:")); fullNameField = new JTextField(); personalPanel.add(fullNameField);
        personalPanel.add(new JLabel("Age:")); ageField = new JTextField(); personalPanel.add(ageField);
        personalPanel.add(new JLabel("Contact:")); contactField = new JTextField(); personalPanel.add(contactField);
        personalPanel.add(new JLabel("Email:")); emailField = new JTextField(); personalPanel.add(emailField);
        personalPanel.add(new JLabel("Address:")); addressField = new JTextArea(3,1); personalPanel.add(new JScrollPane(addressField));
        personalPanel.add(new JLabel("Emergency Contact:")); emergencyContactField = new JTextArea(2,1); personalPanel.add(new JScrollPane(emergencyContactField));
        personalPanel.add(new JLabel("Gender:")); genderBox = new JComboBox<>(new String[]{"Male","Female","Other"}); personalPanel.add(genderBox);
        personalPanel.add(new JLabel("Date of Birth:")); dateOfBirthField = new JTextField(); personalPanel.add(dateOfBirthField);

        JPanel profPanel = createTitledPanel("Professional Details");
        profPanel.setLayout(new GridLayout(0,2,5,5));
        profPanel.add(new JLabel("Specializations:")); specializationsField = new JTextArea(2,1); profPanel.add(new JScrollPane(specializationsField));
        profPanel.add(new JLabel("Certifications:")); certificationsField = new JTextArea(2,1); profPanel.add(new JScrollPane(certificationsField));
        profPanel.add(new JLabel("Languages:")); languagesField = new JTextArea(2,1); profPanel.add(new JScrollPane(languagesField));
        profPanel.add(new JLabel("Awards:")); awardsField = new JTextArea(2,1); profPanel.add(new JScrollPane(awardsField));
        profPanel.add(new JLabel("Experience (years):")); experienceField = new JTextField(); profPanel.add(experienceField);
        profPanel.add(new JLabel("Past Gym:")); pastGymField = new JTextField(); profPanel.add(pastGymField);

        JPanel availPanel = createTitledPanel("Availability & Payment");
        availPanel.setLayout(new GridLayout(0,2,5,5));
        availPanel.add(new JLabel("Working Hours:")); workingHoursField = new JTextField(); availPanel.add(workingHoursField);
        availPanel.add(new JLabel("Working Days:")); workingDaysField = new JTextField(); availPanel.add(workingDaysField);
        availPanel.add(new JLabel("Preferred Location:")); preferredLocationField = new JTextField(); availPanel.add(preferredLocationField);
        availPanel.add(new JLabel("Personal Training:")); personalTrainingCheck = new JCheckBox(); availPanel.add(personalTrainingCheck);
        availPanel.add(new JLabel("Online Coaching:")); onlineCoachingCheck = new JCheckBox(); availPanel.add(onlineCoachingCheck);
        availPanel.add(new JLabel("Salary Type:")); salaryTypeBox = new JComboBox<>(new String[]{"Monthly","Hourly"}); availPanel.add(salaryTypeBox);
        availPanel.add(new JLabel("Salary:")); salaryField = new JTextField(); availPanel.add(salaryField);
        availPanel.add(new JLabel("Bank Account:")); bankAccountField = new JTextField(); availPanel.add(bankAccountField);
        availPanel.add(new JLabel("IFSC:")); ifscField = new JTextField(); availPanel.add(ifscField);
        availPanel.add(new JLabel("Date Joined:")); dateJoinedField = new JTextField(); availPanel.add(dateJoinedField);

        formPanel.add(personalPanel);
        formPanel.add(profPanel);
        formPanel.add(availPanel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        saveBtn = new JButton("Save");
        clearBtn = new JButton("Clear");
        backBtn = new JButton("Back");
        buttonPanel.add(saveBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(backBtn);

        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        String[] columns = {"ID","Full Name","Age","Contact","Email","Address","Emergency","Gender","DOB",
                "Specializations","Certifications","Languages","Awards","Experience","Past Gym",
                "Working Hours","Working Days","Location","Personal Training","Online Coaching",
                "Salary Type","Salary","Bank","IFSC","Date Joined"};

        tableModel = new DefaultTableModel(columns,0) {
            @Override public boolean isCellEditable(int r,int c){ return false; }
        };
        trainerTable = new JTable(tableModel);
        trainerTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        rowSorter = new TableRowSorter<>(tableModel);
        trainerTable.setRowSorter(rowSorter);

        JScrollPane scroll = new JScrollPane(trainerTable);
        scroll.setPreferredSize(new Dimension(1200,400));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Reset");
        searchPanel.add(new JLabel("Search by Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(resetBtn);
        panel.add(searchPanel, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        addTrainerBtn = new JButton("Add Trainer");
        updateBtn = new JButton("Update Trainer");
        deleteBtn = new JButton("Delete Trainer");
        exitBtn = new JButton("Exit");
        btnPanel.add(addTrainerBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(exitBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        searchBtn.addActionListener(e -> {
            String text = searchField.getText().trim();
            if (text.isEmpty()) {
                rowSorter.setRowFilter(null);
            } else {
                try {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)"+ Pattern.quote(text), 1));
                } catch (PatternSyntaxException ex) {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)"+ Pattern.quote(text), 1));
                }
            }
        });

        resetBtn.addActionListener(e -> {
            searchField.setText("");
            rowSorter.setRowFilter(null);
        });

        return panel;
    }

    private JPanel createTitledPanel(String title){
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY), title));
        return p;
    }

    private void addTableSelectionListener(){
        trainerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && trainerTable.getSelectedRow() != -1) {
                int viewRow = trainerTable.getSelectedRow();
                int modelRow = trainerTable.convertRowIndexToModel(viewRow);

                currentTrainerId = Integer.parseInt(tableModel.getValueAt(modelRow, 0).toString());
                fullNameField.setText(getString(modelRow,1));
                ageField.setText(getString(modelRow,2));
                contactField.setText(getString(modelRow,3));
                emailField.setText(getString(modelRow,4));
                addressField.setText(getString(modelRow,5));
                emergencyContactField.setText(getString(modelRow,6));
                genderBox.setSelectedItem(tableModel.getValueAt(modelRow,7));
                dateOfBirthField.setText(getString(modelRow,8));
                specializationsField.setText(getString(modelRow,9));
                certificationsField.setText(getString(modelRow,10));
                languagesField.setText(getString(modelRow,11));
                awardsField.setText(getString(modelRow,12));
                experienceField.setText(getString(modelRow,13));
                pastGymField.setText(getString(modelRow,14));
                workingHoursField.setText(getString(modelRow,15));
                workingDaysField.setText(getString(modelRow,16));
                preferredLocationField.setText(getString(modelRow,17));
                personalTrainingCheck.setSelected("Yes".equals(getString(modelRow,18)));
                onlineCoachingCheck.setSelected("Yes".equals(getString(modelRow,19)));
                salaryTypeBox.setSelectedItem(tableModel.getValueAt(modelRow,20));
                salaryField.setText(getString(modelRow,21));
                bankAccountField.setText(getString(modelRow,22));
                ifscField.setText(getString(modelRow,23));
                dateJoinedField.setText(getString(modelRow,24));
            }
        });
    }

    private String getString(int modelRow, int col){
        Object o = tableModel.getValueAt(modelRow,col);
        return o==null? "": o.toString();
    }

    private void loadTrainerData() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT * FROM trainers ORDER BY id";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("full_name"),
                    rs.getObject("age"),
                    rs.getString("contact"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getString("emergency_contact"),
                    rs.getString("gender"),
                    rs.getString("date_of_birth"),
                    rs.getString("specializations"),
                    rs.getString("certifications"),
                    rs.getString("languages"),
                    rs.getString("awards"),
                    rs.getObject("experience"),
                    rs.getString("past_gym"),
                    rs.getString("working_hours"),
                    rs.getString("working_days"),
                    rs.getString("preferred_location"),
                    rs.getBoolean("personal_training") ? "Yes" : "No",
                    rs.getBoolean("online_coaching") ? "Yes" : "No",
                    rs.getString("salary_type"),
                    rs.getObject("salary"),
                    rs.getString("bank_account"),
                    rs.getString("ifsc"),
                    rs.getString("date_joined")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading trainer data: " + e.getMessage());
        }
    }

    private void saveOrUpdateTrainer() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql;
        if (currentTrainerId == -1) {
            // INSERT
            sql = "INSERT INTO trainers (full_name, age, contact, email, address, emergency_contact, gender, date_of_birth, " +
                  "specializations, certifications, languages, awards, experience, past_gym, working_hours, working_days, " +
                  "preferred_location, personal_training, online_coaching, salary_type, salary, bank_account, ifsc, date_joined) " +
                  "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        } else {
            // UPDATE
            sql = "UPDATE trainers SET full_name=?, age=?, contact=?, email=?, address=?, emergency_contact=?, gender=?, date_of_birth=?, " +
                  "specializations=?, certifications=?, languages=?, awards=?, experience=?, past_gym=?, working_hours=?, working_days=?, " +
                  "preferred_location=?, personal_training=?, online_coaching=?, salary_type=?, salary=?, bank_account=?, ifsc=?, date_joined=? " +
                  "WHERE id=?";
        }

        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, fullNameField.getText().trim());
            st.setObject(2, parseIntegerOrNull(ageField.getText()));
            st.setString(3, contactField.getText().trim());
            st.setString(4, emailField.getText().trim());
            st.setString(5, addressField.getText().trim());
            st.setString(6, emergencyContactField.getText().trim());
            st.setString(7, (String) genderBox.getSelectedItem());
            st.setString(8, dateOfBirthField.getText().trim());
            st.setString(9, specializationsField.getText().trim());
            st.setString(10, certificationsField.getText().trim());
            st.setString(11, languagesField.getText().trim());
            st.setString(12, awardsField.getText().trim());
            st.setObject(13, parseIntegerOrNull(experienceField.getText()));
            st.setString(14, pastGymField.getText().trim());
            st.setString(15, workingHoursField.getText().trim());
            st.setString(16, workingDaysField.getText().trim());
            st.setString(17, preferredLocationField.getText().trim());
            st.setBoolean(18, personalTrainingCheck.isSelected());
            st.setBoolean(19, onlineCoachingCheck.isSelected());
            st.setString(20, (String) salaryTypeBox.getSelectedItem());
            st.setObject(21, parseDoubleOrNull(salaryField.getText()));
            st.setString(22, bankAccountField.getText().trim());
            st.setString(23, ifscField.getText().trim());
            st.setString(24, dateJoinedField.getText().trim());

            if (currentTrainerId != -1) {
                st.setInt(25, currentTrainerId);
            }

            int rowsAffected = st.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Trainer " + (currentTrainerId == -1 ? "added" : "updated") + " successfully!");
                loadTrainerData();
                clearForm();
                cardLayout.show(mainPanel, "Display");
            } else {
                JOptionPane.showMessageDialog(this, "Operation failed.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format in Age, Experience, or Salary field.");
        }
    }

    private void deleteTrainer() {
        int viewRow = trainerTable.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a trainer to delete.");
            return;
        }

        int modelRow = trainerTable.convertRowIndexToModel(viewRow);
        int trainerId = (int) tableModel.getValueAt(modelRow, 0);
        String name = getString(modelRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this, "Delete trainer: " + name + "?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "DELETE FROM trainers WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, trainerId);
            int rowsAffected = st.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Trainer deleted successfully.");
                loadTrainerData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete trainer.", "Deletion Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting trainer: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm(){
        currentTrainerId = -1;
        fullNameField.setText(""); ageField.setText(""); contactField.setText(""); emailField.setText("");
        addressField.setText(""); emergencyContactField.setText(""); genderBox.setSelectedIndex(0);
        dateOfBirthField.setText(""); specializationsField.setText(""); certificationsField.setText("");
        languagesField.setText(""); awardsField.setText(""); experienceField.setText(""); pastGymField.setText("");
        workingHoursField.setText(""); workingDaysField.setText(""); preferredLocationField.setText("");
        personalTrainingCheck.setSelected(false); onlineCoachingCheck.setSelected(false);
        salaryTypeBox.setSelectedIndex(0); salaryField.setText(""); bankAccountField.setText(""); ifscField.setText(""); dateJoinedField.setText("");
    }

    private Integer parseIntegerOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Integer.parseInt(s);
    }

    private Double parseDoubleOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Double.parseDouble(s);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == addTrainerBtn) {
            clearForm();
            cardLayout.show(mainPanel, "AddTrainer");
        } else if (src == backBtn) {
            cardLayout.show(mainPanel, "Display");
        } else if (src == clearBtn) {
            clearForm();
        } else if (src == exitBtn) {
            if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        } else if (src == saveBtn) {
            if (fullNameField.getText().trim().isEmpty() || contactField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Full Name and Contact are required!");
                return;
            }

            saveOrUpdateTrainer();
        } else if (src == updateBtn) {
            int viewRow = trainerTable.getSelectedRow();
            if (viewRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a trainer to update.");
                return;
            }
            int modelRow = trainerTable.convertRowIndexToModel(viewRow);
            // The selection listener already populates the form and sets currentTrainerId
            cardLayout.show(mainPanel, "AddTrainer");
        } else if (src == deleteBtn) {
            deleteTrainer();
        }
    }
}