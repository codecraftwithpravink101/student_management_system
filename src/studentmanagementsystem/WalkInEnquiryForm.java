package studentmanagementsystem;

import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.Date;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.toedter.calendar.JDateChooser;
import java.text.ParseException;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

public class WalkInEnquiryForm extends JFrame {
    // Database credentials (update these with your actual database information)
    private static final String DB_URL = "jdbc:mysql://localhost:3306/admin";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    // Form components
    private JLabel lblHeading, lblDate, lblTime, lblName, lblMobileNo, lblEmailAddress, lblCurrentLocation, lblReference, lblGender, lblCategory, lblEnquiryCourse, lblEnquiryCounselingBy, lblRemark;
    private JDateChooser dateChooser;
    private JLabel timeLabel, logoLabel;
    private JTextField txtName, txtMobileNo, txtEmailAddress, txtCurrentLocation, txtEnquiryCourse, txtOtherReference;
    private JTextArea txtRemark; 
    private JScrollPane scrollPaneRemark;
    private JComboBox<String> cmbReference, cmbGender, cmbCategory, cmbEnquiryCounselingBy;
    private JButton btnSubmit, btnDisplay, btnClear;
    private Font customFont, receiptFont;
    private Timer timer;

    public WalkInEnquiryForm() {
        super("Walk In Enquiry Form");
        setLayout(null);
        setResizable(false);
        setSize(500, 750);
        
        // Set the background color
        getContentPane().setBackground(new Color(135, 206, 235)); // RGB for sky blue
        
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

        try {
            customFont = new Font("Arial", Font.BOLD, 17);
            receiptFont = new Font("Poppins", Font.BOLD, 17); 
        } catch (Exception e) {
            e.printStackTrace();
            customFont = new Font("Arial", Font.BOLD, 17);
            receiptFont = new Font("Poppins", Font.BOLD, 17); 
        }

        lblHeading = new JLabel("Walk In Enquiry Form", SwingConstants.CENTER);
        lblHeading.setFont(new Font("Arial", Font.BOLD, 24));
        lblHeading.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));

        lblDate = new JLabel("Date:");
        lblTime = new JLabel("Time:");
        lblName = new JLabel("Name:");
        lblMobileNo = new JLabel("Mobile No:");
        lblEmailAddress = new JLabel("Email Address:");
        lblCurrentLocation = new JLabel("Current Location:");
        lblReference = new JLabel("Reference:");
        lblGender = new JLabel("Gender:");
        lblCategory = new JLabel("Category:");
        lblEnquiryCourse = new JLabel("Enquiry Course:");
        lblEnquiryCounselingBy = new JLabel("Enquiry Counseling By:");
        lblRemark = new JLabel("Remark:");

        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        dateChooser.setFont(receiptFont); 

        timeLabel = new JLabel();
        timeLabel.setFont(receiptFont); 
        updateLiveTime();

        txtName = new JTextField(20);
        txtName.setFont(receiptFont); 
        txtMobileNo = new JTextField(20);
        txtMobileNo.setFont(receiptFont); 
        txtEmailAddress = new JTextField(20);
        txtEmailAddress.setFont(receiptFont); 
        txtCurrentLocation = new JTextField(20);
        txtCurrentLocation.setFont(receiptFont); 
        txtEnquiryCourse = new JTextField(20);
        txtEnquiryCourse.setFont(receiptFont);

        txtRemark = new JTextArea(5, 20);
        txtRemark.setFont(receiptFont);
        txtRemark.setLineWrap(true);
        txtRemark.setWrapStyleWord(true);
        scrollPaneRemark = new JScrollPane(txtRemark);
        scrollPaneRemark.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPaneRemark.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        String[] referenceOptions = {"--Select--", "Justdial", "Urban Pro", "Other"};
        cmbReference = new JComboBox<>(referenceOptions);
        cmbReference.setFont(receiptFont);

        txtOtherReference = new JTextField(20);
        txtOtherReference.setFont(receiptFont);
        txtOtherReference.setEnabled(false);

        cmbReference.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (cmbReference.getSelectedItem().equals("Other")) {
                    txtOtherReference.setEnabled(true);
                } else {
                    txtOtherReference.setEnabled(false);
                    txtOtherReference.setText("");
                }
            }
        });

        String[] genderOptions = {"--Select--", "Male", "Female"};
        cmbGender = new JComboBox<>(genderOptions);
        cmbGender.setFont(receiptFont);

        String[] categoryOptions = {"--Select--", "IT", "Non-IT"};
        cmbCategory = new JComboBox<>(categoryOptions);
        cmbCategory.setFont(receiptFont);

        String[] counselingOptions = {"--Select--", "Kirti", "Vinod", "Pravin"};
        cmbEnquiryCounselingBy = new JComboBox<>(counselingOptions);
        cmbEnquiryCounselingBy.setFont(receiptFont);

        btnSubmit = new JButton("Submit");
        btnDisplay = new JButton("Display");
        btnClear = new JButton("Clear");
        
        lblDate.setFont(customFont);
        lblTime.setFont(customFont);
        lblName.setFont(customFont);
        lblMobileNo.setFont(customFont);
        lblEmailAddress.setFont(customFont);
        lblCurrentLocation.setFont(customFont);
        lblReference.setFont(customFont);
        lblGender.setFont(customFont);
        lblCategory.setFont(customFont);
        lblEnquiryCourse.setFont(customFont);
        lblEnquiryCounselingBy.setFont(customFont);
        lblRemark.setFont(customFont);
        btnSubmit.setFont(customFont);
        btnDisplay.setFont(customFont);
        btnClear.setFont(customFont);
        
        timeLabel.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));

        lblHeading.setBounds(100, 25, 400, 30);
        lblDate.setBounds(50, 100, 200, 30);
        dateChooser.setBounds(250, 100, 200, 30);
        lblTime.setBounds(50, 140, 200, 30);
        timeLabel.setBounds(250, 140, 200, 30);
        lblName.setBounds(50, 180, 200, 30);
        txtName.setBounds(250, 180, 200, 30);
        lblMobileNo.setBounds(50, 220, 200, 30);
        txtMobileNo.setBounds(250, 220, 200, 30);
        lblEmailAddress.setBounds(50, 260, 200, 30);
        txtEmailAddress.setBounds(250, 260, 200, 30);
        lblCurrentLocation.setBounds(50, 300, 200, 30);
        txtCurrentLocation.setBounds(250, 300, 200, 30);
        lblReference.setBounds(50, 340, 200, 30);
        cmbReference.setBounds(250, 340, 200, 30);
        lblGender.setBounds(50, 380, 200, 30);
        cmbGender.setBounds(250, 380, 200, 30);
        lblCategory.setBounds(50, 420, 200, 30);
        cmbCategory.setBounds(250, 420, 200, 30);
        lblEnquiryCourse.setBounds(50, 460, 200, 30);
        txtEnquiryCourse.setBounds(250, 460, 200, 30);
        lblEnquiryCounselingBy.setBounds(50, 500, 200, 30);
        cmbEnquiryCounselingBy.setBounds(250, 500, 200, 30);
        lblRemark.setBounds(50, 540, 200, 30);
        scrollPaneRemark.setBounds(250, 540, 200, 80); 

        int buttonWidth = 100;
        int buttonHeight = 40;
        int buttonY = 650;
        int buttonSpacing = 20;

        btnSubmit.setBounds(75, buttonY, buttonWidth, buttonHeight);
        btnSubmit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        btnDisplay.setBounds(75 + buttonWidth + buttonSpacing, buttonY, buttonWidth, buttonHeight);
        btnDisplay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnClear.setBounds(75 + 2 * (buttonWidth + buttonSpacing), buttonY, buttonWidth, buttonHeight);
        btnClear.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        add(lblHeading);
        add(lblDate);
        add(dateChooser);
        add(lblTime);
        add(timeLabel);
        add(lblName);
        add(txtName);
        add(lblMobileNo);
        add(txtMobileNo);
        add(lblEmailAddress);
        add(txtEmailAddress);
        add(lblCurrentLocation);
        add(txtCurrentLocation);
        add(lblReference);
        add(cmbReference);
        add(lblGender);
        add(cmbGender);
        add(lblCategory);
        add(cmbCategory);
        add(lblEnquiryCourse);
        add(txtEnquiryCourse);
        add(lblEnquiryCounselingBy);
        add(cmbEnquiryCounselingBy);
        add(lblRemark);
        add(scrollPaneRemark);
        add(btnSubmit);
        add(btnDisplay);
        add(btnClear);

        // Load and Scale logo image
        ImageIcon originalLogoIcon = new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png"));
        Image scaledLogoImage = originalLogoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon scaledLogoIcon = new ImageIcon(scaledLogoImage);

        // Add and configure the logo label
        logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(10, -35, 150, 150); // Positioned in the upper-left corner
        add(logoLabel);

        // Set up the timer to update the time label every second
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateLiveTime();
            }
        });
        timer.start();

        // Action listener for the Submit button
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitForm();
            }
        });
        
        btnDisplay.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                display();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }

    private void updateLiveTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        timeLabel.setText(sdf.format(new Date()));
    }

    private void submitForm() {
    // Retrieve and validate form values
    Date selectedDate = dateChooser.getDate();
    String date = (selectedDate != null) ? new SimpleDateFormat("yyyy-MM-dd").format(selectedDate) : "";
    String time = timeLabel.getText();
    String name = txtName.getText().trim();
    String mobileNo = txtMobileNo.getText().trim();
    String email = txtEmailAddress.getText().trim();
    String currentLocation = txtCurrentLocation.getText().trim();
    String reference = (String) cmbReference.getSelectedItem();
    String gender = (String) cmbGender.getSelectedItem();
    String category = (String) cmbCategory.getSelectedItem();
    String enquiryCourse = txtEnquiryCourse.getText().trim();
    String counselingBy = (String) cmbEnquiryCounselingBy.getSelectedItem();
    String remark = txtRemark.getText().trim();

    // Validation
    if (date.isEmpty() || name.isEmpty() || mobileNo.isEmpty() || email.isEmpty() ||
        currentLocation.isEmpty() || reference.equals("--Select--") || gender.equals("--Select--") ||
        category.equals("--Select--") || enquiryCourse.isEmpty() || counselingBy.equals("--Select--")) {
        
        JOptionPane.showMessageDialog(null, "Please fill all the details.", "Missing Information", JOptionPane.WARNING_MESSAGE);
        return; // Exit the method to prevent submission
    }

    // Create SQL insert query
    String sql = "INSERT INTO walk_enquiry_form (date, time, name, mobileNo, emailAddress, currentLocation, reference, gender, category, enquiryCourse, enquiryCounselingBy, remark) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, date);
        pstmt.setString(2, time);
        pstmt.setString(3, name);
        pstmt.setString(4, mobileNo);
        pstmt.setString(5, email);
        pstmt.setString(6, currentLocation);
        pstmt.setString(7, reference);
        pstmt.setString(8, gender);
        pstmt.setString(9, category);
        pstmt.setString(10, enquiryCourse);
        pstmt.setString(11, counselingBy);
        pstmt.setString(12, remark);

        pstmt.executeUpdate();
        JOptionPane.showMessageDialog(null, "Form submitted successfully!");

        // Clear the form after submission
        clearForm();
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error submitting form. Please try again.");
    }
}

