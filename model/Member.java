package model;

public class Member {
    private int id;
    private String name;
    private String contact;
    private int age;
    private String email;
    private String address;
    private String emergencyContact;
    private String plan;
    private double height;
    private double weight;
    private String healthConditions;
    private String trainer;
    private String workoutTime;
    private String diet;
    private String goal;
    private String notes;
    private String joiningDate;
    
    public Member() {}
    
    public Member(String name, String contact, int age, String email, String address, 
                  String emergencyContact, String plan, double height, double weight, 
                  String healthConditions, String trainer, String workoutTime, 
                  String diet, String goal, String notes, String joiningDate) {
        this.name = name;
        this.contact = contact;
        this.age = age;
        this.email = email;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.plan = plan;
        this.height = height;
        this.weight = weight;
        this.healthConditions = healthConditions;
        this.trainer = trainer;
        this.workoutTime = workoutTime;
        this.diet = diet;
        this.goal = goal;
        this.notes = notes;
        this.joiningDate = joiningDate;
    }
    
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
    public String getPlan() { return plan; }
    public void setPlan(String plan) { this.plan = plan; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public String getHealthConditions() { return healthConditions; }
    public void setHealthConditions(String healthConditions) { this.healthConditions = healthConditions; }
    public String getTrainer() { return trainer; }
    public void setTrainer(String trainer) { this.trainer = trainer; }
    public String getWorkoutTime() { return workoutTime; }
    public void setWorkoutTime(String workoutTime) { this.workoutTime = workoutTime; }
    public String getDiet() { return diet; }
    public void setDiet(String diet) { this.diet = diet; }
    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
}