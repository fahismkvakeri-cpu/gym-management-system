package model;

public class Trainer {
    private int id;
    private String fullName;
    private int age;
    private String contact;
    private String email;
    private String address;
    private String emergencyContact;
    private String gender;
    private String dateOfBirth;
    private String specializations;
    private String certifications;
    private String languages;
    private String awards;
    private int experience;
    private String pastGym;
    private String workingHours;
    private String workingDays;
    private String preferredLocation;
    private boolean personalTraining;
    private boolean onlineCoaching;
    private String salaryType;
    private double salary;
    private String bankAccount;
    private String ifsc;
    private String dateJoined;
    
    public Trainer() {}
    
    public Trainer(String fullName, int age, String contact, String email, String address, 
                   String emergencyContact, String gender, String dateOfBirth, 
                   String specializations, String certifications, String languages, 
                   String awards, int experience, String pastGym, String workingHours, 
                   String workingDays, String preferredLocation, boolean personalTraining, 
                   boolean onlineCoaching, String salaryType, double salary, 
                   String bankAccount, String ifsc, String dateJoined) {
        this.fullName = fullName;
        this.age = age;
        this.contact = contact;
        this.email = email;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.specializations = specializations;
        this.certifications = certifications;
        this.languages = languages;
        this.awards = awards;
        this.experience = experience;
        this.pastGym = pastGym;
        this.workingHours = workingHours;
        this.workingDays = workingDays;
        this.preferredLocation = preferredLocation;
        this.personalTraining = personalTraining;
        this.onlineCoaching = onlineCoaching;
        this.salaryType = salaryType;
        this.salary = salary;
        this.bankAccount = bankAccount;
        this.ifsc = ifsc;
        this.dateJoined = dateJoined;
    }
    
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getSpecializations() { return specializations; }
    public void setSpecializations(String specializations) { this.specializations = specializations; }
    public String getCertifications() { return certifications; }
    public void setCertifications(String certifications) { this.certifications = certifications; }
    public String getLanguages() { return languages; }
    public void setLanguages(String languages) { this.languages = languages; }
    public String getAwards() { return awards; }
    public void setAwards(String awards) { this.awards = awards; }
    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }
    public String getPastGym() { return pastGym; }
    public void setPastGym(String pastGym) { this.pastGym = pastGym; }
    public String getWorkingHours() { return workingHours; }
    public void setWorkingHours(String workingHours) { this.workingHours = workingHours; }
    public String getWorkingDays() { return workingDays; }
    public void setWorkingDays(String workingDays) { this.workingDays = workingDays; }
    public String getPreferredLocation() { return preferredLocation; }
    public void setPreferredLocation(String preferredLocation) { this.preferredLocation = preferredLocation; }
    public boolean isPersonalTraining() { return personalTraining; }
    public void setPersonalTraining(boolean personalTraining) { this.personalTraining = personalTraining; }
    public boolean isOnlineCoaching() { return onlineCoaching; }
    public void setOnlineCoaching(boolean onlineCoaching) { this.onlineCoaching = onlineCoaching; }
    public String getSalaryType() { return salaryType; }
    public void setSalaryType(String salaryType) { this.salaryType = salaryType; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public String getBankAccount() { return bankAccount; }
    public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }
    public String getIfsc() { return ifsc; }
    public void setIfsc(String ifsc) { this.ifsc = ifsc; }
    public String getDateJoined() { return dateJoined; }
    public void setDateJoined(String dateJoined) { this.dateJoined = dateJoined; }
}