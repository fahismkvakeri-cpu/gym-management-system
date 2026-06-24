package model;

public class MembershipPlan {
    private int id;
    private String planName;
    private int duration;
    private double cost;
    private String description;
    private String benefits;
    
    public MembershipPlan() {}
    
    public MembershipPlan(String planName, int duration, double cost, String description, String benefits) {
        this.planName = planName;
        this.duration = duration;
        this.cost = cost;
        this.description = description;
        this.benefits = benefits;
    }
    
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }
}