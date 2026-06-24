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

public class PaymentPanel extends BasePanel implements ActionListener {
    
    private JComboBox<String> memberComboBox, planComboBox;
    private JTextField amountField, paymentDateField, dueDateField, transactionIdField;
    private JComboBox<String> paymentMethodBox, statusBox;

    private JButton processBtn, generateReceiptBtn, viewPendingBtn, clearBtn, addPaymentBtn, exitBtn;
    private JButton updateBtn, deleteBtn, backBtn;
    private JTextField searchField;
    private JButton searchBtn, resetBtn;
    private TableRowSorter<DefaultTableModel> rowSorter;

    private JTable paymentTable;
    private DefaultTableModel tableModel;
    private DatabaseConnection dbConnection;

    // Track current transaction id for updates
    private String currentTransactionId = null;

    public PaymentPanel() {
        super();
        dbConnection = new DatabaseConnection();

        JPanel formPanel = createPaymentFormPanel();
        JPanel displayPanel = createPaymentDisplayPanel();

        mainPanel.add(displayPanel, "Display");
        mainPanel.add(formPanel, "Form");

        showPanel("Display");

        // wire buttons
        addPaymentBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        processBtn.addActionListener(this);
        generateReceiptBtn.addActionListener(this);
        viewPendingBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(e -> performSearch());
        resetBtn.addActionListener(e -> { searchField.setText(""); rowSorter.setRowFilter(null); });

        loadPaymentData();
        loadMemberComboBox();
        addTableSelectionListener();
    }

    private JPanel createPaymentFormPanel() {
        JPanel panel = new JPanel(new GridLayout(0,2,10,10));
        panel.setBorder(BorderFactory.createTitledBorder("Process Payment"));

        panel.add(new JLabel("Member:"));
        memberComboBox = new JComboBox<>();
        panel.add(memberComboBox);

        panel.add(new JLabel("Plan:"));
        planComboBox = new JComboBox<>(new String[]{"Standard","Premium","Family","VIP"});
        panel.add(planComboBox);

        panel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        panel.add(new JLabel("Payment Date:"));
        paymentDateField = new JTextField();
        panel.add(paymentDateField);

        panel.add(new JLabel("Due Date:"));
        dueDateField = new JTextField();
        panel.add(dueDateField);

        panel.add(new JLabel("Transaction ID:"));
        transactionIdField = new JTextField();
        panel.add(transactionIdField);

        panel.add(new JLabel("Payment Method:"));
        paymentMethodBox = new JComboBox<>(new String[]{"Cash","Card","UPI","Online"});
        panel.add(paymentMethodBox);

        panel.add(new JLabel("Status:"));
        statusBox = new JComboBox<>(new String[]{"Paid","Pending","Overdue"});
        panel.add(statusBox);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        processBtn = new JButton("Save"); // Save (insert/update)
        generateReceiptBtn = new JButton("Generate Receipt");
        viewPendingBtn = new JButton("View Pending");
        clearBtn = new JButton("Clear");
        backBtn = new JButton("Back");  // back to display
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");

        buttonPanel.add(processBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(generateReceiptBtn);
        buttonPanel.add(viewPendingBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(backBtn);

        JPanel container = new JPanel(new BorderLayout());
        container.add(panel, BorderLayout.CENTER);
        container.add(buttonPanel, BorderLayout.SOUTH);

        // Set current date
        paymentDateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));

        // Add action listener for back button
        backBtn.addActionListener(e -> {
            clearForm();
            showPanel("Display");
        });

        return container;
    }

