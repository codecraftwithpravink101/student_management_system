package studentmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoadingPage extends JFrame {
    private JLabel loadingLabel;
    private JLabel countdownLabel;
    private Timer timer;
    private int countdownSeconds = 5;

    public LoadingPage() {
        setTitle("Welcome To Student Management System");
        getContentPane().setBackground(new Color(135, 206, 235)); 

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(true);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setBounds(0, 0, getWidth(), getHeight()); 
        mainPanel.setBackground(new Color(135, 206, 235)); 
        mainPanel.setLayout(null);
        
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
        Image scaledLogoImage = originalLogoIcon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        ImageIcon scaledLogoIcon = new ImageIcon(scaledLogoImage);

        JLabel logoLabel = new JLabel(scaledLogoIcon);
        logoLabel.setBounds(180, 10, 400, 400);

        JLabel centerTextLabel = new JLabel("Kr IT Education");
        centerTextLabel.setFont(new Font("Arial", Font.BOLD, 60)); // Set font size
        centerTextLabel.setForeground(new Color(0, 0, 128)); // Set font color (dark blue)
        centerTextLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerTextLabel.setBounds(90, 300, 600, 70); // Position the text below the logo

        JPanel footerPanel = new JPanel();
        footerPanel.setBounds(0, 480, getWidth(), 120); // Position the footer panel at the bottom
        footerPanel.setBackground(new Color(135, 206, 235)); // Set footer background to sky blue
        footerPanel.setLayout(null);

        JPanel loadingPanel = new JPanel();
        loadingPanel.setBackground(new Color(255, 255, 255)); // Set background to white
        loadingPanel.setBounds(250, 10, 300, 100); // Center the sub-panel in the footer
        loadingPanel.setLayout(new GridLayout(2, 1)); // Use GridLayout for labels

        loadingLabel = new JLabel("Loading...");
        loadingLabel.setFont(new Font("Arial", Font.BOLD, 25));
        loadingLabel.setForeground(Color.black);
        loadingLabel.setHorizontalAlignment(SwingConstants.CENTER);

        countdownLabel = new JLabel("Please Wait For " + countdownSeconds + " seconds");
        countdownLabel.setFont(new Font("Arial", Font.BOLD, 20));
        countdownLabel.setForeground(Color.black);
        countdownLabel.setHorizontalAlignment(SwingConstants.CENTER); 

        loadingPanel.add(loadingLabel);
        loadingPanel.add(countdownLabel);

        footerPanel.add(loadingPanel);

        mainPanel.add(logoLabel);
        mainPanel.add(centerTextLabel);
        mainPanel.add(footerPanel);

        setContentPane(mainPanel);

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                countdownSeconds--;
                if (countdownSeconds > 1) {
                    countdownLabel.setText("Please Wait For " + countdownSeconds + " seconds");
                } else if (countdownSeconds == 1) {
                    countdownLabel.setText("Please Wait For " + countdownSeconds + " second");
                } else {
                    timer.stop();
                    dispose();
                    new LoginForm().setVisible(true);
                }
            }
        });
        timer.start();

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoadingPage::new);
    }
}
