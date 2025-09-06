package studentmanagementsystem;

import com.toedter.calendar.JDateChooser;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class AddStudentPage extends JFrame {

    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, pl1, admissionDateLabel, logoLabel, idLabel;
    Font f1, f;
    JTextField tf1, tf2, tf3, tf4, courseField, location;
    JPanel p1;
    JButton b1, b2, b3;
    JDateChooser dateChooser, admissionDateChooser;
    JRadioButton male, female;
    JTextArea ta1;
    JScrollPane scrollPane;

    AddStudentPage(){
        super("Add Student");
        setSize(750, 750);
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

        ImageIcon originalLogoIcon = new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png"));
        Image scaledLogoImage = originalLogoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon scaledLogoIcon = new ImageIcon(scaledLogoImage);

        logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(25, -35, 150, 150);
        add(logoLabel);

        l1 = new JLabel("Admission Form", SwingConstants.CENTER);
        l1.setFont(new Font("Poppins", Font.BOLD, 30));
        l1.setBounds(250, 20, 300, 50);
        add(l1);

        l2 = new JLabel("ID: ");
        l2.setFont(new Font("Poppins", Font.BOLD, 16));
        l2.setBounds(50, 80, 100, 30);
        add(l2);

        idLabel = new JLabel();
        idLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        idLabel.setBounds(160, 80, 30, 30);
        idLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        idLabel.setOpaque(true);
        idLabel.setBackground(Color.WHITE);
        add(idLabel);

        l3 = new JLabel("Full Name: ");
        l3.setFont(new Font("Poppins", Font.BOLD, 16));
        l3.setBounds(50, 130, 100, 30);
        add(l3);

        tf1 = new JTextField(15);
        tf1.setFont(new Font("Poppins", Font.BOLD, 16));
        tf1.setBounds(160, 130, 200, 30);
        add(tf1);

        l4 = new JLabel("Father Name: ");
        l4.setFont(new Font("Poppins", Font.BOLD, 16));
        l4.setBounds(50, 180, 110, 30);
        add(l4);

        tf2 = new JTextField(15);
        tf2.setFont(new Font("Poppins", Font.BOLD, 16));
        tf2.setBounds(160, 180, 200, 30);
        add(tf2); 

        l5 = new JLabel("Date Of Birth: ");
        l5.setFont(new Font("Poppins", Font.BOLD, 16));
        l5.setBounds(50, 230, 120, 30);
        add(l5);

        dateChooser = new JDateChooser();
        dateChooser.setFont(new Font("Poppins", Font.BOLD, 16));
        dateChooser.setBounds(160, 230, 200, 30);
        add(dateChooser);

        l6 = new JLabel("Gender: ");
        l6.setFont(new Font("Poppins", Font.BOLD, 16));
        l6.setForeground(Color.BLACK);
        l6.setBounds(50, 280, 120, 30);
        add(l6);

        male = new JRadioButton("Male");
        male.setFont(new Font("Poppins", Font.BOLD, 16));
        male.setForeground(Color.BLACK);
        male.setOpaque(false);
        male.setBounds(160, 280, 80, 30);
        add(male);

        female = new JRadioButton("Female");
        female.setFont(new Font("Poppins", Font.BOLD, 16));
        female.setForeground(Color.BLACK);
        female.setOpaque(false);
        female.setBounds(240, 280, 100, 30);
        add(female);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        l7 = new JLabel("Address: ");
        l7.setFont(new Font("Poppins", Font.BOLD, 16));
        l7.setForeground(Color.BLACK);
        l7.setBounds(50, 330, 120, 30);
        add(l7);

        ta1 = new JTextArea();
        ta1.setFont(new Font("Poppins", Font.BOLD, 16));
        ta1.setLineWrap(true);
        ta1.setWrapStyleWord(true);

        scrollPane = new JScrollPane(ta1);
        scrollPane.setBounds(160, 330, 200, 100);
        add(scrollPane);

        l8 = new JLabel("Contact: ");
        l8.setFont(new Font("Poppins", Font.BOLD, 16));
        l8.setForeground(Color.BLACK);
        l8.setBounds(50, 440, 120, 30);
        add(l8);

        tf3 = new JTextField(15);
        tf3.setFont(new Font("Poppins", Font.BOLD, 16));
        tf3.setBounds(160, 440, 200, 30);
        add(tf3);

        l9 = new JLabel("Email: ");
        l9.setFont(new Font("Poppins", Font.BOLD, 16));
        l9.setForeground(Color.BLACK);
        l9.setBounds(50, 490, 120, 30);
        add(l9);

        tf4 = new JTextField(15);
        tf4.setFont(new Font("Poppins", Font.BOLD, 16));
        tf4.setBounds(160, 490, 200, 30);
        add(tf4);

        JLabel locationLabel = new JLabel("Center: ");
        locationLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        locationLabel.setBounds(50, 540, 120, 30);
        add(locationLabel);

        location = new JTextField();
        location.setFont(new Font("Poppins", Font.BOLD, 16));
        location.setBounds(160, 540, 200, 30);
        add(location);

        JLabel courseLabel = new JLabel("Course: ");
        courseLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        courseLabel.setBounds(50, 590, 120, 30);
        add(courseLabel);

        courseField = new JTextField(15);
        courseField.setFont(new Font("Poppins", Font.BOLD, 16));
        courseField.setBounds(160, 590, 200, 30);
        add(courseField);

        admissionDateLabel = new JLabel("Admission Date: ");
        admissionDateLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        admissionDateLabel.setForeground(Color.BLACK);
        admissionDateLabel.setBounds(390, 540, 150, 30);
        add(admissionDateLabel);

        admissionDateChooser = new JDateChooser();
        admissionDateChooser.setFont(new Font("Poppins", Font.BOLD, 16));
        admissionDateChooser.setBounds(525, 540, 200, 30);
        add(admissionDateChooser);

        p1 = new JPanel();
        p1.setBackground(Color.WHITE);
        p1.setBounds(450, 130, 150, 150);
        p1.setLayout(null);
        add(p1);

        pl1 = new JLabel("No Photo Selected", JLabel.CENTER);
        pl1.setFont(new Font("Poppins", Font.BOLD, 16));
        pl1.setBounds(0, 0, 150, 150);
        pl1.setBorder(BorderFactory.createLineBorder(Color.white));
        p1.add(pl1);

        b1 = new JButton("Upload");
        b1.setFont(new Font("Poppins", Font.BOLD, 14));
        b1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b1.setBounds(450, 290, 150, 30);
        add(b1);

        b2 = new JButton("Save");
        b2.setFont(new Font("Poppins", Font.BOLD, 14));
        b2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b2.setBounds(200, 650, 100, 40);
        add(b2);

        b3 = new JButton("Cancel");
        b3.setFont(new Font("Poppins", Font.BOLD, 14));
        b3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b3.setBounds(320, 650, 100, 40);
        add(b3);

        setNewID();

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileFilter(new FileNameExtensionFilter("Image files", ImageIO.getReaderFileSuffixes()));
                int result = fileChooser.showOpenDialog(null);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    try {
                        BufferedImage img = ImageIO.read(file);
                        ImageIcon icon = new ImageIcon(img.getScaledInstance(150, 150, Image.SCALE_SMOOTH));
                        pl1.setIcon(icon);
                        pl1.setText("");
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveStudent();
            }
        });

        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void setNewID() {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
            stmt = con.createStatement();
            String sql = "SELECT MAX(id) AS id FROM students";
            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                String lastID = rs.getString("id");
                if (lastID != null) {
                    int newID = Integer.parseInt(lastID) + 1;
                    idLabel.setText(String.valueOf(newID));
                } else {
                    idLabel.setText("1"); // Start from 1 if no records are present
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating new ID.", "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    private void saveStudent() {
    String id = idLabel.getText().trim();
    String name = tf1.getText().trim();
    String surname = tf2.getText().trim();
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    String dob = sdf.format(dateChooser.getDate());
    String gender = male.isSelected() ? "Male" : "Female";
    String address = ta1.getText().trim();
    String contact = tf3.getText().trim();
    String email = tf4.getText().trim();
    String course = courseField.getText().trim();
    String locationText = location.getText().trim();
    String admissionDate = sdf.format(admissionDateChooser.getDate());

    // Validate ID
    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "ID is required.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Validate Contact Number
    if (!contact.matches("\\+91\\d{10}")) {
        JOptionPane.showMessageDialog(this, "Contact number must start with +91 followed by exactly 10 digits.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Validate Email
    if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
        JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Check if contact number or email already exists
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");

        // Check if contact number already exists
        String checkContactSQL = "SELECT id FROM students WHERE contact = ?";
        ps = con.prepareStatement(checkContactSQL);
        ps.setString(1, contact);
        rs = ps.executeQuery();
        if (rs.next()) {
            JOptionPane.showMessageDialog(this, "Contact number already exists.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if email already exists
        String checkEmailSQL = "SELECT id FROM students WHERE email = ?";
        ps.close(); // Close the previous PreparedStatement
        ps = con.prepareStatement(checkEmailSQL);
        ps.setString(1, email);
        rs = ps.executeQuery();
        if (rs.next()) {
            JOptionPane.showMessageDialog(this, "Email address already exists.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Proceed with inserting new student data
        String sql = "INSERT INTO students (id, name, surname, dob, gender, address, contact, email, course, center, admission_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        ps.close(); // Close the previous PreparedStatement
        ps = con.prepareStatement(sql);
        ps.setString(1, id);
        ps.setString(2, name);
        ps.setString(3, surname);
        ps.setString(4, dob);
        ps.setString(5, gender);
        ps.setString(6, address);
        ps.setString(7, contact);
        ps.setString(8, email);
        ps.setString(9, course);
        ps.setString(10, locationText);
        ps.setString(11, admissionDate);

        // Execute update
        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        clearFields();
        setNewID(); // Update ID after saving
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error saving student data.", "Error", JOptionPane.ERROR_MESSAGE);
    } finally { 
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}

    private void clearFields() {
        idLabel.setText("");
        tf1.setText("");
        tf2.setText("");
        dateChooser.setDate(null);
        male.setSelected(false);
        female.setSelected(false);
        ta1.setText("");
        tf3.setText("");
        tf4.setText("");
        courseField.setText("");
        location.setText("");
        admissionDateChooser.setDate(null);
        pl1.setIcon(new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png")));
        pl1.setText("No Photo Selected");
    }

    public static void main(String[] args) {
        new AddStudentPage().setVisible(true);
    }
}
