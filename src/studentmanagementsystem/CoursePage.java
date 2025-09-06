package studentmanagementsystem;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

public class CoursePage extends JFrame {

    private JTextField tfStudentIdCourse;
    private JTextField tfCourseName;
    private JTextArea taLectures;
    private JComboBox<String> cbStatus;
    private JDateChooser dateChooser;
    private JLabel lblStatusMessage;
    private JButton btnSave;
    private JButton btnClear;
    private JButton btnBack;

    public CoursePage() {
        setTitle("Course Information");
        setSize(600, 400);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Set frame background color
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

        JPanel coursePanel = new JPanel();
        coursePanel.setLayout(new GridBagLayout());
        coursePanel.setBorder(BorderFactory.createTitledBorder("Course Information"));
        // Set panel background color
        coursePanel.setBackground(new Color(135, 206, 235));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblStudentIdCourse = new JLabel("Student ID:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        coursePanel.add(lblStudentIdCourse, gbc);

        tfStudentIdCourse = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        coursePanel.add(tfStudentIdCourse, gbc);

        JLabel lblCourseName = new JLabel("Course Name:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        coursePanel.add(lblCourseName, gbc);

        tfCourseName = new JTextField();
        tfCourseName.setEditable(false);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        coursePanel.add(tfCourseName, gbc);

        JLabel lblLectures = new JLabel("Lectures:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        coursePanel.add(lblLectures, gbc);

        taLectures = new JTextArea(5, 20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        coursePanel.add(new JScrollPane(taLectures), gbc);

        JLabel lblStatus = new JLabel("Status:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        coursePanel.add(lblStatus, gbc);

        cbStatus = new JComboBox<>(new String[]{"Running", "Completed"});
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        coursePanel.add(cbStatus, gbc);

        JLabel lblDate = new JLabel("Date:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        coursePanel.add(lblDate, gbc);

        dateChooser = new JDateChooser();
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        coursePanel.add(dateChooser, gbc);

        lblStatusMessage = new JLabel("");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.NONE;
        coursePanel.add(lblStatusMessage, gbc);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        btnSave = new JButton("Save");
        btnClear = new JButton("Clear");
        btnBack = new JButton("Back");

        buttonPanel.add(btnSave);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnBack);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.EAST;
        coursePanel.add(buttonPanel, gbc);

        add(coursePanel, BorderLayout.CENTER);

        // Add DocumentListener to JTextField
        tfStudentIdCourse.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                fetchStudentInformation();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                fetchStudentInformation();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // This method is not used but must be implemented
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveCourseInformation();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearCourseInformation();
            }
        });

        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void fetchStudentInformation() {
        String studentId = tfStudentIdCourse.getText();
        if (studentId.isEmpty()) {
            tfCourseName.setText("");
            return;
        }

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "")) {
            String query = "SELECT course FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                tfCourseName.setText(rs.getString("course"));
            } else {
                tfCourseName.setText("");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error fetching student information: " + ex.getMessage());
        }
    }

    private void saveCourseInformation() {
        String studentId = tfStudentIdCourse.getText();
        String courseName = tfCourseName.getText();
        String lectures = taLectures.getText();
        String status = (String) cbStatus.getSelectedItem();
        Date date = dateChooser.getDate();

        if (studentId.isEmpty() || courseName.isEmpty() || lectures.isEmpty() || date == null) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        boolean lectureStatusExists = isLectureStatusExists(studentId, courseName, lectures, status);

        if (lectureStatusExists) {
            JOptionPane.showMessageDialog(this, "Lecture status is already set for this lecture: " + lectures,
                    "Lecture Status", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Save the course information to the database
        insertCourseInformation(studentId, courseName, lectures, status, new java.sql.Date(date.getTime()));

        if (status.equals("Completed")) {
            lblStatusMessage.setText("Lecture Completed on " + date.toString());
        } else {
            lblStatusMessage.setText("Lecture Started on " + date.toString());
        }

        JOptionPane.showMessageDialog(this, "Course information saved!");
    }

    private boolean isLectureStatusExists(String studentId, String courseName, String lectures, String status) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "")) {
            String query = "SELECT COUNT(*) FROM courses WHERE student_id = ? AND course_name = ? AND lectures = ? AND status = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, studentId);
            ps.setString(2, courseName);
            ps.setString(3, lectures);
            ps.setString(4, status);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                return count > 0; // Return true if status already exists
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error checking lecture status: " + ex.getMessage());
        }
        return false;
    }

    private void insertCourseInformation(String studentId, String courseName, String lectures, String status, java.sql.Date date) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "")) {
            String query = "INSERT INTO courses (student_id, course_name, lectures, status, date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, studentId);
            ps.setString(2, courseName);
            ps.setString(3, lectures);
            ps.setString(4, status);
            ps.setDate(5, date);
            ps.executeUpdate();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving course information: " + ex.getMessage());
        }
    }

    private void clearCourseInformation() {
        tfStudentIdCourse.setText("");
        tfCourseName.setText("");
        taLectures.setText("");
        cbStatus.setSelectedIndex(0);
        dateChooser.setDate(null);
        lblStatusMessage.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CoursePage coursePage = new CoursePage();
            coursePage.setVisible(true);
        });
    }
}