private void display() {
    JTable enquiryTable = new JTable();
    JDateChooser dateChooser = new JDateChooser();
    JTextField nameField = new JTextField();
    JButton searchByDateButton = new JButton("Search by Date");
    JButton searchByNameButton = new JButton("Search by Text");
    JButton refreshButton = new JButton("Refresh");
    JButton updateButton = new JButton("Update");
    JButton deleteButton = new JButton("Delete");

    nameField.setPreferredSize(new Dimension(200, 30));
    dateChooser.setDateFormatString("yyyy-MM-dd");
    dateChooser.setPreferredSize(new Dimension(150, 30));

    // Action listeners for search buttons
    searchByDateButton.addActionListener(e -> displayData(enquiryTable, dateChooser, null));
    searchByNameButton.addActionListener(e -> displayData(enquiryTable, null, nameField.getText()));

    // Refresh button action
    refreshButton.addActionListener(e -> {
        dateChooser.setDate(new Date());
        nameField.setText("");
        displayData(enquiryTable, null, null);
    });
    
    

    // Update button action
    updateButton.addActionListener(e -> handleUpdateAction(enquiryTable));

    // Delete button action
    deleteButton.addActionListener(e -> handleDeleteAction(enquiryTable));

    // Panel for search and action buttons
    JPanel searchPanel = new JPanel();
    searchPanel.setLayout(new FlowLayout());
    searchPanel.add(new JLabel("Select Date:"));
    searchPanel.add(dateChooser);
    searchPanel.add(searchByDateButton);
    searchPanel.add(new JLabel("Search:"));
    searchPanel.add(nameField);
    searchPanel.add(searchByNameButton);
    searchPanel.add(refreshButton);
    searchPanel.add(updateButton);
    searchPanel.add(deleteButton); // Add delete button

    JPanel tablePanel = new JPanel(new BorderLayout());
    tablePanel.add(searchPanel, BorderLayout.NORTH);

    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Date");
    model.addColumn("Time"); // Add time column
    model.addColumn("Name");
    model.addColumn("Mobile No");
    model.addColumn("Email");
    model.addColumn("Location");
    model.addColumn("Reference");
    model.addColumn("Gender");
    model.addColumn("Category");
    model.addColumn("Enquiry Course");
    model.addColumn("Enquiry to");
    model.addColumn("Remark");

    enquiryTable.setModel(model);
    enquiryTable.setFont(new Font("Arial", Font.PLAIN, 16));
    enquiryTable.setRowHeight(30);
    enquiryTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 18));
    enquiryTable.getTableHeader().setPreferredSize(new Dimension(100, 35));

    TableColumnModel columnModel = enquiryTable.getColumnModel();
    columnModel.getColumn(0).setPreferredWidth(100);
    columnModel.getColumn(1).setPreferredWidth(100); // Time column
    columnModel.getColumn(2).setPreferredWidth(150);
    columnModel.getColumn(3).setPreferredWidth(200);
    columnModel.getColumn(4).setPreferredWidth(200);
    columnModel.getColumn(5).setPreferredWidth(150);
    columnModel.getColumn(6).setPreferredWidth(100);
    columnModel.getColumn(7).setPreferredWidth(100);
    columnModel.getColumn(8).setPreferredWidth(150);
    columnModel.getColumn(9).setPreferredWidth(200);
    columnModel.getColumn(10).setPreferredWidth(200);
    columnModel.getColumn(11).setPreferredWidth(200);

    enquiryTable.setRowHeight(100);

    JScrollPane scrollPane = new JScrollPane(enquiryTable);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    tablePanel.add(scrollPane, BorderLayout.CENTER);

    TableColumn statusColumn = columnModel.getColumn(10);
    statusColumn.setCellRenderer(new StatusCellRenderer());

    JFrame frame = new JFrame("Telephonic Enquiry Details");
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    frame.setLayout(new BorderLayout());
    frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
    frame.setUndecorated(false); // Hide title bar and taskbar
    frame.add(tablePanel, BorderLayout.CENTER);
    
    try {
            ImageIcon icon = new ImageIcon(this.getClass().getResource("/studentmanagementsystem/image/education1.png"));
            if (icon != null) {
                frame.setIconImage(icon.getImage()); // Set the icon image to the frame
            } else {
                System.err.println("Error: Icon resource not found");
            }
        } catch (Exception ex) {
            System.err.println("Error loading icon: " + ex.getMessage());
        }

    displayData(enquiryTable, null, null); // Initially display data

    
    frame.setVisible(true);
}

