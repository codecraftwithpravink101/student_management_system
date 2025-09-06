package studentmanagementsystem;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.Desktop;
import java.net.URI;
import java.net.URISyntaxException;

public class noticepage extends JFrame {

    private JTextArea noticeArea;
    private JList<Contact> contactList;
    private JTextField groupLinkField;
    private JTextField searchField;
    private JButton sendNoticeButton;
    private DefaultListModel<Contact> listModel;
    private JTextField contactField;
    private JLabel logoLabel;
    private Connection connection;
    private Font customFont;
    private Font receiptFont;

    public noticepage() {
        setTitle("Notice Page");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(135, 206, 235));

        ImageIcon originalLogoIcon = new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png"));
        Image scaledLogoImage = originalLogoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon scaledLogoIcon = new ImageIcon(scaledLogoImage);

        logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(150, -25, 150, 150);
        add(logoLabel);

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
            receiptFont = new Font("Poppins", Font.PLAIN, 17);
        } catch (Exception e) {
            e.printStackTrace();
            customFont = new Font("Arial", Font.BOLD, 17);
            receiptFont = new Font("Poppins", Font.PLAIN, 17);
        }

        initializeDatabase();
        initializeUI();
    }

    private void initializeUI() {
        JLabel l1 = new JLabel("Notice Page");
        l1.setFont(new Font("Poppins", Font.BOLD, 25));
        l1.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
        l1.setBounds(350, 20, 200, 50);
        add(l1);

        noticeArea = new JTextArea(10, 30);
        noticeArea.setFont(receiptFont);
        JScrollPane scrollPane = new JScrollPane(noticeArea);

        listModel = new DefaultListModel<>();
        contactList = new JList<>(listModel);
        contactList.setFont(customFont);
        contactList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScrollPane = new JScrollPane(contactList);

        fetchContacts();

        groupLinkField = new JTextField(25);
        groupLinkField.setFont(receiptFont);
        groupLinkField.setToolTipText("Enter WhatsApp group link");

        searchField = new JTextField(20);
        searchField.setFont(receiptFont);
        searchField.setToolTipText("Search by Recipient's Name");
        searchField.getDocument().addDocumentListener(new SearchFieldListener());

        contactField = new JTextField(25);
        contactField.setFont(receiptFont);
        contactField.setEditable(false);
        contactField.setToolTipText("Contact of selected contact");

        sendNoticeButton = new JButton("Send Notice");
        sendNoticeButton.setFont(customFont);
        sendNoticeButton.setPreferredSize(new Dimension(150, 30));
        sendNoticeButton.addActionListener(new SendNoticeButtonListener());

        JPanel mainPanel = new JPanel(null);
        mainPanel.setPreferredSize(new Dimension(800, 600));
        mainPanel.setBackground(new Color(135, 206, 235));

        JLabel noticeLabel = new JLabel("Notice:");
        noticeLabel.setFont(customFont);
        noticeLabel.setBounds(20, 100, 100, 30);
        mainPanel.add(noticeLabel);

        scrollPane.setBounds(20, 150, 500, 200);
        mainPanel.add(scrollPane);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(customFont);
        searchLabel.setBounds(540, 100, 100, 30);
        mainPanel.add(searchLabel);

        searchField.setBounds(540, 150, 200, 30);
        mainPanel.add(searchField);

        JLabel contactLabel = new JLabel("Select Contact:");
        contactLabel.setFont(customFont);
        contactLabel.setBounds(540, 180, 200, 30);
        mainPanel.add(contactLabel);

        listScrollPane.setBounds(540, 210, 200, 200);
        mainPanel.add(listScrollPane);

        JLabel groupLinkLabel = new JLabel("Paste Group Link:");
        groupLinkLabel.setFont(customFont);
        groupLinkLabel.setBounds(20, 370, 150, 30);
        mainPanel.add(groupLinkLabel);

        groupLinkField.setBounds(180, 370, 340, 30);
        mainPanel.add(groupLinkField);

        JLabel contactInfoLabel = new JLabel("Contact:");
        contactInfoLabel.setFont(customFont);
        contactInfoLabel.setBounds(20, 420, 100, 30);
        mainPanel.add(contactInfoLabel);

        contactField.setBounds(180, 420, 400, 30);
        mainPanel.add(contactField);

        sendNoticeButton.setBounds(320, 470, 150, 30);
        sendNoticeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mainPanel.add(sendNoticeButton);

        add(mainPanel);

        contactList.addListSelectionListener(new ContactListSelectionListener());
        pack();
    }

    private void initializeDatabase() {
        try {
            String url = "jdbc:mysql://localhost:3306/admin";
            String username = "root";
            String password = "";
            connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error connecting to the database: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fetchContacts() {
        String sql = "SELECT name, surname, contact, email FROM students";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            listModel.clear();
            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String surname = resultSet.getString("surname");
                String contact = resultSet.getString("contact");
                String email = resultSet.getString("email");

                Contact contactObj = new Contact(name, surname, contact, email);
                listModel.addElement(contactObj);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching contacts: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void sendNoticeViaWhatsApp(String contact, String message) {
    if (contact.startsWith("+")) {
        contact = contact.substring(1);
    }
    if (!contact.startsWith("91")) { 
        contact = "91" + contact;
    }

    try {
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




    private class ContactListSelectionListener implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {
            if (!e.getValueIsAdjusting()) {
                Contact selectedContact = contactList.getSelectedValue();
                if (selectedContact != null) {
                    contactField.setText(selectedContact.getContact());
                }
            }
        }
    }

    private class SendNoticeButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String contact = contactField.getText();
            String message = noticeArea.getText();
            if (!contact.isEmpty() && !message.isEmpty()) {
                sendNoticeViaWhatsApp(contact, message);
            } else {
                JOptionPane.showMessageDialog(noticepage.this, "Please select a contact and enter a notice.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private class SearchFieldListener implements DocumentListener {
        @Override
        public void insertUpdate(DocumentEvent e) {
            filterContacts();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            filterContacts();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            filterContacts();
        }

        private void filterContacts() {
            String searchText = searchField.getText().toLowerCase();
            DefaultListModel<Contact> filteredModel = new DefaultListModel<>();
            for (int i = 0; i < listModel.size(); i++) {
                Contact contact = listModel.get(i);
                if (contact.getName().toLowerCase().contains(searchText) || contact.getSurname().toLowerCase().contains(searchText)) {
                    filteredModel.addElement(contact);
                }
            }
            contactList.setModel(filteredModel);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new noticepage().setVisible(true));
    }

    private class Contact {
        private String name;
        private String surname;
        private String contact;
        private String email;

        public Contact(String name, String surname, String contact, String email) {
            this.name = name;
            this.surname = surname;
            this.contact = contact;
            this.email = email;
        }

        public String getName() {
            return name;
        }

        public String getSurname() {
            return surname;
        }

        public String getContact() {
            return contact;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public String toString() {
            return name + " " + surname;
        }
    }
}
