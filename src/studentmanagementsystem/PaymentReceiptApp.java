package studentmanagementsystem;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.Date;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.table.DefaultTableCellRenderer;
public class PaymentReceiptApp extends JFrame {

    private JTextField receiptNoField, studentNameField, centerField, totalAmountField, paidAmountField, balanceField, receivedByField, courseField, mobileField, emailField;
    private JComboBox<String> paymentComboBox;
    private Font customFont;
    private Font receiptFont;
    private JDateChooser dateChooser;

    public PaymentReceiptApp() {
        try {
            customFont = new Font("Arial", Font.BOLD, 17);
            receiptFont = new Font("Poppins", Font.PLAIN, 17); 
        } catch (Exception e) {
            e.printStackTrace(); 
            customFont = new Font("Arial", Font.BOLD, 17);
            receiptFont = new Font("Poppins", Font.PLAIN, 17);
        }

        // Set up frame
        setTitle("School Management System/Fee Report");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(430, 710); 
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        getContentPane().setBackground(new Color(135, 206, 235)); 

        try {
            ImageIcon icon = new ImageIcon(this.getClass().getResource("/studentmanagementsystem/image/education1.png"));
            if (icon != null) {
                this.setIconImage(icon.getImage());
            } else {
                System.err.println("Error: Icon resource not found");
            }
        } catch (Exception ex) {
            System.err.println("Error loading icon: " + ex.getMessage());
        }
        
        ImageIcon originalLogoIcon = new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png"));
        Image scaledLogoImage = originalLogoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon scaledLogoIcon = new ImageIcon(scaledLogoImage);

        JLabel logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(10, -25, 150, 150);
        add(logoLabel);

        JLabel titleLabel = new JLabel("FEES RECEIPT");
        titleLabel.setFont(customFont);
        titleLabel.setBounds(180, 10, 1000, 30);
        add(titleLabel);

        JLabel schoolLabel = new JLabel("KR IT EDUCATION");
        schoolLabel.setFont(customFont.deriveFont(Font.BOLD, 16));
        schoolLabel.setBounds(170, 40, 1000, 30);
        add(schoolLabel);

        JLabel addressLabel = new JLabel("P.O. Box 17, Entebbe");
        addressLabel.setFont(customFont.deriveFont(Font.PLAIN, 16));
        addressLabel.setBounds(170, 70, 1000, 30);
        add(addressLabel);

        JLabel receiptNoLabel = new JLabel("Receipt No.:");
        receiptNoLabel.setFont(customFont);
        receiptNoLabel.setBounds(20, 120, 100, 30);
        add(receiptNoLabel);

        receiptNoField = new JTextField();
        receiptNoField.setFont(customFont);
        receiptNoField.setBounds(180, 120, 200, 30);
        add(receiptNoField);

        JLabel studentNameLabel = new JLabel("Student Name:");
        studentNameLabel.setFont(customFont);
        studentNameLabel.setBounds(20, 160, 120, 30); // Width = 120, Height = 30
        add(studentNameLabel);

        studentNameField = new JTextField();
        studentNameField.setFont(customFont);
        studentNameField.setBounds(180, 160, 200, 30); // Width = 200, Height = 30
        add(studentNameField);

        JLabel centerLabel = new JLabel("Center:");
        centerLabel.setFont(customFont);
        centerLabel.setBounds(20, 200, 100, 30); // Width = 100, Height = 30
        add(centerLabel);

        centerField = new JTextField();
        centerField.setFont(customFont);
        centerField.setBounds(180, 200, 200, 30); // Width = 200, Height = 30
        add(centerField);

        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setFont(customFont);
        dateLabel.setBounds(20, 240, 100, 30); // Width = 100, Height = 30
        add(dateLabel);

        dateChooser = new JDateChooser();
        dateChooser.setFont(customFont);
        dateChooser.setBounds(180, 240, 200, 30); // Width = 200, Height = 30
        add(dateChooser);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setFont(customFont);
        courseLabel.setBounds(20, 280, 100, 30); // Width = 100, Height = 30
        add(courseLabel);

        courseField = new JTextField();
        courseField.setFont(customFont);
        courseField.setBounds(180, 280, 200, 30); // Width = 200, Height = 30
        add(courseField);

        JLabel mobileLabel = new JLabel("Mobile No.:");
        mobileLabel.setFont(customFont);
        mobileLabel.setBounds(20, 320, 100, 30); // Width = 100, Height = 30
        add(mobileLabel);

        mobileField = new JTextField();
        mobileField.setFont(customFont);
        mobileField.setBounds(180, 320, 200, 30); // Width = 200, Height = 30
        add(mobileField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(customFont);
        emailLabel.setBounds(20, 360, 100, 30); // Width = 100, Height = 30
        add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(customFont);
        emailField.setBounds(180, 360, 200, 30); // Width = 200, Height = 30
        add(emailField);

        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setFont(customFont);
        paymentLabel.setBounds(20, 400, 150, 30);
        add(paymentLabel);

        paymentComboBox = new JComboBox<>(new String[]{"Select Payment Method", "Cash", "Cheque", "Net Banking"});
        paymentComboBox.setFont(customFont);
        paymentComboBox.setBounds(180, 400, 200, 30);
        add(paymentComboBox);

        JLabel totalAmountLabel = new JLabel("Total Amount:");
        totalAmountLabel.setFont(customFont);
        totalAmountLabel.setBounds(20, 440, 150, 30); 
        add(totalAmountLabel);

        totalAmountField = new JTextField();
        totalAmountField.setFont(customFont);
        totalAmountField.setBounds(180, 440, 200, 30); 
        ((AbstractDocument) totalAmountField.getDocument()).setDocumentFilter(new NumericDocumentFilter());
        totalAmountField.getDocument().addDocumentListener(new AmountFieldListener());
        add(totalAmountField);

        JLabel paidAmountLabel = new JLabel("Paid Amount:");
        paidAmountLabel.setFont(customFont);
        paidAmountLabel.setBounds(20, 480, 150, 30);
        add(paidAmountLabel);

        paidAmountField = new JTextField();
        paidAmountField.setFont(customFont);
        paidAmountField.setBounds(180, 480, 200, 30);
        ((AbstractDocument) paidAmountField.getDocument()).setDocumentFilter(new NumericDocumentFilter());
        paidAmountField.getDocument().addDocumentListener(new AmountFieldListener());
        add(paidAmountField);

        JLabel balanceLabel = new JLabel("Balance:");
        balanceLabel.setFont(customFont);
        balanceLabel.setBounds(20, 520, 150, 30);
        add(balanceLabel);

        balanceField = new JTextField();
        balanceField.setFont(customFont);
        balanceField.setBounds(180, 520, 200, 30);
        balanceField.setEditable(false);
        add(balanceField);

        JLabel receivedByLabel = new JLabel("Received By:");
        receivedByLabel.setFont(customFont);
        receivedByLabel.setBounds(20, 560, 150, 30);
        add(receivedByLabel);

        receivedByField = new JTextField();
        receivedByField.setFont(customFont);
        receivedByField.setBounds(180, 560, 200, 30);
        add(receivedByField);

        JButton saveButton = new JButton("Save Receipt");
        saveButton.setFont(customFont);
        saveButton.setBounds(225, 620, 150, 40);
        add(saveButton);

        JButton displayButton = new JButton("Display");
        displayButton.setFont(customFont);
        displayButton.setBounds(50, 620, 150, 40);
        add(displayButton);

        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               display();
            }
        });

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveReceiptToDatabase();
            }
        });

        receiptNoField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                fetchStudentData();
            }
        });

        setVisible(true);
    }

    private class NumericDocumentFilter extends DocumentFilter {
        @Override
        public void insertString(DocumentFilter.FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string == null) {
                return;
            }

            if (string.matches("[0-9]*")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(DocumentFilter.FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (text == null) {
                return;
            }

            if (text.matches("[0-9]*")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }

    private class AmountFieldListener implements DocumentListener {
        @Override
        public void insertUpdate(DocumentEvent e) {
            calculateBalance();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            calculateBalance();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            calculateBalance();
        }
    }

    private void calculateBalance() {
        try {
            double totalAmount = Double.parseDouble(totalAmountField.getText());
            double paidAmount = Double.parseDouble(paidAmountField.getText());
            double balance = totalAmount - paidAmount;
            balanceField.setText(String.format("%.2f", balance));
        } catch (NumberFormatException e) {
            balanceField.setText("");
        }
    }

    private void fetchStudentData() {
        String receiptNo = receiptNoField.getText();

        if (receiptNo.isEmpty()) {
            studentNameField.setText("");
            centerField.setText("");
            courseField.setText("");
            mobileField.setText("");
            emailField.setText("");
            return;
        }

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT name, center, course, contact, email FROM students WHERE id = ?")) {

            preparedStatement.setString(1, receiptNo);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    studentNameField.setText(resultSet.getString("name"));
                    centerField.setText(resultSet.getString("center"));
                    courseField.setText(resultSet.getString("course"));
                    mobileField.setText(resultSet.getString("contact"));
                    emailField.setText(resultSet.getString("email"));
                } else {
                    studentNameField.setText("");
                    centerField.setText("");
                    courseField.setText("");
                    mobileField.setText("");
                    emailField.setText("");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching student data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveReceiptToDatabase() {
    String receiptNo = receiptNoField.getText();
    String studentName = studentNameField.getText();
    String center = centerField.getText();
    String course = courseField.getText();
    String contact = mobileField.getText();
    String email = emailField.getText();
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    String date = dateFormat.format(dateChooser.getDate());
    String totalAmount = totalAmountField.getText();
    String paidAmount = paidAmountField.getText();
    String balance = balanceField.getText();
    String receivedBy = receivedByField.getText();
    String paymentMethod = (String) paymentComboBox.getSelectedItem();

    // Validate input fields
    if (receiptNo.isEmpty() || studentName.isEmpty() || center.isEmpty() || date.isEmpty() || totalAmount.isEmpty() || paidAmount.isEmpty() || receivedBy.isEmpty() || paymentMethod == null || paymentMethod.equals("Select Payment Method")) { 
        JOptionPane.showMessageDialog(this, "Please fill all fields and select a payment method.", "Input Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Check if receipt number already exists
    try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
         PreparedStatement checkStatement = connection.prepareStatement("SELECT COUNT(*) FROM payment_receipts WHERE receipt_no = ?")) {
        
        checkStatement.setString(1, receiptNo);
        ResultSet resultSet = checkStatement.executeQuery();
        
        if (resultSet.next() && resultSet.getInt(1) > 0) {
            JOptionPane.showMessageDialog(this, "Details already exist for this receipt number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error checking receipt: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        return; // Stop further processing if there was an error
    }

    // Proceed to save the receipt
    try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
         PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO payment_receipts (receipt_no, student_name, center, course, contact, email, date, total_amount, paid_amount, balance, received_by, payment_method) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {

        preparedStatement.setString(1, receiptNo);
        preparedStatement.setString(2, studentName);
        preparedStatement.setString(3, center);
        preparedStatement.setString(4, course);
        preparedStatement.setString(5, contact);
        preparedStatement.setString(6, email);
        preparedStatement.setString(7, date);
        preparedStatement.setString(8, totalAmount);
        preparedStatement.setString(9, paidAmount);
        preparedStatement.setString(10, balance);
        preparedStatement.setString(11, receivedBy);
        preparedStatement.setString(12, paymentMethod);

        int rowsAffected = preparedStatement.executeUpdate();
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Receipt saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save the receipt.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error saving receipt: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}

    private void printReceipt() {
        JOptionPane.showMessageDialog(this, "Print functionality not yet implemented.", "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    
     public void display() {
    JTable displayTable = new JTable();
    JDateChooser dateChooser = new JDateChooser();
    JTextField nameField = new JTextField();
    JButton searchByDateButton = new JButton("Search by Date");
    JButton searchByNameButton = new JButton("Search by Text");
    JButton refreshButton = new JButton("Refresh");
    JButton downloadButton = new JButton("Download"); 
    JButton updateButton = new JButton("Update");
    JButton deleteButton = new JButton("Delete"); // Add the Delete button

    nameField.setPreferredSize(new Dimension(200, 30));
    dateChooser.setDateFormatString("yyyy-MM-dd");
    dateChooser.setPreferredSize(new Dimension(150, 30));

    searchByDateButton.addActionListener(e -> displayData(displayTable, dateChooser, null));
    searchByNameButton.addActionListener(e -> {
        String searchText = nameField.getText().trim();
        displayData(displayTable, null, searchText);
    });
    refreshButton.addActionListener(e -> {
        dateChooser.setDate(new Date());
        nameField.setText("");
        displayData(displayTable, null, null);
    });
    downloadButton.addActionListener(e -> {
        // Implement download functionality here
    });
    
    // Update button action
    updateButton.addActionListener(e -> { 
        int selectedRow = displayTable.getSelectedRow();
        if (selectedRow != -1) {
            String receiptNo = displayTable.getValueAt(selectedRow, 0).toString();
            String currentTotalAmount = displayTable.getValueAt(selectedRow, 8).toString();
            String currentPaidAmount = displayTable.getValueAt(selectedRow, 9).toString();
            String currentBalance = displayTable.getValueAt(selectedRow, 10).toString();
            String currentReceivedBy = displayTable.getValueAt(selectedRow, 11).toString();
            String currentDate = displayTable.getValueAt(selectedRow, 3).toString();
            updateDialog(receiptNo, currentTotalAmount, currentPaidAmount, currentBalance, currentReceivedBy, currentDate, displayTable);
        } else {
            JOptionPane.showMessageDialog(null, "Please select a row to update.", "Update Error", JOptionPane.WARNING_MESSAGE);
        }
    });

    // Delete button action
    deleteButton.addActionListener(e -> {
        int selectedRow = displayTable.getSelectedRow();
        if (selectedRow != -1) {
            String receiptNo = displayTable.getValueAt(selectedRow, 0).toString();
            int confirmation = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this entry?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                // Call method to delete the entry from the database
                deleteEntry(receiptNo, displayTable);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please select a row to delete.", "Delete Error", JOptionPane.WARNING_MESSAGE);
        }
    });

    // Adding buttons to search panel
    JPanel searchPanel = new JPanel();
    searchPanel.setLayout(null); // Set layout to null for absolute positioning
    searchPanel.setPreferredSize(new Dimension(1200, 100));

    searchByDateButton.setBounds(10, 10, 150, 30);
    searchPanel.add(searchByDateButton);
    dateChooser.setBounds(170, 10, 150, 30);
    searchPanel.add(dateChooser);
    searchByNameButton.setBounds(330, 10, 150, 30);
    searchPanel.add(searchByNameButton);
    nameField.setBounds(490, 10, 200, 30);
    searchPanel.add(nameField);
    refreshButton.setBounds(700, 10, 100, 30);
    searchPanel.add(refreshButton);
    downloadButton.setBounds(810, 10, 100, 30);
    searchPanel.add(downloadButton);
    updateButton.setBounds(920, 10, 100, 30); // Set bounds for updateButton
    searchPanel.add(updateButton);
    deleteButton.setBounds(1030, 10, 100, 30); // Set bounds for deleteButton
    searchPanel.add(deleteButton);

    JPanel tablePanel = new JPanel(new BorderLayout());
    tablePanel.add(searchPanel, BorderLayout.NORTH);

    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ReceiptNo");
    model.addColumn("Name");
    model.addColumn("Center");
    model.addColumn("Date");
    model.addColumn("Course");
    model.addColumn("Contact");
    model.addColumn("Email");
    model.addColumn("Payment Method");
    model.addColumn("Total Amount");
    model.addColumn("Paid Amount");
    model.addColumn("Balance");
    model.addColumn("Received By");

    displayTable.setModel(model);
    displayTable.setFont(new Font("Arial", Font.BOLD, 16));
    displayTable.setRowHeight(30);
    displayTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 18));

    // Set preferred widths for the columns
    TableColumnModel columnModel = displayTable.getColumnModel();
    for (int i = 0; i < model.getColumnCount(); i++) {
        columnModel.getColumn(i).setPreferredWidth(150); // Set uniform width for simplicity
    }

    JScrollPane scrollPane = new JScrollPane(displayTable);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setPreferredSize(new Dimension(1200, 600));

    tablePanel.add(scrollPane, BorderLayout.CENTER);

    JFrame frame = new JFrame("Payment Receipt");
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    frame.setLayout(new BorderLayout());
    frame.add(tablePanel, BorderLayout.CENTER);
    frame.setUndecorated(false);
    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
    
    displayData(displayTable, null, null); // Load initial data

    // Fullscreen or maximize the window
    GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    GraphicsDevice gd = ge.getDefaultScreenDevice();
    if (gd.isFullScreenSupported()) {
        gd.setFullScreenWindow(frame);
    } else {
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setResizable(false);
    }
    frame.setVisible(true);
}

private void deleteEntry(String receiptNo, JTable displayTable) {
    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "")) {
        // Prepare SQL delete statement
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM payment_receipts WHERE receipt_no = ?");
        pstmt.setString(1, receiptNo);
        int rowsAffected = pstmt.executeUpdate();
        
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(null, "Entry deleted successfully.", "Delete Success", JOptionPane.INFORMATION_MESSAGE);
            ((DefaultTableModel) displayTable.getModel()).removeRow(displayTable.getSelectedRow()); // Remove from the table
        } else {
            JOptionPane.showMessageDialog(null, "Entry not found.", "Delete Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error deleting record.", "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}


    private void updateDialog(String receiptNo, String totalAmount, String paidAmount, String balance, String receivedBy, String date, JTable displayTable) {
    JDialog dialog = new JDialog();
    dialog.setTitle("Update Payment Receipt");
    dialog.setLayout(new GridLayout(6, 2));

    JTextField totalAmountField = new JTextField(totalAmount);
    JTextField paidAmountField = new JTextField(paidAmount);
    JTextField balanceField = new JTextField(balance);
    balanceField.setEditable(false); // Make balance field read-only
    JTextField receivedByField = new JTextField(receivedBy);
    JTextField dateField = new JTextField(date); // Consider using JDateChooser for date input

    // Add DocumentListener to calculate balance automatically
    DocumentListener listener = new DocumentListener() {
        @Override
        public void insertUpdate(DocumentEvent e) {
            calculateBalance();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            calculateBalance();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            calculateBalance();
        }

        private void calculateBalance() {
            try {
                double total = Double.parseDouble(totalAmountField.getText().trim());
                double paid = Double.parseDouble(paidAmountField.getText().trim());
                double calculatedBalance = total - paid;
                balanceField.setText(String.valueOf(calculatedBalance));
            } catch (NumberFormatException e) {
                balanceField.setText("0.0"); // Set to 0.0 if there's an error in parsing
            }
        }
    };

    totalAmountField.getDocument().addDocumentListener(listener);
    paidAmountField.getDocument().addDocumentListener(listener);

    dialog.add(new JLabel("Total Amount:"));
    dialog.add(totalAmountField);
    dialog.add(new JLabel("Paid Amount:"));
    dialog.add(paidAmountField);
    dialog.add(new JLabel("Balance:"));
    dialog.add(balanceField);
    dialog.add(new JLabel("Received By:"));
    dialog.add(receivedByField);
    dialog.add(new JLabel("Date:"));
    dialog.add(dateField);

    JButton updateButton = new JButton("Update");
    updateButton.addActionListener(e -> {
        String newTotalAmount = totalAmountField.getText();
        String newPaidAmount = paidAmountField.getText();
        String newBalance = balanceField.getText(); // Automatically calculated balance
        String newReceivedBy = receivedByField.getText();
        String newDate = dateField.getText(); // Consider validating the date format

        // Update the database
        updateData(receiptNo, newTotalAmount, newPaidAmount, newBalance, newReceivedBy, newDate, displayTable);
        dialog.dispose();
    });

    dialog.add(updateButton);
    dialog.setSize(300, 300);
    dialog.setVisible(true);
}

    private void updateData(String receiptNo, String totalAmount, String paidAmount, String balance, String receivedBy, String date, JTable displayTable) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");

            String sql = "UPDATE payment_receipts SET total_amount = ?, paid_amount = ?, balance = ?, received_by = ?, date = ? WHERE receipt_no = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, totalAmount);
            pstmt.setString(2, paidAmount);
            pstmt.setString(3, balance);
            pstmt.setString(4, receivedBy);
            pstmt.setString(5, date);
            pstmt.setString(6, receiptNo);

            pstmt.executeUpdate();
            pstmt.close();
            conn.close();

            // Refresh the displayed data
            displayData(displayTable, null, null); // Refresh the table to reflect changes
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error updating data in the database.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayData(JTable displayTable, JDateChooser dateChooser, String searchText) {
        DefaultTableModel model = (DefaultTableModel) displayTable.getModel();
        model.setRowCount(0);

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");

            StringBuilder sql = new StringBuilder("SELECT receipt_no, student_name, center, date, course, contact, email, payment_method, total_amount, paid_amount, balance, received_by FROM payment_receipts");

            boolean hasDateFilter = (dateChooser != null && dateChooser.getDate() != null);
            boolean hasSearchText = (searchText != null && !searchText.trim().isEmpty());

            if (hasDateFilter || hasSearchText) {
                sql.append(" WHERE");
                if (hasDateFilter) {
                    sql.append(" date = ?"); // Assuming 'date' is a string formatted as yyyy-MM-dd
                    if (hasSearchText) {
                        sql.append(" AND");
                    }
                }
                if (hasSearchText) {
                    sql.append(" student_name LIKE ?");
                }
            }

            PreparedStatement pstmt = conn.prepareStatement(sql.toString());

            int index = 1;
            if (hasDateFilter) {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                pstmt.setString(index++, dateFormat.format(dateChooser.getDate()));
            }
            if (hasSearchText) {
                pstmt.setString(index++, "%" + searchText + "%");
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Object[] rowData = {
                        rs.getString("receipt_no"),
                        rs.getString("student_name"),
                        rs.getString("center"),
                        rs.getString("date"),
                        rs.getString("course"),
                        rs.getString("contact"),
                        rs.getString("email"),
                        rs.getString("payment_method"),
                        rs.getString("total_amount"),
                        rs.getString("paid_amount"),
                        rs.getString("balance"),
                        rs.getString("received_by")
                };
                model.addRow(rowData);
            }

            rs.close();
            pstmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error retrieving data from the database.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

class StatusCellRenderer extends DefaultTableCellRenderer {
    private Font boldFont = new Font("Arial", Font.BOLD, 16);

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        JTextArea textArea = new JTextArea(value == null ? "" : value.toString());
        textArea.setFont(boldFont);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setOpaque(true); 
        textArea.setBackground(table.getBackground());
        textArea.setBorder(BorderFactory.createEmptyBorder());

        return textArea;
    }
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PaymentReceiptApp();
            }
        });
    }
}
