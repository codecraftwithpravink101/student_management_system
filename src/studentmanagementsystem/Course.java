package studentmanagementsystem;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

public class Course extends JFrame {

    private JTextField tfStudentId;
    private JTextPane taStudentDetails;
    private JTextPane taCourseDetails;
    private CustomCalendarPanel calendarPanel;

    private Connection connection;
    private int currentYear = LocalDate.now().getYear();
    private int currentMonth = LocalDate.now().getMonthValue();
    private LocalDate today = LocalDate.now();

    public Course() {
        setTitle("Course Management");
        setSize(1200, 700);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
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
        
        int panelWidth = 370;
        int panelHeight = 600;
        Color panelColor = Color.WHITE;
        Font textFont = new Font("Arial", Font.PLAIN, 18);

        JPanel leftPanel = new JPanel();
        leftPanel.setBounds(20, 50, panelWidth, panelHeight);
        leftPanel.setBackground(panelColor);
        leftPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));
        leftPanel.setLayout(new BorderLayout());
        add(leftPanel);

        taStudentDetails = new JTextPane();
        taStudentDetails.setEditable(false);
        taStudentDetails.setFont(textFont);
        leftPanel.add(new JScrollPane(taStudentDetails), BorderLayout.CENTER);

        JPanel centerPanel = new JPanel();
        centerPanel.setBounds(420, 50, panelWidth, panelHeight);
        centerPanel.setBackground(panelColor);
        centerPanel.setBorder(BorderFactory.createTitledBorder("Course Details"));
        centerPanel.setLayout(new BorderLayout());
        add(centerPanel);

        taCourseDetails = new JTextPane();
        taCourseDetails.setEditable(false);
        taCourseDetails.setFont(textFont);
        centerPanel.add(new JScrollPane(taCourseDetails), BorderLayout.CENTER);

        JPanel rightPanel = new JPanel();
        rightPanel.setBounds(820, 50, 360, 600);
        rightPanel.setBackground(panelColor);
        rightPanel.setBorder(BorderFactory.createTitledBorder("Attendance"));
        rightPanel.setLayout(new BorderLayout());
        add(rightPanel);

        JPanel calendarPanelContainer = new JPanel();
        calendarPanelContainer.setLayout(new BorderLayout());
        rightPanel.add(calendarPanelContainer, BorderLayout.CENTER);

        JPanel monthNavigationPanel = new JPanel();
        monthNavigationPanel.setLayout(new GridLayout(1, 3));
        calendarPanelContainer.add(monthNavigationPanel, BorderLayout.NORTH);

        JButton prevMonthButton = new JButton("Prev Month");
        prevMonthButton.addActionListener(e -> changeMonth(-1));
        monthNavigationPanel.add(prevMonthButton);

        JButton currentMonthButton = new JButton(String.format("%s %d", getMonthName(currentMonth), currentYear));
        currentMonthButton.setEnabled(false);
        monthNavigationPanel.add(currentMonthButton);

        JButton nextMonthButton = new JButton("Next Month");
        nextMonthButton.addActionListener(e -> changeMonth(1));
        monthNavigationPanel.add(nextMonthButton);

        calendarPanel = new CustomCalendarPanel(currentYear, currentMonth, new HashMap<>(), today);
        calendarPanelContainer.add(calendarPanel, BorderLayout.CENTER);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBounds(720, 20, 100, 25);
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fetchStudentReport();
            }
            });
        add(refreshButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(830, 20, 80, 25);
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tfStudentId.setText("");
                taStudentDetails.setText("");
                taCourseDetails.setText("");
                calendarPanel.updateCalendar(currentYear, currentMonth, new HashMap<>(), today);
            }
            });
        add(clearButton);

        JButton openCoursePageButton = new JButton("Open Course Page");
        openCoursePageButton.setBounds(920, 20, 150, 25);
        openCoursePageButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            new CoursePage().setVisible(true);
            }
            });
    add(openCoursePageButton);

        JPanel yearNavigationPanel = new JPanel();
        yearNavigationPanel.setLayout(new GridLayout(1, 2));
        calendarPanelContainer.add(yearNavigationPanel, BorderLayout.SOUTH);

        JButton prevYearButton = new JButton("Prev Year");
        prevYearButton.addActionListener(e -> changeYear(-1));
        yearNavigationPanel.add(prevYearButton);

        JButton nextYearButton = new JButton("Next Year");
        nextYearButton.addActionListener(e -> changeYear(1));
        yearNavigationPanel.add(nextYearButton);

        tfStudentId = new JTextField();
        tfStudentId.setBounds(420, 20, 200, 25);
        add(tfStudentId);

        JButton fetchButton = new JButton("Fetch");
        fetchButton.setBounds(630, 20, 80, 25);
        fetchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fetchStudentReport();
            }
        });
        add(fetchButton);

        initializeDatabaseConnection();
    }

    private void initializeDatabaseConnection() {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error connecting to database.");
        }
    }

   private void fetchStudentReport() {
    String studentId = tfStudentId.getText().trim();
    if (studentId.isEmpty()) {
        taStudentDetails.setText("Please enter a student ID.");
        return;
    }

    taStudentDetails.setText(""); // Clear previous details
    taCourseDetails.setText("");
    calendarPanel.updateCalendar(currentYear, currentMonth, new HashMap<>(), today);

    try {
        // Fetch student details
        String studentQuery = "SELECT * FROM students WHERE id = ?";
        PreparedStatement studentStmt = connection.prepareStatement(studentQuery);
        studentStmt.setString(1, studentId);
        ResultSet studentRs = studentStmt.executeQuery();

        if (!studentRs.next()) {
            taStudentDetails.setText("No student found with ID: " + studentId);
            return;
        }

        // Format and set student details
        String studentDetails = String.format(
            "Admission Details\nStudent ID: %s\nFull Name: %s %s\nDate of Birth: %s\nGender: %s\nAddress: %s\nContact: %s\nEmail: %s\nDate of Admission: %s\n\n",
            studentRs.getString("id"),
            studentRs.getString("name"),
            studentRs.getString("surname"),
            studentRs.getString("dob"),
            studentRs.getString("gender"),
            studentRs.getString("address"),
            studentRs.getString("contact"),
            studentRs.getString("email"),
            studentRs.getString("admission_date")
        );
        taStudentDetails.setText(studentDetails); // Set initial details

        // Fetch payment receipt details
        String paymentQuery = "SELECT * FROM payment_receipts WHERE receipt_no = ?";
        PreparedStatement paymentStmt = connection.prepareStatement(paymentQuery);
        paymentStmt.setString(1, studentId); // Assuming receipt_no is the same as student ID
        ResultSet paymentRs = paymentStmt.executeQuery();

        StringBuilder paymentDetails = new StringBuilder(); // Use StringBuilder for payment details
        if (paymentRs.next()) {
            paymentDetails.append(String.format(
                "Payment Details\nTotal Amount: %.2f\nPaid Amount: %.2f\nBalance: %.2f\nReceived By: %s\n",
                paymentRs.getDouble("total_amount"),
                paymentRs.getDouble("paid_amount"),
                paymentRs.getDouble("balance"),
                paymentRs.getString("received_by")
            ));
        } else {
            paymentDetails.append("No payment details found for student ID: " + studentId + "\n");
        }

        taStudentDetails.setText(taStudentDetails.getText() + paymentDetails.toString()); // Append payment details

        // Fetch and display student photo (after payment details)
        Blob photoBlob = studentRs.getBlob("photo");
        if (photoBlob != null) {
            byte[] photoBytes = photoBlob.getBytes(1, (int) photoBlob.length());
            ImageIcon photoIcon = new ImageIcon(photoBytes);
            Image scaledImage = photoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            taStudentDetails.insertIcon(new ImageIcon(scaledImage)); // Insert the image
        } else {
            taStudentDetails.setText(taStudentDetails.getText() + "No photo available.\n"); // Append message if photo is not available
        }

        // Continue with fetching courses related to the student
        String courseQuery = "SELECT * FROM courses WHERE student_id = ?";
        PreparedStatement courseStmt = connection.prepareStatement(courseQuery);
        courseStmt.setString(1, studentId);
        ResultSet courseRs = courseStmt.executeQuery();

        StyledDocument doc = taCourseDetails.getStyledDocument();
        Style boldStyle = doc.addStyle("Bold", null);
        StyleConstants.setBold(boldStyle, true);

        Set<String> displayedCourses = new HashSet<>();
        Set<String> displayedLectures = new HashSet<>();

        while (courseRs.next()) {
            String courseName = courseRs.getString("course_name").trim().toLowerCase();
            String lecture = courseRs.getString("lectures").trim().toLowerCase();
            String status = courseRs.getString("status");
            Date date = courseRs.getDate("date");

            if (!displayedCourses.contains(courseName)) {
                doc.insertString(doc.getLength(), "Course Name: ", boldStyle);
                doc.insertString(doc.getLength(), courseRs.getString("course_name") + "\n", null);
                displayedCourses.add(courseName);
            }

            if (!displayedLectures.contains(lecture)) {
                doc.insertString(doc.getLength(), "Lecture: ", boldStyle);
                doc.insertString(doc.getLength(), courseRs.getString("lectures") + "\n", null);
                displayedLectures.add(lecture);
            }

            doc.insertString(doc.getLength(), "Status: ", boldStyle);
            doc.insertString(doc.getLength(), status + "\n", null);

            if (status.equals("Running")) {
                doc.insertString(doc.getLength(), "Started on: ", boldStyle);
                doc.insertString(doc.getLength(), date.toString() + "\n\n", null);
            } else if (status.equals("Completed")) {
                doc.insertString(doc.getLength(), "Completed on: ", boldStyle);
                doc.insertString(doc.getLength(), date.toString() + "\n\n", null);
            }
        }

        // Fetch attendance records for the student
        String attendanceQuery = "SELECT date FROM attendance WHERE receiptNo = ?";
        PreparedStatement attendanceStmt = connection.prepareStatement(attendanceQuery);
        attendanceStmt.setString(1, studentId);
        ResultSet attendanceRs = attendanceStmt.executeQuery();

        Map<LocalDate, Boolean> attendanceMap = new HashMap<>();
        int totalPresentDays = 0;
        int presentDaysInCurrentMonth = 0;

        while (attendanceRs.next()) {
            LocalDate date = attendanceRs.getDate("date").toLocalDate();
            attendanceMap.put(date, true);
            totalPresentDays++;
            if (date.getMonthValue() == currentMonth && date.getYear() == currentYear) {
                presentDaysInCurrentMonth++;
            }
        }

        calendarPanel.updateCalendar(currentYear, currentMonth, attendanceMap, today);

    } catch (SQLException | BadLocationException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error fetching student report: " + ex.getMessage());
    }
}



    private void changeMonth(int delta) {
        currentMonth += delta;
        if (currentMonth < 1) {
            currentMonth = 12;
            currentYear--;
        } else if (currentMonth > 12) {
            currentMonth = 1;
            currentYear++;
        }
        updateCalendarPanel();
    }

    private void changeYear(int delta) {
        currentYear += delta;
        updateCalendarPanel();
    }

    private void updateCalendarPanel() {
        String monthName = getMonthName(currentMonth);
        ((JButton) ((JPanel) calendarPanel.getParent().getComponent(0)).getComponent(1)).setText(String.format("%s %d", monthName, currentYear));
        fetchStudentReport();
    }

    private String getMonthName(int month) {
        return LocalDate.of(0, month, 1).getMonth().toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Course().setVisible(true));
    }