private void displayData(JTable enquiryTable, JDateChooser dateChooser, String searchText) {
    DefaultTableModel model = (DefaultTableModel) enquiryTable.getModel();
    model.setRowCount(0); // Clear previous data

    try {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

        // Update the SQL query to include time
        StringBuilder sql = new StringBuilder("SELECT date, time, name, mobileNo, emailAddress, currentLocation, reference, gender, category, enquiryCourse, enquiryCounselingBy, remark FROM walk_enquiry_form");
        boolean hasDateFilter = (dateChooser != null && dateChooser.getDate() != null);
        boolean hasSearchText = (searchText != null && !searchText.trim().isEmpty());

        if (hasDateFilter || hasSearchText) {
            sql.append(" WHERE");
            if (hasDateFilter) {
                sql.append(" date = ?");
            }
            if (hasDateFilter && hasSearchText) {
                sql.append(" AND");
            }
            if (hasSearchText) {
                sql.append(" (name LIKE ? OR currentLocation LIKE ? OR reference LIKE ? OR gender LIKE ? OR category LIKE ?)");
            }
        }

        PreparedStatement pstmt = conn.prepareStatement(sql.toString());

        int paramIndex = 1;
        if (hasDateFilter) {
            String formattedDate = new SimpleDateFormat("yyyy-MM-dd").format(dateChooser.getDate());
            pstmt.setString(paramIndex++, formattedDate);
        }
        if (hasSearchText) {
            String searchPattern = searchText + "%"; // Match starting letter
            pstmt.setString(paramIndex++, searchPattern); // Name
            pstmt.setString(paramIndex++, searchPattern); // Location
            pstmt.setString(paramIndex++, searchPattern); // Reference
            pstmt.setString(paramIndex++, searchPattern); // Gender
            pstmt.setString(paramIndex, searchPattern); // Category
        }

        ResultSet rs = pstmt.executeQuery();

        // Fetch data from the result set and add it to the model
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("date"), // Date
                rs.getString("time"), // Time
                rs.getString("name"),
                rs.getString("mobileNo"),
                rs.getString("emailAddress"),
                rs.getString("currentLocation"),
                rs.getString("reference"),
                rs.getString("gender"),
                rs.getString("category"),
                rs.getString("enquiryCourse"),
                rs.getString("enquiryCounselingBy"),
                rs.getString("remark")
            });
        }

        rs.close();
        pstmt.close();
        conn.close();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error fetching data from the database.", "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}



