package model;

public class Payment {
    private int id;
    private String memberName;
    private String plan;
    private double amount;
    private String paymentDate;
    private String dueDate;
    private String transactionId;
    private String paymentMethod;
    private String status;
    
    public Payment() {}
    
    public Payment(String memberName, String plan, double amount, String paymentDate,
                  String dueDate, String transactionId, String paymentMethod, String status) {
        this.memberName = memberName;
        this.plan = plan;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.dueDate = dueDate;
        this.transactionId = transactionId;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }
    
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public String getPlan() { return plan; }
    public void setPlan(String plan) { this.plan = plan; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}