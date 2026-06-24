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

public class AttendancePanel extends BasePanel implements ActionListener {
    
    private JComboBox<String> memberComboBox;
    private JTextField dateField, checkInField, checkOutField;
    private JComboBox<String> statusBox;
    private JTextArea notesField;

    // Form buttons
    private JButton saveBtn, clearBtn, backBtn;

    // Display buttons
    private JButton addAttendanceBtn, updateBtn, deleteBtn, viewReportBtn, exitBtn;

    private JTable attendanceTable;
    private DefaultTableModel tableModel;
    private DatabaseConnection dbConnection;
    private TableRowSorter<DefaultTableModel> rowSorter;
    private JTextField searchField;

    private int currentAttendanceId = -1; // To track record for updates

    public AttendancePanel() {
        super();
        dbConnection = new DatabaseConnection();

        JPanel formPanel = createAttendanceFormPanel();
        JPanel displayPanel = createAttendanceDisplayPanel();

        mainPanel.add(displayPanel, "Display");
        mainPanel.add(formPanel, "Form");

        showPanel("Display");

        if (dateField != null) {
            dateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        }

        // Wire up listeners
        addAttendanceBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        viewReportBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        backBtn.addActionListener(this);

        loadAttendanceData();
        loadMemberComboBox();
    }

    private JPanel createAttendanceFormPanel() {
        JPanel panel = new JPanel(new GridLayout(0,2,10,10));
        panel.setBorder(BorderFactory.createTitledBorder("Mark Attendance"));

        panel.add(new JLabel("Member:"));
        memberComboBox = new JComboBox<>();
        panel.add(memberComboBox);

        panel.add(new JLabel("Date:"));
        dateField = new JTextField();
        panel.add(dateField);

        panel.add(new JLabel("Check-in Time:"));
        checkInField = new JTextField();
        panel.add(checkInField);

        panel.add(new JLabel("Check-out Time:"));
        checkOutField = new JTextField();
        panel.add(checkOutField);

        panel.add(new JLabel("Status:"));
        statusBox = new JComboBox<>(new String[]{"Present","Absent","Late","Leave"});
        panel.add(statusBox);

        panel.add(new JLabel("Notes:"));
        notesField = new JTextArea(3,1);
        panel.add(new JScrollPane(notesField));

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

    private JPanel createAttendanceDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        String[] columns = {"ID", "Member","Date","Check-in","Check-out","Status","Notes"};
        tableModel = new DefaultTableModel(columns,0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        attendanceTable = new JTable(tableModel);
        attendanceTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        rowSorter = new TableRowSorter<>(tableModel);
        attendanceTable.setRowSorter(rowSorter);

        JScrollPane scrollPane = new JScrollPane(attendanceTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Reset");
        searchPanel.add(new JLabel("Search by Member:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(resetBtn);
        panel.add(searchPanel, BorderLayout.NORTH);

        searchBtn.addActionListener(e -> performSearch());
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            rowSorter.setRowFilter(null);
        });

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        addAttendanceBtn = new JButton("Add Attendance");
        updateBtn = new JButton("Update Attendance");
        deleteBtn = new JButton("Delete Attendance");
        viewReportBtn = new JButton("View Report");
        exitBtn = new JButton("Exit");
        buttonPanel.add(addAttendanceBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(viewReportBtn);
        buttonPanel.add(exitBtn);    
        panel.add(buttonPanel, BorderLayout.SOUTH);    

        return panel;
    }

    private void loadAttendanceData() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT * FROM attendance ORDER BY attendance_date DESC, check_in_time DESC";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("member_name"),
                    rs.getString("attendance_date"),
                    rs.getString("check_in_time"),
                    rs.getString("check_out_time"),
                    rs.getString("status"),
                    rs.getString("notes")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    private void performSearch() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            rowSorter.setRowFilter(null);
        } else {
            try {
                // Search on Member name column (index 1)
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(text), 1));
            } catch (PatternSyntaxException pse) {
                // Fallback for invalid regex
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(text), 1));
            }
        }
    }

    private void loadMemberComboBox() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT name FROM members";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            
            memberComboBox.removeAllItems();
            memberComboBox.addItem("Select Member");
            
            while (rs.next()) {
                memberComboBox.addItem(rs.getString("name"));
            }

            memberComboBox.setSelectedIndex(0);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading members: " + e.getMessage());
        }
    }

    private void saveOrUpdateAttendance() {
        if (memberComboBox == null || memberComboBox.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Please select a member!");
            return;
        }

        String memberName = (String) memberComboBox.getSelectedItem();
        String date = dateField.getText();
        String checkIn = checkInField.getText();
        String checkOut = checkOutField.getText();
        String status = (String) statusBox.getSelectedItem();
        String notes = notesField.getText();

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        // If currentAttendanceId is -1, it's a new record (INSERT)
        if (currentAttendanceId == -1) {
            String sql = "INSERT INTO attendance (member_name, attendance_date, check_in_time, " +
                         "check_out_time, status, notes) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement st = con.prepareStatement(sql)) {
                st.setString(1, memberName);
                st.setString(2, date);
                st.setString(3, checkIn);
                st.setString(4, checkOut);
                st.setString(5, status);
                st.setString(6, notes);
                st.executeUpdate();
                JOptionPane.showMessageDialog(this, "Attendance added successfully!");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error adding attendance: " + e.getMessage());
                return;
            }
        } else { // Otherwise, it's an existing record (UPDATE)
            String sql = "UPDATE attendance SET member_name=?, attendance_date=?, check_in_time=?, " +
                         "check_out_time=?, status=?, notes=? WHERE id=?";
            try (PreparedStatement st = con.prepareStatement(sql)) {
                st.setString(1, memberName);
                st.setString(2, date);
                st.setString(3, checkIn);
                st.setString(4, checkOut);
                st.setString(5, status);
                st.setString(6, notes);
                st.setInt(7, currentAttendanceId);
                int rowsAffected = st.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Attendance updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update attendance record.", "Update Failed", JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error updating attendance: " + e.getMessage());
                return;
            }
        }

        clearForm();
        loadAttendanceData();
        showPanel("Display");
    }

    private void deleteAttendance() {
        int selectedRow = attendanceTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a record to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this attendance record?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int modelRow = attendanceTable.convertRowIndexToModel(selectedRow);
        int attendanceId = (int) tableModel.getValueAt(modelRow, 0);

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "DELETE FROM attendance WHERE id = ?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setInt(1, attendanceId);
            int rowsAffected = st.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Record deleted successfully.");
                loadAttendanceData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete the record.", "Deletion Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting record: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateFormForUpdate() {
        int selectedRow = attendanceTable.getSelectedRow();
        if (selectedRow != -1) {
            int modelRow = attendanceTable.convertRowIndexToModel(selectedRow);
            currentAttendanceId = (int) tableModel.getValueAt(modelRow, 0);
            memberComboBox.setSelectedItem(tableModel.getValueAt(modelRow, 1));
            dateField.setText((String) tableModel.getValueAt(modelRow, 2));
            checkInField.setText((String) tableModel.getValueAt(modelRow, 3));
            checkOutField.setText((String) tableModel.getValueAt(modelRow, 4));
            statusBox.setSelectedItem(tableModel.getValueAt(modelRow, 5));
            notesField.setText((String) tableModel.getValueAt(modelRow, 6));

            showPanel("Form");
        }
    }

    private void viewReport() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT member_name, COUNT(*) as total_days, " +
                    "SUM(CASE WHEN status = 'Present' THEN 1 ELSE 0 END) as present_days " +
                    "FROM attendance GROUP BY member_name";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            
            StringBuilder report = new StringBuilder();
            report.append("=== ATTENDANCE REPORT ===\n\n");
            
            while (rs.next()) {
                int total = rs.getInt("total_days");
                int present = rs.getInt("present_days");
                double rate = (total > 0) ? ((double) present / total * 100.0) : 0.0;

                report.append("Member: ").append(rs.getString("member_name")).append("\n");
                report.append("Total Days: ").append(total).append("\n");
                report.append("Present Days: ").append(present).append("\n");
                report.append("Absent Days: ").append(total - present).append("\n");
                report.append("Attendance Rate: ").append(String.format("%.2f", rate)).append("%\n\n");
            }
            
            JTextArea textArea = new JTextArea(20, 50);
            textArea.setText(report.toString());
            textArea.setEditable(false);
            
            JScrollPane scrollPane = new JScrollPane(textArea);
            JOptionPane.showMessageDialog(this, scrollPane, "Attendance Report", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage());
        }
    }

    private void clearForm() {
        if (memberComboBox != null && memberComboBox.getItemCount() > 0) memberComboBox.setSelectedIndex(0);
        if (dateField != null) dateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        if (checkInField != null) checkInField.setText("");
        if (checkOutField != null) checkOutField.setText("");
        if (statusBox != null && statusBox.getItemCount() > 0) statusBox.setSelectedIndex(0);
        if (notesField != null) notesField.setText("");
        currentAttendanceId = -1; // Reset ID for next operation
    }

    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == exitBtn) {
            if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm", 
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        } else if (src == addAttendanceBtn) {
            clearForm();
            showPanel("Form");
        } else if (src == updateBtn) {
            int selectedRow = attendanceTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a record to update.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            populateFormForUpdate();
        } else if (src == deleteBtn) {
            deleteAttendance();
        } else if (src == saveBtn) {
            saveOrUpdateAttendance();
        } else if (src == viewReportBtn) {
            viewReport();
        } else if (src == clearBtn) {
            clearForm();
        } else if (src == backBtn) {
            showPanel("Display");
        }
    }

    public JComboBox<String> getMemberComboBox() { return memberComboBox; }
    public JTextField getDateField() { return dateField; }
    public JTextField getCheckInField() { return checkInField; }
    public JTextField getCheckOutField() { return checkOutField; }
    public JComboBox<String> getStatusBox() { return statusBox; }
    public JTextArea getNotesField() { return notesField; }
    public JButton getSaveBtn() { return saveBtn; }
    public JButton getViewReportBtn() { return viewReportBtn; }
    public JButton getClearBtn() { return clearBtn; }
    public JTable getAttendanceTable() { return attendanceTable; }
}