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

public class EquipmentPanel extends BasePanel implements ActionListener {

    // Form fields
    private JTextField nameField, brandField, modelField, serialField, costField;
    private JComboBox<String> categoryBox, statusBox, conditionBox, locationBox;
    private JTextField purchaseDateField, lastMaintenanceField, nextMaintenanceField;
    private JTextField supplierField, warrantyField;
    private JTextArea usageInstructionsField, notesField;

    private JButton saveBtn, clearBtn, backBtn;

    // Table
    private JTable equipmentTable;
    private DefaultTableModel tableModel;
    private JButton addEquipmentBtn, exitBtn, updateBtn, deleteBtn;

    // Search
    private JTextField searchField;
    private JButton searchBtn;
    private TableRowSorter<DefaultTableModel> rowSorter;

    // id for updates
    private int currentEquipmentId = -1;

    // Database
    private DatabaseConnection dbConnection;

    public EquipmentPanel() {
        super();
        dbConnection = new DatabaseConnection();

        JPanel addPanel = createAddEquipmentPanel();
        JPanel displayPanel = createDisplayPanel();

        mainPanel.add(displayPanel, "Display");
        mainPanel.add(addPanel, "Form");

        showPanel("Display");

        // wire buttons
        addEquipmentBtn.addActionListener(this);
        backBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        // searchBtn wired in createDisplayPanel

        addTableSelectionListener();
        loadEquipmentData();
    }

    private JPanel createAddEquipmentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel form = new JPanel(new GridLayout(0,2,8,8));
        form.add(new JLabel("Name:")); nameField = new JTextField(); form.add(nameField);
        form.add(new JLabel("Brand:")); brandField = new JTextField(); form.add(brandField);
        form.add(new JLabel("Model:")); modelField = new JTextField(); form.add(modelField);
        form.add(new JLabel("Serial Number:")); serialField = new JTextField(); form.add(serialField);
        form.add(new JLabel("Cost:")); costField = new JTextField(); form.add(costField);

        form.add(new JLabel("Category:")); categoryBox = new JComboBox<>(new String[]{"Cardio","Strength","Flexibility","Other"}); form.add(categoryBox);
        form.add(new JLabel("Status:")); statusBox = new JComboBox<>(new String[]{"Available","In Use","Out of Service"}); form.add(statusBox);
        form.add(new JLabel("Condition:")); conditionBox = new JComboBox<>(new String[]{"New","Good","Fair","Poor"}); form.add(conditionBox);
        form.add(new JLabel("Location:")); locationBox = new JComboBox<>(new String[]{"Gym Floor","Storage","Locker Room"}); form.add(locationBox);

        form.add(new JLabel("Purchase Date:")); purchaseDateField = new JTextField(); form.add(purchaseDateField);
        form.add(new JLabel("Last Maintenance:")); lastMaintenanceField = new JTextField(); form.add(lastMaintenanceField);
        form.add(new JLabel("Next Maintenance:")); nextMaintenanceField = new JTextField(); form.add(nextMaintenanceField);

        form.add(new JLabel("Supplier:")); supplierField = new JTextField(); form.add(supplierField);
        form.add(new JLabel("Warranty:")); warrantyField = new JTextField(); form.add(warrantyField);
        form.add(new JLabel("Usage Instructions:")); usageInstructionsField = new JTextArea(3,1); form.add(new JScrollPane(usageInstructionsField));
        form.add(new JLabel("Notes:")); notesField = new JTextArea(3,1); form.add(new JScrollPane(notesField));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        saveBtn = new JButton("Save");
        clearBtn = new JButton("Clear");
        backBtn = new JButton("Back");
        buttonPanel.add(saveBtn); buttonPanel.add(clearBtn); buttonPanel.add(backBtn);

