package studentmanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.sql.*;
import javax.imageio.ImageIO;
import java.sql.Connection;
import javax.swing.table.DefaultTableCellRenderer;
import java.util.regex.Pattern;

public class BranchOpener extends JFrame {
    private Connection con;
    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField filterField;

    public BranchOpener() {
        try {
            setTitle("Student List");
            setIconImage(new ImageIcon(this.getClass().getResource("image/education1.png")).getImage());
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            initializeUI();
            System.out.println("UI Initialized");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error initializing application: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(135, 206, 235)); // Sky blue background

        String[] columnNames = {"ID", "Full Name", "Father Name", "DOB", "Gender", "Address", "Contact", "Email", "Center", "Course", "Photo", "Admission Date"};
        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(100);
        table.setFont(new Font("Arial", Font.PLAIN, 18));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 20));

        table.getColumnModel().getColumn(10).setCellRenderer(new ImageRenderer());

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        fetchAndDisplayAllData();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JLabel rowCountLabel = new JLabel("Number of rows: " + model.getRowCount());
        rowCountLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        add(rowCountLabel, BorderLayout.NORTH);

        filterField = new JTextField();
        filterField.setPreferredSize(new Dimension(200, 30));
        filterField.setFont(new Font("Arial", Font.PLAIN, 18)); // Arial font for search box
        filterField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateRowFilter();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateRowFilter();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateRowFilter();
            }

            private void updateRowFilter() {
                String text = filterField.getText();
                if (text.trim().length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    String regex = "(?i)^" + Pattern.quote(text.trim());
                    sorter.setRowFilter(RowFilter.regexFilter(regex));
                }
            }
        });

        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(filterField);
        searchPanel.setFont(new Font("Arial", Font.PLAIN, 18));
        add(searchPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(buttonFont);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setFont(buttonFont);

        JButton editButton = new JButton("Edit");
        editButton.setFont(buttonFont);

        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(editButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> fetchAndDisplayAllData());

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String id = model.getValueAt(selectedRow, 0).toString();
                deleteStudent(id);
                fetchAndDisplayAllData();
            } else {
                JOptionPane.showMessageDialog(null, "Please select a row to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                openEditDialog(selectedRow);
            } else {
                JOptionPane.showMessageDialog(null, "Please select a row to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });
        revalidate();
        repaint();
    }

    private void openEditDialog(int selectedRow) {
        JDialog editDialog = new JDialog(this, "Edit Student Details", true);
        editDialog.setLayout(new GridLayout(12, 2, 10, 10));
        editDialog.setSize(400, 700);
        editDialog.setLocationRelativeTo(this);

        String id = model.getValueAt(selectedRow, 0).toString();
        String name = model.getValueAt(selectedRow, 1).toString();
        String surname = model.getValueAt(selectedRow, 2).toString();
        String dob = model.getValueAt(selectedRow, 3).toString();
        String gender = model.getValueAt(selectedRow, 4).toString();
        String address = model.getValueAt(selectedRow, 5).toString();
        String contact = model.getValueAt(selectedRow, 6).toString();
        String email = model.getValueAt(selectedRow, 7).toString();
        String center = model.getValueAt(selectedRow, 8).toString();
        String course = model.getValueAt(selectedRow, 9).toString();
        ImageIcon currentPhoto = (ImageIcon) model.getValueAt(selectedRow, 10);
        String admissiondate = model.getValueAt(selectedRow, 11).toString();

        JTextField nameField = new JTextField(name);
        JTextField surnameField = new JTextField(surname);
        JTextField dobField = new JTextField(dob);
        JTextField genderField = new JTextField(gender);
        JTextField addressField = new JTextField(address);
        JTextField contactField = new JTextField(contact);
        JTextField emailField = new JTextField(email);
        JTextField centerField = new JTextField(center);
        JTextField courseField = new JTextField(course);

        editDialog.add(new JLabel("Full Name:"));
        editDialog.add(nameField);
        editDialog.add(new JLabel("Father Name:"));
        editDialog.add(surnameField);
        editDialog.add(new JLabel("DOB:"));
        editDialog.add(dobField);
        editDialog.add(new JLabel("Gender:"));
        editDialog.add(genderField);
        editDialog.add(new JLabel("Address:"));
        editDialog.add(addressField);
        editDialog.add(new JLabel("Contact:"));
        editDialog.add(contactField);
        editDialog.add(new JLabel("Email:"));
        editDialog.add(emailField);
        editDialog.add(new JLabel("Center:"));
        editDialog.add(centerField);
        editDialog.add(new JLabel("Course:"));
        editDialog.add(courseField);

        JLabel photoLabel = new JLabel("Photo:");
        photoLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        editDialog.add(photoLabel);

        JButton choosePhotoButton = new JButton("Choose Photo");
        choosePhotoButton.setFont(new Font("Arial", Font.PLAIN, 16));
        editDialog.add(choosePhotoButton);

        JLabel photoPreview = new JLabel();
        photoPreview.setIcon(currentPhoto);
        photoPreview.setHorizontalAlignment(JLabel.CENTER);
        photoPreview.setPreferredSize(new Dimension(100, 100));
        editDialog.add(photoPreview);

        choosePhotoButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showOpenDialog(editDialog);
            if (option == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                try {
                    BufferedImage img = ImageIO.read(selectedFile);
                    ImageIcon newPhotoIcon = new ImageIcon(img.getScaledInstance(100, 100, Image.SCALE_SMOOTH));
                    photoPreview.setIcon(newPhotoIcon);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(editDialog, "Error loading image: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton updateButton = new JButton("Update");
        updateButton.setFont(new Font("Arial", Font.BOLD, 16));
        editDialog.add(updateButton);

        updateButton.addActionListener(e -> {
            String newName = nameField.getText();
            String newSurname = surnameField.getText();
            String newDob = dobField.getText();
            String newGender = genderField.getText();
            String newAddress = addressField.getText();
            String newContact = contactField.getText();
            String newEmail = emailField.getText();
            String newCenter = centerField.getText();
            String newCourse = courseField.getText();
            ImageIcon newPhoto = (ImageIcon) photoPreview.getIcon();

            updateStudentInDatabase(id, newName, newSurname, newDob, newGender, newAddress, newContact, newEmail, newCenter, newCourse, newPhoto);
            editDialog.dispose();
            fetchAndDisplayAllData();
        });

        editDialog.setVisible(true);
    }

    private void updateStudentInDatabase(String id, String name, String surname, String dob, String gender, String address, String contact, String email, String center, String course, ImageIcon photo) {
        try {
            if (con == null || con.isClosed()) {
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
            }

            String query = "UPDATE students SET name=?, surname=?, dob=?, gender=?, address=?, contact=?, email=?, center=?, course=?, photo=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setString(2, surname);
            pst.setString(3, dob);
            pst.setString(4, gender);
            pst.setString(5, address);
            pst.setString(6, contact);
            pst.setString(7, email);
            pst.setString(8, center);
            pst.setString(9, course);

            Image img = photo != null ? photo.getImage() : new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB); // Default to empty image if null
            BufferedImage bufferedImg = new BufferedImage(img.getWidth(null), img.getHeight(null), BufferedImage.TYPE_INT_ARGB);
            Graphics2D bGr = bufferedImg.createGraphics();
            bGr.drawImage(img, 0, 0, null);
            bGr.dispose();

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(bufferedImg, "png", baos);
            byte[] imageInByte = baos.toByteArray();
            pst.setBytes(10, imageInByte);

            pst.setString(11, id);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Student updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error updating student: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent(String id) {
    try {
        // Confirmation dialog
        int response = JOptionPane.showConfirmDialog(null, 
                "Are you sure you want to delete this student?", 
                "Confirm Deletion", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE);
        
        if (response == JOptionPane.YES_OPTION) {
            if (con == null || con.isClosed()) {
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
            }

            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, id);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Student deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Deletion canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error deleting student: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}


    private void fetchAndDisplayAllData() {
    model.setRowCount(0); // Clear existing data

    try {
        if (con == null || con.isClosed()) {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/admin", "root", "");
        }

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            String id = rs.getString("id");
            String name = rs.getString("name");
            String surname = rs.getString("surname");
            String dob = rs.getString("dob");
            String gender = rs.getString("gender");
            String address = rs.getString("address");
            String contact = rs.getString("contact");
            String email = rs.getString("email");
            String center = rs.getString("center");
            String course = rs.getString("course");
            String admissionDate = rs.getString("admission_date"); // Fetching admission date

            // Retrieve and scale the photo
            byte[] imgBytes = rs.getBytes("photo");
            ImageIcon photoIcon = imgBytes != null 
                ? new ImageIcon(new ImageIcon(imgBytes).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)) 
                : new ImageIcon(new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB));

            // Add all details including admission date
            model.addRow(new Object[]{id, name, surname, dob, gender, address, contact, email, center, course, photoIcon, admissionDate}); // Adding admission date to the row
        }

        // Set the image renderer on the appropriate column
        table.getColumnModel().getColumn(10).setCellRenderer(new ImageRenderer()); // Assuming the photo is in the 11th column

        model.fireTableDataChanged(); // Notify listeners that the data has changed
        table.revalidate();            // Revalidate the table
        table.repaint();               // Repaint the table

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error fetching data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}


    private static class ImageRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof ImageIcon) {
                JLabel label = new JLabel();
                label.setIcon((ImageIcon) value);
                return label;
            }
            return super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                new BranchOpener().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