private void handleUpdateAction(JTable walkInTable) {
    int selectedRow = walkInTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Please select a row to update.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Access necessary columns
    String oldDate = walkInTable.getValueAt(selectedRow, 0).toString(); // Assuming date is in the first column
    String oldTime = walkInTable.getValueAt(selectedRow, 1).toString(); // Assuming time is in the second column
    String name = walkInTable.getValueAt(selectedRow, 2).toString(); // Assuming name is in the third column

    // Check if the remark column index exists
    String oldRemark = "";
    if (walkInTable.getColumnCount() > 11) { // Check if there are at least 12 columns
        oldRemark = walkInTable.getValueAt(selectedRow, 11).toString(); // Assuming remark is in the twelfth column
    }

    // Create a panel for input dialog
    JPanel panel = new JPanel(new GridLayout(0, 2));
    
    // Set the current date and time
    String currentDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    String currentTime = new SimpleDateFormat("HH:mm").format(new Date());
    
    // Display current date and time as read-only fields
    JTextField dateField = new JTextField(currentDate);
    dateField.setEditable(false); // Make date field read-only
    JTextField timeField = new JTextField(currentTime);
    timeField.setEditable(false); // Make time field read-only
    
    JTextField remarkField = new JTextField(oldRemark); // No need for mobile number

    panel.add(new JLabel("Date (yyyy-MM-dd):"));
    panel.add(dateField);
    panel.add(new JLabel("Time (HH:mm):"));
    panel.add(timeField);
    panel.add(new JLabel("Remark:"));
    panel.add(remarkField);

    int result = JOptionPane.showConfirmDialog(null, panel, "Update Walk-in Enquiry", JOptionPane.OK_CANCEL_OPTION);
    if (result == JOptionPane.OK_OPTION) {
        String newRemark = remarkField.getText().trim();

        // Check for valid inputs
        if (!newRemark.isEmpty()) {
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
                 PreparedStatement pstmt = conn.prepareStatement("UPDATE walk_enquiry_form SET date = ?, time = ?, remark = ? WHERE name = ?")) { // Update query using name

                pstmt.setString(1, currentDate); // Use current date
                pstmt.setString(2, currentTime); // Use current time
                pstmt.setString(3, newRemark);
                pstmt.setString(4, name); // Using name as the identifier
                int updatedRows = pstmt.executeUpdate();

                if (updatedRows > 0) {
                    // Update the JTable model
                    walkInTable.setValueAt(currentDate, selectedRow, 0); // Update date
                    walkInTable.setValueAt(currentTime, selectedRow, 1); // Update time
                    if (walkInTable.getColumnCount() > 11) { // Check if there are at least 12 columns
                        walkInTable.setValueAt(newRemark, selectedRow, 11); // Update remark
                    }
                    JOptionPane.showMessageDialog(null, "Walk-in enquiry updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "No record found with the specified name.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error updating record: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Remark field must be filled.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}



private void handleDeleteAction(JTable enquiryTable) {
    int selectedRow = enquiryTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Please select a row to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String mobileNo = (String) enquiryTable.getValueAt(selectedRow, 3);
    int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String sql = "DELETE FROM walk_enquiry_form WHERE mobileNo = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, mobileNo);
            pstmt.executeUpdate();
            pstmt.close();
            conn.close();
            displayData(enquiryTable, null, null);
            JOptionPane.showMessageDialog(null, "Record deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error deleting record.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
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

    private void clearForm() {
        txtName.setText("");
        txtMobileNo.setText("");
        txtEmailAddress.setText("");
        txtCurrentLocation.setText("");
        txtEnquiryCourse.setText("");
        txtRemark.setText("");
        cmbReference.setSelectedIndex(0);
        txtOtherReference.setText("");
        cmbGender.setSelectedIndex(0);
        cmbCategory.setSelectedIndex(0);
        cmbEnquiryCounselingBy.setSelectedIndex(0);
        dateChooser.setDate(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new WalkInEnquiryForm();
            }
        });
    }
}