        panel.add(form, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        String[] columns = {"ID","Name","Brand","Model","Serial","Cost","Category","Status","Condition","Location",
                "Purchase Date","Last Maintenance","Next Maintenance","Supplier","Warranty","Usage","Notes"};

        tableModel = new DefaultTableModel(columns,0) {
            @Override public boolean isCellEditable(int r,int c){ return false; }
        };

        equipmentTable = new JTable(tableModel);
        equipmentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        rowSorter = new TableRowSorter<>(tableModel);
        equipmentTable.setRowSorter(rowSorter);

        JScrollPane scroll = new JScrollPane(equipmentTable);
        scroll.setPreferredSize(new Dimension(1100,400));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        JButton resetBtn = new JButton("Reset");
        top.add(new JLabel("Search by Name:")); top.add(searchField); top.add(searchBtn); top.add(resetBtn);
        panel.add(top, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        addEquipmentBtn = new JButton("Add Equipment");
        updateBtn = new JButton("Update Equipment");
        deleteBtn = new JButton("Delete Equipment");
        exitBtn = new JButton("Exit");
        btnPanel.add(addEquipmentBtn); btnPanel.add(updateBtn); btnPanel.add(deleteBtn); btnPanel.add(exitBtn);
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

    private void addTableSelectionListener(){
        equipmentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && equipmentTable.getSelectedRow() != -1) {
                int viewRow = equipmentTable.getSelectedRow();
                int modelRow = equipmentTable.convertRowIndexToModel(viewRow);

                Object idObj = tableModel.getValueAt(modelRow, 0);
                if (idObj == null) return; // Should not happen with DB data

                currentEquipmentId = (int) idObj;
                nameField.setText(getString(modelRow,1));
                brandField.setText(getString(modelRow,2));
                modelField.setText(getString(modelRow,3));
                serialField.setText(getString(modelRow,4));
                costField.setText(getString(modelRow,5));
                categoryBox.setSelectedItem(tableModel.getValueAt(modelRow,6));
                statusBox.setSelectedItem(tableModel.getValueAt(modelRow,7));
                conditionBox.setSelectedItem(tableModel.getValueAt(modelRow,8));
                locationBox.setSelectedItem(tableModel.getValueAt(modelRow,9));
                purchaseDateField.setText(getString(modelRow,10));
                lastMaintenanceField.setText(getString(modelRow,11));
                nextMaintenanceField.setText(getString(modelRow,12));
                supplierField.setText(getString(modelRow,13));
                warrantyField.setText(getString(modelRow,14));
                usageInstructionsField.setText(getString(modelRow,15));
                notesField.setText(getString(modelRow,16));
            }
        });
    }

    private String getString(int modelRow, int col){
        Object o = tableModel.getValueAt(modelRow,col);
        return o==null? "": o.toString();
    }

    private void loadEquipmentData() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql = "SELECT * FROM equipment ORDER BY id";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getString("serial_number"),
                    rs.getObject("cost"),
                    rs.getString("category"),
                    rs.getString("status"),
                    rs.getString("condition"),
                    rs.getString("location"),
                    rs.getString("purchase_date"),
                    rs.getString("last_maintenance"),
                    rs.getString("next_maintenance"),
                    rs.getString("supplier"),
                    rs.getString("warranty"),
                    rs.getString("usage_instructions"),
                    rs.getString("notes")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading equipment data: " + e.getMessage());
        }
    }

    private void saveOrUpdateEquipment() {
        if (nameField.getText().trim().isEmpty() || serialField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Serial Number are required!");
            return;
        }

        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return;
        }

        String sql;
        if (currentEquipmentId == -1) {
            sql = "INSERT INTO equipment (name, brand, model, serial_number, cost, category, status, `condition`, location, " +
                  "purchase_date, last_maintenance, next_maintenance, supplier, warranty, usage_instructions, notes) " +
                  "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        } else {
            sql = "UPDATE equipment SET name=?, brand=?, model=?, serial_number=?, cost=?, category=?, status=?, `condition`=?, location=?, " +
                  "purchase_date=?, last_maintenance=?, next_maintenance=?, supplier=?, warranty=?, usage_instructions=?, notes=? WHERE id=?";
        }

        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, nameField.getText().trim());
            st.setString(2, brandField.getText().trim());
            st.setString(3, modelField.getText().trim());
            st.setString(4, serialField.getText().trim());
            st.setObject(5, parseDoubleOrNull(costField.getText()));
            st.setString(6, (String) categoryBox.getSelectedItem());
            st.setString(7, (String) statusBox.getSelectedItem());
            st.setString(8, (String) conditionBox.getSelectedItem());
            st.setString(9, (String) locationBox.getSelectedItem());
            st.setString(10, purchaseDateField.getText().trim());
            st.setString(11, lastMaintenanceField.getText().trim());
            st.setString(12, nextMaintenanceField.getText().trim());
            st.setString(13, supplierField.getText().trim());
            st.setString(14, warrantyField.getText().trim());
            st.setString(15, usageInstructionsField.getText().trim());
            st.setString(16, notesField.getText().trim());

            if (currentEquipmentId != -1) {
                st.setInt(17, currentEquipmentId);
            }

            st.executeUpdate();
            JOptionPane.showMessageDialog(this, "Equipment " + (currentEquipmentId == -1 ? "added" : "updated") + " successfully!");

            clearForm();
            loadEquipmentData();
            showPanel("Display");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number format in Cost field.");
        }
    }

    private void deleteEquipment() {
        int viewRow = equipmentTable.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Select equipment to delete.");
            return;
        }
        int modelRow = equipmentTable.convertRowIndexToModel(viewRow);
        int equipmentId = (int) tableModel.getValueAt(modelRow, 0);
        String name = getString(modelRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this, "Delete equipment: " + name + "?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Database deletion logic here...
    }

    private void clearForm(){
        currentEquipmentId = -1;
        nameField.setText(""); brandField.setText(""); modelField.setText(""); serialField.setText(""); costField.setText("");
        categoryBox.setSelectedIndex(0); statusBox.setSelectedIndex(0); conditionBox.setSelectedIndex(0); locationBox.setSelectedIndex(0);
        purchaseDateField.setText(""); lastMaintenanceField.setText(""); nextMaintenanceField.setText("");
        supplierField.setText(""); warrantyField.setText(""); usageInstructionsField.setText(""); notesField.setText("");
    }

    private Double parseDoubleOrNull(String s) {
        s = s == null ? "" : s.trim();
        return s.isEmpty() ? null : Double.parseDouble(s);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == addEquipmentBtn) {
            clearForm();
            showPanel("Form");
        } else if (src == backBtn) {
            showPanel("Display");
        } else if (src == clearBtn) {
            clearForm();
        } else if (src == exitBtn) {
            if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        } else if (src == saveBtn) {
            saveOrUpdateEquipment();
        } else if (src == updateBtn) {
            int viewRow = equipmentTable.getSelectedRow();
            if (viewRow == -1) {
                JOptionPane.showMessageDialog(this, "Select equipment to update.");
                return;
            }
            // Selection listener already populated the form
            showPanel("Form");
        } else if (src == deleteBtn) {
            deleteEquipment();
        }
    }
}