class CustomCalendarPanel extends JPanel {

    private int year;
    private int month;
    private Map<LocalDate, Boolean> attendanceMap;
    private LocalDate today;
    private int totalPresentDays;
    private int presentDaysInCurrentMonth;

    public CustomCalendarPanel(int year, int month, Map<LocalDate, Boolean> attendanceMap, LocalDate today) {
        this.year = year;
        this.month = month;
        this.attendanceMap = attendanceMap;
        this.today = today;
        setPreferredSize(new Dimension(350, 400)); 
        updateCalendar(year, month, attendanceMap, today);
    }

    public void updateCalendar(int year, int month, Map<LocalDate, Boolean> attendanceMap, LocalDate today) {
        this.year = year;
        this.month = month;
        this.attendanceMap = attendanceMap;
        this.today = today;
        calculateAttendance();
        repaint();
    }

    private void calculateAttendance() {
        totalPresentDays = 0;
        presentDaysInCurrentMonth = 0;

        for (LocalDate date : attendanceMap.keySet()) {
            if (attendanceMap.get(date)) {
                totalPresentDays++;
                if (date.getMonthValue() == month && date.getYear() == year) {
                    presentDaysInCurrentMonth++;
                }
            }
        }
    }

    @Override
    
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g;
    int cellSize = 50;
    int x = 0;
    int y = 0;
    int daysInWeek = 7;

