package studentmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginForm extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginForm() {
        setTitle("Login Form");
        setResizable(false);
        setSize(450, 300);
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
        
        ImageIcon originalLogoIcon = new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png"));
        Image scaledLogoImage = originalLogoIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ImageIcon scaledLogoIcon = new ImageIcon(scaledLogoImage);

        JLabel logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(25, -25, 150, 150);
        add(logoLabel);

        JLabel loginLabel = new JLabel("Login Form");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 20));
        loginLabel.setBounds(180, 40, 200, 30);
        add(loginLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        usernameLabel.setBounds(50, 100, 80, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 15));
        usernameField.setBounds(130, 100, 200, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 15));
        passwordLabel.setBounds(50, 150, 80, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 15));
        passwordField.setBounds(130, 150, 200, 25);
        add(passwordField);

        JToggleButton showHideButton = new JToggleButton("Show");
        showHideButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        showHideButton.setFont(new Font("Arial", Font.PLAIN, 12));
        showHideButton.setBounds(335, 150, 70, 25);
        add(showHideButton);

        showHideButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showHideButton.isSelected()) {
                    showHideButton.setText("Hide");
                    passwordField.setEchoChar((char) 0);
                } else {
                    showHideButton.setText("Show");
                    passwordField.setEchoChar('•');
                }
            }
        });

        JButton submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        submitButton.setBounds(100, 200, 90, 25);
        add(submitButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 16));
        clearButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearButton.setBounds(200, 200, 90, 25);
        add(clearButton);

        JButton registerButton = new JButton("Register");
        registerButton.setFont(new Font("Arial", Font.PLAIN, 12));
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.setBounds(300, 240, 90, 25);
        add(registerButton);

        submitButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (validateLogin(username, password)) {
            JOptionPane.showMessageDialog(null, "Login successful! Redirecting to Home...", "Login Success", JOptionPane.INFORMATION_MESSAGE);
            Loading loadingPage = new Loading();
            loadingPage.setVisible(true);
            loadingPage.startLoadingAnimation();
            dispose(); // Close the LoginForm
        } else {
            JOptionPane.showMessageDialog(null, "Please enter a valid username and password", "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }
});

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                usernameField.setText("");
                passwordField.setText("");
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RegisterPage();
                dispose();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private boolean validateLogin(String username, String password) {
        String url = "jdbc:mysql://localhost:3306/admin";
        String dbUser = "root";
        String dbPassword = "";

        try {
            Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
            String sql = "SELECT * FROM sign WHERE username = ? AND password = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                rs.close();
                pst.close();
                conn.close();
                return true;
            }

            rs.close();
            pst.close();
            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
