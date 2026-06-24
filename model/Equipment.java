package model;

public class Equipment {
    private int id;
    private String name;
    private String brand;
    private String model;
    private String serialNumber;
    private double cost;
    private String category;
    private String status;
    private String condition;
    private String location;
    private String purchaseDate;
    private String lastMaintenance;
    private String nextMaintenance;
    private String supplier;
    private String warranty;
    private String usageInstructions;
    private String notes;
    
    public Equipment() {}
    
    public Equipment(String name, String brand, String model, String serialNumber, double cost,
                    String category, String status, String condition, String location,
                    String purchaseDate, String lastMaintenance, String nextMaintenance,
                    String supplier, String warranty, String usageInstructions, String notes) {
        this.name = name;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.cost = cost;
        this.category = category;
        this.status = status;
        this.condition = condition;
        this.location = location;
        this.purchaseDate = purchaseDate;
        this.lastMaintenance = lastMaintenance;
        this.nextMaintenance = nextMaintenance;
        this.supplier = supplier;
        this.warranty = warranty;
        this.usageInstructions = usageInstructions;
        this.notes = notes;
    }
    
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }
    public String getLastMaintenance() { return lastMaintenance; }
    public void setLastMaintenance(String lastMaintenance) { this.lastMaintenance = lastMaintenance; }
    public String getNextMaintenance() { return nextMaintenance; }
    public void setNextMaintenance(String nextMaintenance) { this.nextMaintenance = nextMaintenance; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
    public String getWarranty() { return warranty; }
    public void setWarranty(String warranty) { this.warranty = warranty; }
    public String getUsageInstructions() { return usageInstructions; }
    public void setUsageInstructions(String usageInstructions) { this.usageInstructions = usageInstructions; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}