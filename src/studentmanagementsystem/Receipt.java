package studentmanagementsystem;

public class Receipt {
    private String receiptNo;
    private String studentName;
    private String center;
    private String date;
    private String course;
    private String paymentMethod;
    private int totalAmount;
    private int paidAmount;
    private int balance;
    private String receivedBy;

    public Receipt(String receiptNo, String studentName, String center, String date, String course, String paymentMethod, int totalAmount, int paidAmount, int balance, String receivedBy) {
        this.receiptNo = receiptNo;
        this.studentName = studentName;
        this.center = center;
        this.date = date;
        this.course = course;
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.paidAmount = paidAmount;
        this.balance = balance;
        this.receivedBy = receivedBy;
    }

    Receipt(String receiptNo, String studentName, String center, String date, String course, String paymentMethod, String totalAmount, String paidAmount, String balance, String receivedBy) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCenter() {
        return center;
    }

    public String getDate() {
        return date;
    }

    public String getCourse() {
        return course;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public int getPaidAmount() {
        return paidAmount;
    }

    public int getBalance() {
        return balance;
    }

    public String getReceivedBy() {
        return receivedBy;
    }

    void setStudentName(String text) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setCenter(String text) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setDate(String text) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setCourse(String text) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setPaymentMethod(String text) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setTotalAmount(double parseDouble) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setPaidAmount(double parseDouble) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setBalance(double parseDouble) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setReceivedBy(String text) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
