package studentmanagementsystem;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.toedter.calendar.JDateChooser;
import java.text.ParseException;

public class TelephonicEnquiryForm extends JFrame {
    private JLabel lblHeading, lblDate, lblTime, lblFullName, lblEmail, lblMobileNo, lblLocation, lblCourse, lblLooking, lblMediaReference, lblStatus;
    private JDateChooser dateChooser, searchDateChooser;
    private JLabel timeLabel, logoLabel;
    private JTextField txtFullName, txtEmail, txtMobileNo, txtLocation, txtCourse;
    private JTextArea txtStatus;
    private JScrollPane scrollPaneStatus;
    private JComboBox<String> cmbLooking, cmbMediaReference;
    private JButton btnSubmit, btnDisplay, btnClear, btnSearch;
    private Font customFont, receiptFont;

    private Timer timer;

    public TelephonicEnquiryForm() {
        super("Telephonic Enquiry Form");
        setLayout(null);
        setResizable(false);
        setSize(600, 700); 

        setLocationRelativeTo(null);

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

        logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(25, -35, 150, 150);
        add(logoLabel);

        try {
            customFont = new Font("Arial", Font.BOLD, 17);
            receiptFont = new Font("Poppins", Font.BOLD, 17);
        } catch (Exception e) {
            e.printStackTrace();
            customFont = new Font("Arial", Font.BOLD, 17);
            receiptFont = new Font("Poppins", Font.BOLD, 17);
        }

        lblHeading = new JLabel("<html><center>Telephonic<br>Enquiry Form</center></html>", SwingConstants.CENTER);
        lblHeading.setFont(new Font("Arial", Font.BOLD, 25));
        lblHeading.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));

        lblDate = new JLabel("Date:");
        lblTime = new JLabel("Time:");
        lblFullName = new JLabel("Full Name:");
        lblEmail = new JLabel("Email:");
        lblMobileNo = new JLabel("Mobile No:");
        lblLocation = new JLabel("Location:");
        lblCourse = new JLabel("Course:");
        lblLooking = new JLabel("Looking Lecture:");
        lblMediaReference = new JLabel("Media Reference:");
        lblStatus = new JLabel("Status:");

        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        dateChooser.setFont(receiptFont);

        timeLabel = new JLabel();
        timeLabel.setFont(receiptFont);
        updateLiveTime();

        txtFullName = new JTextField(20);
        txtFullName.setFont(receiptFont);
        txtEmail = new JTextField(20);
        txtEmail.setFont(receiptFont);
        txtMobileNo = new JTextField(20);
        txtMobileNo.setFont(receiptFont);
        txtLocation = new JTextField(20);
        txtLocation.setFont(receiptFont);
        txtCourse = new JTextField(20);
        txtCourse.setFont(receiptFont);

        txtStatus = new JTextArea(5, 20);
        txtStatus.setFont(receiptFont);
        txtStatus.setLineWrap(true);
        txtStatus.setWrapStyleWord(true);
        scrollPaneStatus = new JScrollPane(txtStatus);
        scrollPaneStatus.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPaneStatus.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        String[] lookingOptions = {"--Select--", "Offline", "Online"};
        cmbLooking = new JComboBox<>(lookingOptions);
        cmbLooking.setFont(receiptFont);

        String[] mediaOptions = {"--Select--", "Justdial", "Urban Pro", "Others"};
        cmbMediaReference = new JComboBox<>(mediaOptions);
        cmbMediaReference.setFont(receiptFont);

        btnSubmit = new JButton("Submit");
        btnDisplay = new JButton("Display");
        btnClear = new JButton("Clear");

        JLabel lblSearchDate = new JLabel("Select Date:");
        lblSearchDate.setFont(customFont);
        searchDateChooser = new JDateChooser();
        searchDateChooser.setDateFormatString("yyyy-MM-dd");
        searchDateChooser.setFont(receiptFont);

        btnSearch = new JButton("Search");
        btnSearch.setFont(customFont);

        lblDate.setFont(customFont);
        lblTime.setFont(customFont);
        lblFullName.setFont(customFont);
        lblEmail.setFont(customFont);
        lblMobileNo.setFont(customFont);
        lblLocation.setFont(customFont);
        lblCourse.setFont(customFont);
        lblLooking.setFont(customFont);
        lblMediaReference.setFont(customFont);
        lblStatus.setFont(customFont);
        btnSubmit.setFont(customFont);
        btnDisplay.setFont(customFont);
        btnClear.setFont(customFont);

        timeLabel.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));

        lblHeading.setBounds(180, -5, 200, 80);
        lblDate.setBounds(50, 100, 200, 30);
        dateChooser.setBounds(200, 100, 200, 30);
        lblTime.setBounds(50, 140, 200, 30);
        timeLabel.setBounds(200, 140, 200, 30);
        lblFullName.setBounds(50, 180, 200, 30);
        txtFullName.setBounds(200, 180, 200, 30);
        lblEmail.setBounds(50, 220, 200, 30);
        txtEmail.setBounds(200, 220, 200, 30);
        lblMobileNo.setBounds(50, 260, 200, 30);
        txtMobileNo.setBounds(200, 260, 200, 30);
        lblLocation.setBounds(50, 300, 200, 30);
        txtLocation.setBounds(200, 300, 200, 30);
        lblCourse.setBounds(50, 340, 200, 30);
        txtCourse.setBounds(200, 340, 200, 30);
        lblLooking.setBounds(50, 380, 200, 30);
        cmbLooking.setBounds(200, 380, 200, 30);
        lblMediaReference.setBounds(50, 420, 200, 30);
        cmbMediaReference.setBounds(200, 420, 200, 30);
        lblStatus.setBounds(50, 460, 200, 30);
        scrollPaneStatus.setBounds(200, 460, 200, 80);

        int buttonWidth = 100;
        int buttonHeight = 40;
        int buttonY = 560;
        int buttonSpacing = 20;

        btnSubmit.setBounds(75, buttonY, buttonWidth, buttonHeight);
        btnSubmit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnDisplay.setBounds(75 + buttonWidth + buttonSpacing, buttonY, buttonWidth, buttonHeight);
        btnDisplay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnClear.setBounds(75 + 2 * (buttonWidth + buttonSpacing), buttonY, buttonWidth, buttonHeight);
        btnClear.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        lblSearchDate.setBounds(50, buttonY + 60, 150, 30);
        searchDateChooser.setBounds(200, buttonY + 60, 200, 30);
        btnSearch.setBounds(425, buttonY + 60, 100, 30);

        add(lblHeading);
        add(lblDate);
        add(dateChooser);
        add(lblTime);
        add(timeLabel);
        add(lblFullName);
        add(txtFullName);
        add(lblEmail);
        add(txtEmail);
        add(lblMobileNo);
        add(txtMobileNo);
        add(lblLocation);
        add(txtLocation);
        add(lblCourse);
        add(txtCourse);
        add(lblLooking);
        add(cmbLooking);
        add(lblMediaReference);
        add(cmbMediaReference);
        add(lblStatus);
        add(scrollPaneStatus);
        add(btnSubmit);
        add(btnDisplay);
        add(btnClear);
        add(lblSearchDate);
        add(searchDateChooser);
        add(btnSearch);

        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleSubmit();
            }
        });

        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleDisplay();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleClear();
            }
        });

        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleSearchByDate();
            }
        });
    }

    private void updateLiveTime() {
    timer = new Timer(1000, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss"); // Change to 24-hour format
            timeLabel.setText(timeFormat.format(new Date()));
        }
    });
    timer.start();
}


    private void handleSubmit() {
        Date selectedDate = dateChooser.getDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String date = (selectedDate != null) ? dateFormat.format(selectedDate) : null;
        String time = timeLabel.getText();
        String fullName = txtFullName.getText();
        String email = txtEmail.getText();
        String mobileNo = txtMobileNo.getText();
        String location = txtLocation.getText();
        String course = txtCourse.getText();
        String looking = cmbLooking.getSelectedItem().toString();
        String mediaReference = cmbMediaReference.getSelectedItem().toString();
        String status = txtStatus.getText();

        if (date == null || fullName.isEmpty() || email.isEmpty() || mobileNo.isEmpty() || location.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (mobileNo.length() != 10 || !mobileNo.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Invalid mobile number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
             PreparedStatement pstmt = conn.prepareStatement(
                 "INSERT INTO enquiry_form (date, time, fullName, email, mobileNo, location, course, looking, mediaReference, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
             )) {
            pstmt.setString(1, date);
            pstmt.setString(2, time);
            pstmt.setString(3, fullName);
            pstmt.setString(4, email);
            pstmt.setString(5, mobileNo);
            pstmt.setString(6, location);
            pstmt.setString(7, course);
            pstmt.setString(8, looking);
            pstmt.setString(9, mediaReference);
            pstmt.setString(10, status);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Enquiry submitted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                handleClear();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to submit enquiry.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error connecting to the database.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDisplay() {
    JTable enquiryTable = new JTable();

    // Create Update and Delete buttons
    JButton updateButton = new JButton("Update Selected");
    JButton deleteButton = new JButton("Delete Selected");

    // Create a panel to hold the buttons
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10)); // Center the buttons
    buttonPanel.add(updateButton);
    buttonPanel.add(deleteButton);

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
     Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery("SELECT id, date, time, fullName, email, mobileNo, location, course, looking, mediaReference, status FROM enquiry_form")) {

    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID"); // Add ID column
    model.addColumn("Date");
    model.addColumn("Time");
    model.addColumn("Full Name");
    model.addColumn("Email");
    model.addColumn("Mobile No");
    model.addColumn("Location");
    model.addColumn("Course");
    model.addColumn("Looking");
    model.addColumn("Media Reference");
    model.addColumn("Status");

    while (rs.next()) {
        model.addRow(new Object[]{
            rs.getString("id"), // Include ID in the table
            rs.getString("date"),
            rs.getString("time"),
            rs.getString("fullName"),
            rs.getString("email"),
            rs.getString("mobileNo"),
            rs.getString("location"),
            rs.getString("course"),
            rs.getString("looking"),
            rs.getString("mediaReference"),
            rs.getString("status")
        });
    }
        enquiryTable.setModel(model);
        enquiryTable.setFont(new Font("Arial", Font.PLAIN, 16));
        enquiryTable.setRowHeight(30);
        enquiryTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 18));
        enquiryTable.getTableHeader().setPreferredSize(new Dimension(100, 35));

        TableColumnModel columnModel = enquiryTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(100);
        columnModel.getColumn(1).setPreferredWidth(150);
        columnModel.getColumn(2).setPreferredWidth(150);
        columnModel.getColumn(3).setPreferredWidth(200);
        columnModel.getColumn(4).setPreferredWidth(120);
        columnModel.getColumn(5).setPreferredWidth(150);
        columnModel.getColumn(6).setPreferredWidth(100);
        columnModel.getColumn(7).setPreferredWidth(100);
        columnModel.getColumn(8).setPreferredWidth(150);
        columnModel.getColumn(9).setPreferredWidth(200);

        TableColumn statusColumn = columnModel.getColumn(9);
        statusColumn.setCellRenderer(new StatusCellRenderer());

        enquiryTable.setRowHeight(80);  // Row height set to 80 as per your original code
        enquiryTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(enquiryTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        // Frame setup
        JFrame frame = new JFrame("Telephonic Enquiry Details");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        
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

        // Add the button panel to the top (north) of the frame
        frame.add(buttonPanel, BorderLayout.NORTH);

        // Add the scroll pane with the table to the center of the frame
        frame.add(scrollPane, BorderLayout.CENTER);

        // Maximize the window to full screen
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Action for Update Button
        updateButton.addActionListener(e -> handleUpdateAction(enquiryTable));

        // Action for Delete Button
        deleteButton.addActionListener(e -> handleDeleteAction(enquiryTable));

        // Display the frame
        frame.setVisible(true);

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error fetching data from the database.", "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}

