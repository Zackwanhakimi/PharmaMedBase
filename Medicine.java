public class Medicine {
    //data attributes
    String name;
    String description;
    String dosage;
    String expiryDate;
    
    //default constructor
    public Medicine(String name, String description, String dosage, String expiryDate) {
        this.name = name;
        this.description = description;
        this.dosage = dosage;
        this.expiryDate = expiryDate;
    }
    
    //default toString
    @Override
    public String toString() {
        return String.format("%-20s %-30s %-10s %-12s", name, description, dosage, expiryDate);
    }
}
