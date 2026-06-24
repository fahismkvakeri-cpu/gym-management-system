package model;

public class Attendance {
    private int id;
    private String memberName;
    private String date;
    private String checkInTime;
    private String checkOutTime;
    private String status;
    private String notes;
    
    public Attendance() {}
    
    public Attendance(String memberName, String date, String checkInTime, 
                     String checkOutTime, String status, String notes) {
        this.memberName = memberName;
        this.date = date;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.status = status;
        this.notes = notes;
    }
    
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getCheckInTime() { return checkInTime; }
    public void setCheckInTime(String checkInTime) { this.checkInTime = checkInTime; }
    public String getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(String checkOutTime) { this.checkOutTime = checkOutTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}