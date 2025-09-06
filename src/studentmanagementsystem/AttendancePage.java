package studentmanagementsystem;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AttendancePage extends JFrame {

    private JTextField receiptNumberField;
    private JTextField nameField;
    private JTextField surnameField;
    private JTextField branchTextField;
    private JTextField courseTextField;
    private JTextField contactField;
    private JTextField emailField;
    private JTextArea lectureTextArea;
    private JLabel logoLabel;
    private JSpinner inTimeSpinner;
    private JSpinner outTimeSpinner;
    private JDateChooser dateChooser;

    public AttendancePage() {
        setupFrame();
        initializeComponents();
        setVisible(true);
        setLocationRelativeTo(null);
    }

    private void setupFrame() {
        setTitle("Attendance");
        setSize(450, 750);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
    }

    private void initializeComponents() {
        JLabel titleLabel = new JLabel("Attendance Page", SwingConstants.CENTER);
        titleLabel.setBounds(-60, 25, 700, 30);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 25));
        add(titleLabel);

        JLabel receiptNumberLabel = new JLabel("Receipt No.: ");
        receiptNumberLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        receiptNumberLabel.setBounds(50, 100, 150, 30);
        add(receiptNumberLabel);

        receiptNumberField = new JTextField();
        receiptNumberField.setFont(new Font("Poppins", Font.BOLD, 16));
        receiptNumberField.setBounds(200, 100, 200, 30);
        add(receiptNumberField);

        JLabel nameLabel = new JLabel("Full Name: ");
        nameLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        nameLabel.setBounds(50, 150, 150, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font("Poppins", Font.BOLD, 16));
        nameField.setBounds(200, 150, 200, 30);
        nameField.setEditable(false);
        add(nameField);

        JLabel surnameLabel = new JLabel("Father Name: ");
        surnameLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        surnameLabel.setBounds(50, 200, 150, 30);
        add(surnameLabel);

        surnameField = new JTextField();
        surnameField.setFont(new Font("Poppins", Font.BOLD, 16));
        surnameField.setBounds(200, 200, 200, 30);
        surnameField.setEditable(false);
        add(surnameField);

        JLabel contactLabel = new JLabel("CONTACT: "); // Added
        contactLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        contactLabel.setBounds(50, 250, 150, 30);
        add(contactLabel);

        contactField = new JTextField(); // Added
        contactField.setFont(new Font("Poppins", Font.BOLD, 16));
        contactField.setBounds(200, 250, 200, 30);
        contactField.setEditable(false); // Added
        add(contactField);

        JLabel emailLabel = new JLabel("EMAIL: "); // Added
        emailLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        emailLabel.setBounds(50, 300, 150, 30);
        add(emailLabel);

        emailField = new JTextField(); 
        emailField.setFont(new Font("Poppins", Font.BOLD, 16));
        emailField.setBounds(200, 300, 200, 30);
        emailField.setEditable(false); 
        add(emailField);

        JLabel branchLabel = new JLabel("BRANCH: ");
        branchLabel.setBounds(50, 350, 150, 30);
        branchLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        add(branchLabel);

        branchTextField = new JTextField();
        branchTextField.setFont(new Font("Poppins", Font.BOLD, 16));
        branchTextField.setBounds(200, 350, 200, 30);
        branchTextField.setEditable(false);
        add(branchTextField);

        JLabel courseLabel = new JLabel("COURSE: ");
        courseLabel.setBounds(50, 400, 150, 30);
        courseLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        add(courseLabel);

        courseTextField = new JTextField();
        courseTextField.setFont(new Font("Poppins", Font.BOLD, 16));
        courseTextField.setBounds(200, 400, 200, 30);
        add(courseTextField);

        JLabel lectureLabel = new JLabel("Today's Lecture: ");
        lectureLabel.setBounds(50, 450, 150, 30);
        lectureLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        add(lectureLabel);

        lectureTextArea = new JTextArea();
        lectureTextArea.setFont(new Font("Poppins", Font.PLAIN, 16));
        lectureTextArea.setBounds(200, 450, 200, 60);
        lectureTextArea.setLineWrap(true);
        lectureTextArea.setWrapStyleWord(true);
        add(lectureTextArea);

        JLabel lectureTimeLabel = new JLabel("LECTURE TIME: ");
        lectureTimeLabel.setBounds(50, 510, 150, 30);
        lectureTimeLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        add(lectureTimeLabel);

        JLabel inLabel = new JLabel("IN: ");
        inLabel.setBounds(70, 560, 50, 30);
        inLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        add(inLabel);

        inTimeSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor inTimeEditor = new JSpinner.DateEditor(inTimeSpinner, "HH:mm");
        inTimeSpinner.setEditor(inTimeEditor);
        inTimeSpinner.setValue(new Date());
        inTimeSpinner.setFont(new Font("Poppins", Font.BOLD, 16));
        inTimeSpinner.setBounds(100, 560, 100, 30);
        add(inTimeSpinner);

        JLabel outLabel = new JLabel("OUT: ");
        outLabel.setBounds(240, 560, 50, 30);
        outLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        add(outLabel);

        outTimeSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor outTimeEditor = new JSpinner.DateEditor(outTimeSpinner, "HH:mm");
        outTimeSpinner.setEditor(outTimeEditor);
        outTimeSpinner.setValue(new Date());
        outTimeSpinner.setFont(new Font("Poppins", Font.BOLD, 16));
        outTimeSpinner.setBounds(290, 560, 100, 30);
        add(outTimeSpinner);

        JLabel dateLabel = new JLabel("DATE: ");
        dateLabel.setBounds(50, 610, 150, 30);
        dateLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        add(dateLabel);

        dateChooser = new JDateChooser();
        dateChooser.setDate(new Date());
        dateChooser.setBounds(150, 610, 200, 30);
        add(dateChooser);

        JButton addButton = new JButton("Add");
        addButton.setBounds(100, 660, 100, 30);
        addButton.setFont(new Font("Poppins", Font.BOLD, 16));
        addButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add(addButton);

        JButton displayButton = new JButton("Display");
        displayButton.setBounds(250, 660, 100, 30);
        displayButton.setFont(new Font("Poppins", Font.BOLD, 16));
        displayButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add(displayButton);

        ImageIcon originalLogoIcon = new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png"));
        Image scaledLogoImage = originalLogoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon scaledLogoIcon = new ImageIcon(scaledLogoImage);

        logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(20, -30, 150, 150);
        add(logoLabel);

        receiptNumberField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                fetchStudentDetails(receiptNumberField.getText());
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addAttendanceRecord();
            }
        });

        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleDisplay();
            }
        });
    }

    private void fetchStudentDetails(String receiptNo) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM students WHERE id = ?")) {
            stmt.setString(1, receiptNo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                nameField.setText(rs.getString("name"));
                surnameField.setText(rs.getString("surname"));
                contactField.setText(rs.getString("contact"));
                emailField.setText(rs.getString("email"));
                branchTextField.setText(rs.getString("center"));
                
            } else {
                nameField.setText("");
                surnameField.setText("");
                contactField.setText("");
                emailField.setText("");
                branchTextField.setText("");
                
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching student details: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addAttendanceRecord() {
    String receiptNo = receiptNumberField.getText();
    String name = nameField.getText();
    String surname = surnameField.getText();
    String contact = contactField.getText();
    String email = emailField.getText();
    String branch = branchTextField.getText();
    String course = courseTextField.getText();
    String lecture = lectureTextArea.getText();
    SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
    String inTime = timeFormat.format(inTimeSpinner.getValue());
    String outTime = timeFormat.format(outTimeSpinner.getValue());
    String date = new SimpleDateFormat("yyyy-MM-dd").format(dateChooser.getDate());
    
    if (isAttendanceRecordExists(name, surname, date)) {
        JOptionPane.showMessageDialog(this, "Attendance record for " + name + " " + surname + " on " + date + " already exists.", "Duplicate Record", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
         PreparedStatement stmt = conn.prepareStatement("INSERT INTO attendance (receiptNo, name, surname, contact, email, branch, course, lecture, inTime, outTime, date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {
        stmt.setString(1, receiptNo);
        stmt.setString(2, name);
        stmt.setString(3, surname);
        stmt.setString(4, contact);
        stmt.setString(5, email);
        stmt.setString(6, branch);
        stmt.setString(7, course);
        stmt.setString(8, lecture);
        stmt.setString(9, inTime);
        stmt.setString(10, outTime);
        stmt.setString(11, date);

        int rowsAffected = stmt.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Attendance record added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            sendWhatsAppMessage(contact, name, surname, course, lecture, inTime, outTime, date);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add attendance record.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error adding attendance record: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    private void sendWhatsAppMessage(String contact, String name, String surname, String course, String lecture, String inTime, String outTime, String date) {
    if (contact.startsWith("+")) {
        contact = contact.substring(1);
    }
    if (!contact.startsWith("91")) { 
        contact = "91" + contact;
    }

    String message = String.format("Hello,\n\n%s %s\n\nHere is your attendance message for today:\n\n" +
            "Name: %s %s\n" +
            "Course: %s\n" +
            "Today's Lecture: %s\n" +
            "In Time: %s\n" +
            "Out Time: %s\n" +
            "Date: %s",
            name, surname, name, surname, course, lecture, inTime, outTime, date);

    try {
        // Encode the message to handle spaces and special characters
        message = java.net.URLEncoder.encode(message, "UTF-8");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error encoding the message: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String webUrl = "https://web.whatsapp.com/send?phone=" + contact + "&text=" + message;
    String desktopUrl = "whatsapp://send?phone=" + contact + "&text=" + message;

    int option = JOptionPane.showOptionDialog(this, "Where do you want to send the message?",
            "Send WhatsApp Message", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null,
            new String[]{"WhatsApp Web", "WhatsApp Desktop"}, "WhatsApp Web");

    String selectedUrl = (option == JOptionPane.YES_OPTION) ? webUrl : desktopUrl;

    try {
        Desktop.getDesktop().browse(new URI(selectedUrl));
    } catch (IOException | URISyntaxException e) {
        JOptionPane.showMessageDialog(this, "Error opening WhatsApp: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private boolean isAttendanceRecordExists(String name, String surname, String date) {
    String query = "SELECT COUNT(*) FROM attendance WHERE name = ? AND surname = ? AND date = ?";
    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setString(1, name);
        stmt.setString(2, surname);
        stmt.setString(3, date);

        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            int count = rs.getInt(1);
            return count > 0;
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error checking for existing records: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    return false;
}

    
    private void handleDisplay() {
        JFrame frame = new JFrame("Attendance Records");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setResizable(false);

        JTable attendanceTable = new JTable();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Receipt No.");
        model.addColumn("Name");
        model.addColumn("Surname");
        model.addColumn("Branch");
        model.addColumn("Course");
        model.addColumn("Lecture");
        model.addColumn("In Time");
        model.addColumn("Out Time");
        model.addColumn("Date");
        attendanceTable.setModel(model);
        attendanceTable.setFont(new Font("Arial", Font.PLAIN, 16));
        attendanceTable.setRowHeight(30);
        attendanceTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 18));
        attendanceTable.getTableHeader().setPreferredSize(new Dimension(100, 35));

        TableColumnModel columnModel = attendanceTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(100);
        columnModel.getColumn(1).setPreferredWidth(150);
        columnModel.getColumn(2).setPreferredWidth(150);
        columnModel.getColumn(3).setPreferredWidth(150);
        columnModel.getColumn(4).setPreferredWidth(100);
        columnModel.getColumn(5).setPreferredWidth(100);
        columnModel.getColumn(6).setPreferredWidth(100);
        columnModel.getColumn(7).setPreferredWidth(100);
        columnModel.getColumn(8).setPreferredWidth(100);

        columnModel.getColumn(5).setCellRenderer(new BoldWrappingCellRenderer());

        attendanceTable.setRowHeight(80);

        JScrollPane scrollPane = new JScrollPane(attendanceTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("yyyy-MM-dd");
        topPanel.add(dateChooser);

        JButton searchButton = new JButton("Search");
        topPanel.add(searchButton);

        JButton refreshButton = new JButton("Refresh");
        topPanel.add(refreshButton);

        searchButton.addActionListener(e -> {
            Date selectedDate = dateChooser.getDate();
            if (selectedDate != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String formattedDate = sdf.format(selectedDate);
                updateTableData(formattedDate, null, model);
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a date.", "No Date Selected", JOptionPane.WARNING_MESSAGE);
            }
        });

        refreshButton.addActionListener(e -> {
            updateTableData(null, null, model);
            dateChooser.setDate(null);
        });

        updateTableData(null, null, model);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        if (gd.isFullScreenSupported()) {
            gd.setFullScreenWindow(frame);
        } else {
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        }

        frame.setResizable(true);
        frame.setVisible(true);
    }

    private void updateTableData(String date, String branch, DefaultTableModel model) {
        model.setRowCount(0);

        String query = "SELECT * FROM attendance";
        if (date != null) {
            query += " WHERE date = ?";
        }

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
             PreparedStatement stmt = conn.prepareStatement(query)) {

            if (date != null) {
                stmt.setString(1, date);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("receiptNo"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getString("branch"),
                        rs.getString("course"),
                        rs.getString("lecture"),
                        rs.getString("inTime"),
                        rs.getString("outTime"),
                        rs.getString("date")
                });
            }

            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching data from the database.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static class BoldWrappingCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setFont(cell.getFont().deriveFont(Font.BOLD));
            setHorizontalAlignment(SwingConstants.CENTER);
            setVerticalAlignment(SwingConstants.CENTER);
            setToolTipText(value != null ? value.toString() : "");
            setText("<html><div style='text-align: center;'>" + value + "</div></html>");
            return cell;
        }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AttendancePage());
    }
}
}