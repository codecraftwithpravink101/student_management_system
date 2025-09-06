package studentmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Loading extends JFrame {

    JProgressBar loadingBar;

    public Loading() {
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(135, 206, 235));
        
        try {
            ImageIcon icon = new ImageIcon(this.getClass().getResource("image/education1.png"));
            if (icon != null) {
                this.setIconImage(icon.getImage());
            } else {
                System.err.println("Error: Icon resource not found");
            }
        } catch (Exception ex) {
            System.err.println("Error loading icon: " + ex.getMessage());
        }
        
        setSize(400, 150);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel loadingPanel = new JPanel();
        loadingPanel.setLayout(new BorderLayout());
        loadingPanel.setBackground(new Color(135, 206, 235)); // Sky blue color

        JLabel loadingLabel = new JLabel("Loading...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Arial", Font.BOLD, 20));
        loadingLabel.setForeground(Color.black); // White text for contrast
        loadingPanel.add(loadingLabel, BorderLayout.CENTER);

        loadingBar = new JProgressBar(0, 100);
        loadingBar.setStringPainted(true);
        loadingBar.setBackground(Color.WHITE);
        loadingBar.setForeground(new Color(50, 150, 250)); // Adjust if necessary
        loadingPanel.add(loadingBar, BorderLayout.SOUTH);

        add(loadingPanel);
    }

    public void startLoadingAnimation() {
        Timer timer = new Timer(10, new ActionListener() {
            int progress = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (progress <= 100) {
                    loadingBar.setValue(progress);
                    loadingBar.setString(Integer.toString(progress));
                    progress++;
                } else {
                    ((Timer) e.getSource()).stop();
                    dispose();
                    openHomePage();
                }
            }
        });
        timer.start();
    }

    public void openHomePage() {
        Home homePage = new Home();
        homePage.setVisible(true);
        showWelcomeAlert(homePage);
    }

    public static void showWelcomeAlert(JFrame parentFrame) {
        JOptionPane.showMessageDialog(parentFrame, "Welcome to the Admin Home Page!", "Welcome", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        Loading loadingPage = new Loading();
        loadingPage.setVisible(true);
        loadingPage.startLoadingAnimation();
    }
}
