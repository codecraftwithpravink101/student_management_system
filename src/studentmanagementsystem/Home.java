package studentmanagementsystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Home extends JFrame {

    public Home() {
        setTitle("Admin Home Page");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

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

        JLabel l1 = new JLabel("Admin Home Page", JLabel.CENTER);
        l1.setBounds(400, 50, 400, 50);
        Font f1 = new Font("Arial", Font.BOLD, 40);
        l1.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
        l1.setFont(f1);
        add(l1);

        JLabel logoLabel = new JLabel();
        logoLabel.setBounds(250, -7, 150, 150);
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/studentmanagementsystem/image/education.png"));
        if (logoIcon.getImageLoadStatus() != MediaTracker.ERRORED) {
            Image img = logoIcon.getImage();
            Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(scaledImg));
        } else {
            System.out.println("Logo image not loaded");
        }
        add(logoLabel);

        Font f2 = new Font("Arial", Font.BOLD, 16);

        JButton b1 = createButton("/studentmanagementsystem/image/Telephonic.png", 200, 150, 180, 180);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelephonicEnquiryForm Telephone = new TelephonicEnquiryForm();
                Telephone.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                Telephone.setVisible(true);
            }
        });
        add(b1);

        JButton b2 = createButton("/studentmanagementsystem/image/Offline.png", 400, 150, 180, 180);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                WalkInEnquiryForm Walk = new WalkInEnquiryForm();
                Walk.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                Walk.setVisible(true);
            }
        });
        add(b2);

        JButton b3 = createButton("/studentmanagementsystem/image/student.png", 600, 150, 180, 180);
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AddStudentPage addStudentPage = new AddStudentPage();
                addStudentPage.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                addStudentPage.setVisible(true);
                
            }
        });
        add(b3);

        JButton b4 = createButton("/studentmanagementsystem/image/List.png", 800, 150, 180, 180);
        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                BranchOpener branch = new BranchOpener();
                branch.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                branch.setVisible(true);
            }
        });
        add(b4);

        JButton b5 = createButton("/studentmanagementsystem/image/attendance_list.png", 200, 400, 180, 180);
        b5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AttendancePage attend = new AttendancePage();
                attend.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                attend.setVisible(true);
            }
        });
        add(b5);

        JButton b6 = createButton("/studentmanagementsystem/image/notice.png", 400, 400, 180, 180);
        b6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                noticepage notice = new noticepage();
                notice.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                notice.setVisible(true);
            }
        });
        add(b6);

        JButton b7 = createButton("/studentmanagementsystem/image/receipt.png", 600, 400, 180, 180);
        b7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PaymentReceiptApp payment = new PaymentReceiptApp();
                payment.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                payment.setVisible(true);
            }
        });
        add(b7);

        JButton b8 = createButton("/studentmanagementsystem/image/logout.png", 800, 400, 180, 180);
        b8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(null, "Are you sure you want to log out?", "Logout", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    dispose();
                    LoginForm loginPage = new LoginForm();
                    loginPage.setVisible(true);
                }
            }
        });
        add(b8);

        JButton studentDetailButton = new JButton("Student Detail");
        studentDetailButton.setBounds(1000, 150, 150, 50);
        studentDetailButton.setBackground(new Color(135, 206, 235));
        studentDetailButton.setFont(f2);
        studentDetailButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        studentDetailButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Course coursePage = new Course();
                coursePage.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                coursePage.setVisible(true);
            }
        });
        add(studentDetailButton);

        setLocationRelativeTo(null);
        setVisible(true);

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_A, KeyEvent.CTRL_DOWN_MASK), "addStudent", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b1.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_B, KeyEvent.CTRL_DOWN_MASK), "telephonicEnquiry", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b2.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_C, KeyEvent.CTRL_DOWN_MASK), "walkInEnquiry", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b3.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_D, KeyEvent.CTRL_DOWN_MASK), "branchOpener", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b4.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_E, KeyEvent.CTRL_DOWN_MASK), "attendancePage", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b5.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_F, KeyEvent.CTRL_DOWN_MASK), "noticePage", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b6.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_G, KeyEvent.CTRL_DOWN_MASK), "paymentReceipt", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b7.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_H, KeyEvent.CTRL_DOWN_MASK), "logout", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                b8.doClick();
            }
        });

        addShortcut(KeyStroke.getKeyStroke(KeyEvent.VK_I, KeyEvent.CTRL_DOWN_MASK), "studentDetail", new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                studentDetailButton.doClick();
            }
        });
    }

    private JButton createButton(String imagePath, int x, int y, int width, int height) {
        JButton button = new JButton("");
        button.setBounds(x, y, width, height);
        button.setBackground(new Color(135, 206, 235));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        ImageIcon icon = new ImageIcon(getClass().getResource(imagePath));
        if (icon.getImageLoadStatus() != MediaTracker.ERRORED) {
            Image img = icon.getImage();
            Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaledImg));
        } else {
            System.out.println("Image not loaded");
        }

        return button;
    }

    private void addShortcut(KeyStroke keyStroke, String actionName, ActionListener actionListener) {
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();

        inputMap.put(keyStroke, actionName);
        actionMap.put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actionListener.actionPerformed(e);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Home().setVisible(true);
            }
        });
    }
}