// Function to handle the Update button action
private void handleUpdateAction(JTable table) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Please select a row to update.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String id = table.getValueAt(selectedRow, 0).toString();
    String oldStatus = table.getValueAt(selectedRow, 10).toString(); // Assuming status is in the last column

    // Show input dialog for new status
    String newStatus = JOptionPane.showInputDialog(null, "Enter new status:", oldStatus);

    // If the user does not enter a new status, show confirmation dialog for cancellation
    if (newStatus == null) {
        int confirmation = JOptionPane.showConfirmDialog(null, "Are you sure you want to cancel the update?", "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        if (confirmation == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Update cancelled.", "Cancelled", JOptionPane.INFORMATION_MESSAGE);
            return; // Exit the update action
        } else {
            // If user chooses not to cancel, return to status input
            newStatus = oldStatus; // Keep old status
        }
    }

    // Get live current date and time
    String newDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    String newTime = new SimpleDateFormat("HH:mm").format(new Date());

    // Check for valid inputs
    if (newStatus != null && !newStatus.trim().isEmpty()) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
             PreparedStatement pstmt = conn.prepareStatement("UPDATE enquiry_form SET status = ?, date = ?, time = ? WHERE id = ?")) {

            pstmt.setString(1, newStatus);
            pstmt.setString(2, newDate);
            pstmt.setString(3, newTime);
            pstmt.setString(4, id);
            pstmt.executeUpdate();

            // Update the JTable model
            table.setValueAt(newStatus, selectedRow, 10); // Update status
            table.setValueAt(newDate, selectedRow, 0); // Update date
            table.setValueAt(newTime, selectedRow, 1); // Update time
            JOptionPane.showMessageDialog(null, "Status, date, and time updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error updating record.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    } else {
        JOptionPane.showMessageDialog(null, "Status cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

// Function to handle the Delete button action
private void handleDeleteAction(JTable table) {
    int selectedRow = table.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Please select a row to delete.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    int confirmation = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
    if (confirmation == JOptionPane.YES_OPTION) {
        String id = table.getValueAt(selectedRow, 0).toString(); // Fetch ID
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM enquiry_form WHERE id = ?")) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();

            ((DefaultTableModel) table.getModel()).removeRow(selectedRow);
            JOptionPane.showMessageDialog(null, "Record deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            ex.printStackTrace();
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


    private void handleSearchByDate() {
    Date selectedDate = searchDateChooser.getDate();
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    String date = (selectedDate != null) ? dateFormat.format(selectedDate) : null;

    if (date == null) {
        JOptionPane.showMessageDialog(this, "Please select a date.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    JTable enquiryTable = new JTable();

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
         PreparedStatement pstmt = conn.prepareStatement(
             "SELECT date, fullName, email, mobileNo, location, course, looking, mediaReference, status FROM enquiry_form WHERE date = ?")) {

        pstmt.setString(1, date);

        try (ResultSet rs = pstmt.executeQuery()) {

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Date");
            model.addColumn("Full Name");
            model.addColumn("Email");
            model.addColumn("Mobile No");
            model.addColumn("Location");
            model.addColumn("Course");
            model.addColumn("Looking");
            model.addColumn("Media Reference");
            model.addColumn("Status");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("date"),
                        rs.getString("fullName"),
                        rs.getString("email"),
                        rs.getString("mobileNo"),
                        rs.getString("location"),
                        rs.getString("course"),
                        rs.getString("looking"),
                        rs.getString("mediaReference"),
                        rs.getString("status")
                });
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No records found for the selected date.", "Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                enquiryTable.setModel(model);

                TableColumnModel columnModel = enquiryTable.getColumnModel();
                TableColumn statusColumn = columnModel.getColumn(8);
                statusColumn.setCellRenderer(new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                        JTextArea textArea = new JTextArea(value.toString());
                        textArea.setWrapStyleWord(true);
                        textArea.setLineWrap(true);
                        textArea.setFont(new Font("Arial", Font.BOLD, 16));
                        textArea.setOpaque(false);
                        textArea.setEditable(false);

                        JScrollPane scrollPane = new JScrollPane(textArea);
                        scrollPane.setBorder(null);

                        return scrollPane;
                    }
                });

                JFrame tableFrame = new JFrame("Enquiry Details for " + date);
                tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                tableFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
                tableFrame.setLayout(new BorderLayout());

                JScrollPane scrollPane = new JScrollPane(enquiryTable);
                scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

                enquiryTable.setFont(new Font("Arial", Font.PLAIN, 16));
                enquiryTable.setRowHeight(30);
                enquiryTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 18));
                enquiryTable.getTableHeader().setPreferredSize(new Dimension(scrollPane.getWidth(), 40));
                enquiryTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS); 
                
                enquiryTable.setRowHeight(80);

                tableFrame.add(scrollPane, BorderLayout.CENTER);

                tableFrame.setVisible(true);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error fetching data from the database.", "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}



    private void handleClear() {
        dateChooser.setDate(null);
        txtFullName.setText("");
        txtEmail.setText("");
        txtMobileNo.setText("");
        txtLocation.setText("");
        txtCourse.setText("");
        cmbLooking.setSelectedIndex(0);
        cmbMediaReference.setSelectedIndex(0);
        txtStatus.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TelephonicEnquiryForm().setVisible(true);
            }
        });
    }
}
