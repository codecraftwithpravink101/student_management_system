package studentmanagementsystem;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ReceiptDisplayWindow extends JFrame {

    private JTable receiptTable;
    private DefaultTableModel tableModel;
    private List<Receipt> allReceipts;

    public ReceiptDisplayWindow(List<Receipt> receipts) {
        this.allReceipts = receipts;

        setTitle("Saved Receipts");

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screenSize.width * 0.9);
        int height = (int) (screenSize.height * 0.9);

        setSize(width, height);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Font tableFont = new Font("Arial", Font.PLAIN, 18);
        Font headerFont = new Font("Arial", Font.BOLD, 20);
        Font buttonFont = new Font("Arial", Font.BOLD, 18);
        

        tableModel = new DefaultTableModel(new Object[]{"Receipt No", "Student Name", "Center", "Date", "Course", "Payment Method", "Total Amount", "Paid Amount", "Balance", "Received By"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        receiptTable = new JTable(tableModel);
        receiptTable.setFont(tableFont);
        receiptTable.setRowHeight(30);
        receiptTable.getTableHeader().setFont(headerFont);

        JScrollPane scrollPane = new JScrollPane(receiptTable);
        add(scrollPane, BorderLayout.CENTER);

        addReceiptsToTable(receipts);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        add(buttonPanel, BorderLayout.SOUTH);

        JButton searchButton = new JButton("Search");
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchButton.setFont(buttonFont);
        searchButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String searchTerm = JOptionPane.showInputDialog(null, "Enter search term:");
        if (searchTerm != null && !searchTerm.isEmpty()) {
            searchReceipts(searchTerm);
        }
    }
    

    private void searchReceipts(String searchTerm) {
        tableModel.setRowCount(0);
        
        for (Receipt receipt : allReceipts) {
            if (receiptContainsTerm(receipt, searchTerm)) {
                tableModel.addRow(new Object[]{
                        receipt.getReceiptNo(),
                        receipt.getStudentName(),
                        receipt.getCenter(),
                        receipt.getDate(),
                        receipt.getCourse(),
                        receipt.getPaymentMethod(),
                        receipt.getTotalAmount(),
                        receipt.getPaidAmount(),
                        receipt.getBalance(),
                        receipt.getReceivedBy()
                });
            }
        }
    }

    private boolean receiptContainsTerm(Receipt receipt, String term) {
        return receipt.getReceiptNo().contains(term) ||
                receipt.getStudentName().contains(term) ||
                receipt.getCenter().contains(term) ||
                receipt.getDate().contains(term) ||
                receipt.getCourse().contains(term) ||
                receipt.getPaymentMethod().contains(term) ||
                String.valueOf(receipt.getTotalAmount()).contains(term) ||
                String.valueOf(receipt.getPaidAmount()).contains(term) ||
                String.valueOf(receipt.getBalance()).contains(term) ||
                receipt.getReceivedBy().contains(term);
    }
});
buttonPanel.add(searchButton);


        JButton downloadButton = new JButton("Download");
        downloadButton.setFont(buttonFont);
        downloadButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        downloadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = receiptTable.getSelectedRow();
                if (selectedRow >= 0) {
                    Receipt receipt = allReceipts.get(selectedRow);
                    downloadReceipt(receipt);
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a receipt to download.");
                }
            }
        });
        buttonPanel.add(downloadButton);

        JButton shareButton = new JButton("Share");
        shareButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        shareButton.setFont(buttonFont);
        shareButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = receiptTable.getSelectedRow();
                if (selectedRow >= 0) {
                    Receipt receipt = allReceipts.get(selectedRow);
                    shareReceipt(receipt);
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a receipt to share.");
                }
            }

            private void shareReceipt(Receipt receipt) {
                throw new UnsupportedOperationException("Not supported yet.");
            }
        });
        buttonPanel.add(shareButton);

        JButton updateButton = new JButton("Update");
        updateButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        updateButton.setFont(buttonFont);
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = receiptTable.getSelectedRow();
                if (selectedRow >= 0) {
                    Receipt receipt = allReceipts.get(selectedRow);
                    refreshReceipts();
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a receipt to update.");
                }
            }

            private void refreshReceipts() {
                throw new UnsupportedOperationException("Not supported yet.");
            }

           
        });
        buttonPanel.add(updateButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        deleteButton.setFont(buttonFont);
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = receiptTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int confirmed = JOptionPane.showConfirmDialog(null,
                            "Are you sure you want to delete this receipt?",
                            "Delete Receipt", JOptionPane.YES_NO_OPTION);

                    if (confirmed == JOptionPane.YES_OPTION) {
                        allReceipts.remove(selectedRow);
                        tableModel.removeRow(selectedRow);
                        JOptionPane.showMessageDialog(null, "Receipt deleted successfully.");
                        refreshReceipts(); 
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a receipt to delete.");
                }
            }

            private void refreshReceipts() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
        });
        buttonPanel.add(deleteButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        refreshButton.setFont(buttonFont);
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshReceipts(); 
            }

            private void refreshReceipts() {
                throw new UnsupportedOperationException("Not supported yet.");
            }
        });
        buttonPanel.add(refreshButton);

        setVisible(true);
    }

    private void addReceiptsToTable(List<Receipt> receipts) {
        for (Receipt receipt : receipts) {
            tableModel.addRow(new Object[]{
                    receipt.getReceiptNo(),
                    receipt.getStudentName(),
                    receipt.getCenter(),
                    receipt.getDate(),
                    receipt.getCourse(),
                    receipt.getPaymentMethod(),
                    receipt.getTotalAmount(),
                    receipt.getPaidAmount(),
                    receipt.getBalance(),
                    receipt.getReceivedBy()
            });
        }
    }

    private void downloadReceipt(Receipt receipt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Receipt");

        fileChooser.setSelectedFile(new File(receipt.getReceiptNo() + ".pdf"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try {
                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
                document.open();

                document.add(new Paragraph("======================================"));
                document.add(new Paragraph("               FEES RECEIPT"));
                document.add(new Paragraph("           KR IT EDUCATION"));
                document.add(new Paragraph("======================================"));
                document.add(new Paragraph("        P.O. Box 17, Entebbe"));
                document.add(new Paragraph("======================================"));
                document.add(new Paragraph("Receipt No: " + receipt.getReceiptNo()));
                document.add(new Paragraph("Student Name: " + receipt.getStudentName()));
                document.add(new Paragraph("Center: " + receipt.getCenter()));
                document.add(new Paragraph("Date: " + receipt.getDate()));
                document.add(new Paragraph("Course: " + receipt.getCourse()));
                document.add(new Paragraph("Payment Method: " + receipt.getPaymentMethod()));
                document.add(new Paragraph("Total Amount: " + receipt.getTotalAmount()));
                document.add(new Paragraph("Paid Amount: " + receipt.getPaidAmount()));
                document.add(new Paragraph("Balance: " + receipt.getBalance()));
                document.add(new Paragraph("Received By: " + receipt.getReceivedBy()));
                document.add(new Paragraph("Signature: __________________________"));

                document.close();

                JOptionPane.showMessageDialog(null, "Receipt downloaded successfully.");
            } catch (DocumentException | IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error downloading receipt.");
            }
        }
    }
}