    g2d.setColor(Color.WHITE);
    g2d.fillRect(0, 0, getWidth(), getHeight());

    g2d.setColor(Color.BLACK);
    g2d.setFont(new Font("Arial", Font.BOLD, 16));
    String header = String.format("%s %d", LocalDate.of(year, month, 1).getMonth().name(), year);
    g2d.drawString(header, (getWidth() - g2d.getFontMetrics().stringWidth(header)) / 2, 20);

    g2d.setFont(new Font("Arial", Font.BOLD, 13));
    String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    for (int i = 0; i < days.length; i++) {
        g2d.drawString(days[i], x + (i * cellSize) + 15, y + 40);
    }

    LocalDate firstDayOfMonth = LocalDate.of(year, month, 1);
    int startDay = firstDayOfMonth.getDayOfWeek().getValue() % daysInWeek; 
    int numDaysInMonth = firstDayOfMonth.lengthOfMonth();

    x = startDay * cellSize; 
    y = 60;

    for (int day = 1; day <= numDaysInMonth; day++) {
        LocalDate date = LocalDate.of(year, month, day);
        boolean isPresent = attendanceMap.getOrDefault(date, false);
        boolean isToday = date.equals(today);
        Color fillColor;

        if (date.isAfter(today)) {
            fillColor = Color.WHITE;
        } else if (isPresent) {
            fillColor = Color.GREEN;
        } else {
            fillColor = Color.RED;
        }

        g2d.setColor(fillColor);
        g2d.fillRect(x, y, cellSize, cellSize);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x, y, cellSize, cellSize);

        g2d.setFont(new Font("Arial", Font.BOLD, 16)); 
        g2d.drawString(String.valueOf(day), x + (cellSize / 2) - 10, y + (cellSize / 2) + 5);

        x += cellSize;
        if ((startDay + day) % daysInWeek == 0) { 
            x = 0;
            y += cellSize;
        }
    }

    g2d.setColor(Color.GRAY);
    g2d.setFont(new Font("Arial", Font.BOLD, 18));
    g2d.drawString("Total Attendance: " + totalPresentDays, 10, y + 90);
    g2d.drawString("Monthly Attendance: " + presentDaysInCurrentMonth, 10, y + 120);
}
}

}