    private JPanel createPaymentDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        String[] columns = {"Member","Plan","Amount","Payment Date","Due Date","Transaction ID","Method","Status"};
        tableModel = new DefaultTableModel(columns,0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        paymentTable = new JTable(tableModel);
        paymentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // row sorter
        rowSorter = new TableRowSorter<>(tableModel);
        paymentTable.setRowSorter(rowSorter);

        JScrollPane scrollPane = new JScrollPane(paymentTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        resetBtn = new JButton("Reset");
        top.add(new JLabel("Search by Member:"));
        top.add(searchField);
        top.add(searchBtn);
        top.add(resetBtn);
        panel.add(top, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));    
        addPaymentBtn = new JButton("Add Payment");    
        updateBtn = new JButton("Update Payment");
        deleteBtn = new JButton("Delete Payment");
        exitBtn = new JButton("Exit");    
        buttonPanel.add(addPaymentBtn);    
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
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)"+ Pattern.quote(text), 0));
            } catch (PatternSyntaxException ex) {
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)"+ Pattern.quote(text), 0));
            }
        }
    }

    private void loadPaymentData() {
        Connection con = db_connection_or_null();
        if (con == null) return;

        String sql = "SELECT * FROM payments";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);

            while (rs.next()) {
                Object amountObj = rs.getObject("amount");
                String amountStr = amountObj == null ? "" : amountObj.toString();

                Object[] row = {
                    rs.getString("member_name"),
                    rs.getString("plan"),
                    amountStr,
                    rs.getString("payment_date"),
                    rs.getString("due_date"),
                    rs.getString("transaction_id"),
                    rs.getString("payment_method"),
                    rs.getString("status")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    private void loadMemberComboBox() {
        Connection con = db_connection_or_null();
        if (con == null) return;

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

    private void processPaymentSaveOrUpdate() {
        if (memberComboBox == null || memberComboBox.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Please select a member!");
            return;
        }

        Connection con = db_connection_or_null();
        if (con == null) return;

        // If currentTransactionId is null -> insert, else update by transaction_id
        String txId = transactionIdField.getText().trim();
        boolean updating = currentTransactionId != null && !currentTransactionId.isEmpty();

        if (!updating && txId.isEmpty()) {
            // generate a simple transaction id if none provided
            txId = "TX" + System.currentTimeMillis();
            transactionIdField.setText(txId);
        }

        try {
            if (!updating) {
                String sql = "INSERT INTO payments (member_name, plan, amount, payment_date, due_date, transaction_id, payment_method, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement st = con.prepareStatement(sql)) {
                    st.setString(1, (String) memberComboBox.getSelectedItem());
                    st.setString(2, (String) planComboBox.getSelectedItem());
                    String amountTxt = amountField.getText().trim();
                    if (amountTxt.isEmpty()) st.setObject(3, null);
                    else st.setDouble(3, Double.parseDouble(amountTxt));
                    st.setString(4, paymentDateField.getText().trim());
                    st.setString(5, dueDateField.getText().trim());
                    st.setString(6, txId);
                    st.setString(7, (String) paymentMethodBox.getSelectedItem());
                    st.setString(8, (String) statusBox.getSelectedItem());
                    st.executeUpdate();
                }
                JOptionPane.showMessageDialog(this, "Payment processed successfully!");
            } else {
                String sql = "UPDATE payments SET member_name=?, plan=?, amount=?, payment_date=?, due_date=?, payment_method=?, status=? WHERE transaction_id=?";
                try (PreparedStatement st = con.prepareStatement(sql)) {
                    st.setString(1, (String) memberComboBox.getSelectedItem());
                    st.setString(2, (String) planComboBox.getSelectedItem());
                    String amountTxt = amountField.getText().trim();
                    if (amountTxt.isEmpty()) st.setObject(3, null);
                    else st.setDouble(3, Double.parseDouble(amountTxt));
                    st.setString(4, paymentDateField.getText().trim());
                    st.setString(5, dueDateField.getText().trim());
                    st.setString(6, (String) paymentMethodBox.getSelectedItem());
                    st.setString(7, (String) statusBox.getSelectedItem());
                    st.setString(8, currentTransactionId);
                    int rows = st.executeUpdate();
                    if (rows > 0) JOptionPane.showMessageDialog(this, "Payment updated successfully!");
                    else JOptionPane.showMessageDialog(this, "No payment updated (check transaction id).");
                }
            }

            clearForm();
            loadPaymentData();
            showPanel("Display");
            currentTransactionId = null;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error saving payment: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount: " + ex.getMessage());
        }
    }

    private void deletePayment() {
        int selectedRow = paymentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a payment to delete!");
            return;
        }
        int modelRow = paymentTable.convertRowIndexToModel(selectedRow);
        String tx = tableModel.getValueAt(modelRow, 5) == null ? "" : tableModel.getValueAt(modelRow, 5).toString();
        if (tx.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selected payment has no transaction id; can't delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete payment " + tx + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        Connection con = db_connection_or_null();
        if (con == null) return;

        String sql = "DELETE FROM payments WHERE transaction_id=?";
        try (PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, tx);
            int rows = st.executeUpdate();
            if (rows > 0) JOptionPane.showMessageDialog(this, "Payment deleted.");
            else JOptionPane.showMessageDialog(this, "No payment deleted.");
            loadPaymentData();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting payment: " + ex.getMessage());
        }
    }

    private void addTableSelectionListener() {
        paymentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && paymentTable.getSelectedRow() != -1) {
                int viewRow = paymentTable.getSelectedRow();
                int modelRow = paymentTable.convertRowIndexToModel(viewRow);

                memberComboBox.setSelectedItem(getString(modelRow,0));
                planComboBox.setSelectedItem(getString(modelRow,1));
                amountField.setText(getString(modelRow,2));
                paymentDateField.setText(getString(modelRow,3));
                dueDateField.setText(getString(modelRow,4));
                transactionIdField.setText(getString(modelRow,5));
                paymentMethodBox.setSelectedItem(getString(modelRow,6));
                statusBox.setSelectedItem(getString(modelRow,7));

                currentTransactionId = getString(modelRow,5);
            }
        });
    }

    private String getString(int modelRow, int col){
        Object o = tableModel.getValueAt(modelRow,col);
        return o==null? "": o.toString();
    }

    private void clearForm() {
        if (memberComboBox != null && memberComboBox.getItemCount() > 0) memberComboBox.setSelectedIndex(0);
        if (planComboBox != null && planComboBox.getItemCount() > 0) planComboBox.setSelectedIndex(0);
        if (amountField != null) amountField.setText("");
        if (paymentDateField != null) paymentDateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        if (dueDateField != null) dueDateField.setText("");
        if (transactionIdField != null) transactionIdField.setText("");
        if (paymentMethodBox != null && paymentMethodBox.getItemCount() > 0) paymentMethodBox.setSelectedIndex(0);
        if (statusBox != null && statusBox.getItemCount() > 0) statusBox.setSelectedIndex(0);
        currentTransactionId = null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == addPaymentBtn) {
            clearForm();
            showPanel("Form");
        } else if (src == exitBtn) {
            if (JOptionPane.showConfirmDialog(this, "Exit?", "Confirm", 
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                System.exit(0);
        } else if (src == processBtn) {
            processPaymentSaveOrUpdate();
        } else if (src == generateReceiptBtn) {
            generateReceipt();
        } else if (src == viewPendingBtn) {
            viewPendingPayments();
        } else if (src == clearBtn) {
            clearForm();
        } else if (src == updateBtn) {
            // If a row is selected in display, open form populated; otherwise treat as form update
            int viewRow = paymentTable.getSelectedRow();
            if (viewRow == -1) {
                // called from form -> try update DB
                processPaymentSaveOrUpdate();
                return;
            }
            int modelRow = paymentTable.convertRowIndexToModel(viewRow);
            currentTransactionId = getString(modelRow,5);
            // selection listener already populated form fields; show form
            showPanel("Form");
        } else if (src == deleteBtn) {
            deletePayment();
        }
    }

    private void viewPendingPayments() {
        Connection con = db_connection_or_null();
        if (con == null) return;

        String sql = "SELECT * FROM payments WHERE status = 'Pending'";
        try (PreparedStatement st = con.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            tableModel.setRowCount(0);

            while (rs.next()) {
                Object amountObj = rs.getObject("amount");
                String amountStr = amountObj == null ? "" : amountObj.toString();

                Object[] row = {
                    rs.getString("member_name"),
                    rs.getString("plan"),
                    amountStr,
                    rs.getString("payment_date"),
                    rs.getString("due_date"),
                    rs.getString("transaction_id"),
                    rs.getString("payment_method"),
                    rs.getString("status")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading pending payments: " + e.getMessage());
        }
    }

    private void generateReceipt() {
        if (paymentTable == null) {
            JOptionPane.showMessageDialog(this, "No payment table available.");
            return;
        }

        int selectedRow = paymentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a payment to generate receipt!");
            return;
        }

        int modelRow = paymentTable.convertRowIndexToModel(selectedRow);
        String memberName = getString(modelRow, 0);
        String amount = getString(modelRow, 2);
        String paymentDate = getString(modelRow, 3);
        String transactionId = getString(modelRow, 5);
        
        String receipt = "=== GYM PAYMENT RECEIPT ===\n" +
                        "Member: " + memberName + "\n" +
                        "Amount: $" + amount + "\n" +
                        "Payment Date: " + paymentDate + "\n" +
                        "Transaction ID: " + transactionId + "\n" +
                        "Thank you for your payment!";
        
        JTextArea ta = new JTextArea(receipt);
        ta.setEditable(false);
        JScrollPane sp = new JScrollPane(ta);
        JOptionPane.showMessageDialog(this, sp, "Payment Receipt", JOptionPane.INFORMATION_MESSAGE);
    }

    // small helper to get connection with single check
    private Connection db_connection_or_null() {
        Connection con = dbConnection.getConnection();
        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not available.");
            return null;
        }
        return con;
    }

    public JComboBox<String> getMemberComboBox() { return memberComboBox; }
    public JComboBox<String> getPlanComboBox() { return planComboBox; }
    public JTextField getAmountField() { return amountField; }
    public JTextField getPaymentDateField() { return paymentDateField; }
    public JTextField getDueDateField() { return dueDateField; }
    public JTextField getTransactionIdField() { return transactionIdField; }
    public JComboBox<String> getPaymentMethodBox() { return paymentMethodBox; }
    public JComboBox<String> getStatusBox() { return statusBox; }
    public JButton getProcessBtn() { return processBtn; }
    public JButton getGenerateReceiptBtn() { return generateReceiptBtn; }
    public JButton getViewPendingBtn() { return viewPendingBtn; }
    public JButton getClearBtn() { return clearBtn; }
    public JTable getPaymentTable() { return paymentTable; }
}