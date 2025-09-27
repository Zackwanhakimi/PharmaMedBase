import java.util.*;
class PharmacyQueueDatabase {
    // data attributes
    Queue <Medicine> medicineQueue;
    Queue <Medicine> temp;
    // default constructor
    public PharmacyQueueDatabase() { 
        this.medicineQueue = new Queue<>();
        this.temp = new Queue<>();
    }
    // method to insert a medicine into the queue
    public void insertMedicine(Medicine medicine) {
        medicineQueue.enqueue(medicine);
        System.out.println("Inserted: " + medicine);
    }
    // method to update a medicine's details in the queue
    public void updateMedicine(String name, String description, String dosage, String expiryDate) {
        while(!medicineQueue.isEmpty()) {
            if (medicineQueue.front().name.equals(name)) {
                medicineQueue.front().description = description;
                medicineQueue.front().dosage = dosage;
                medicineQueue.front().expiryDate = expiryDate;
                System.out.printf("%-20s %-30s %-10s %-12s\n", "Name", "Description", "Dosage", "Expiry Date");
                System.out.println("--------------------------------------------------------------------------------");
                System.out.println("Updated: " + medicineQueue.front());
                while(!temp.isEmpty()) {
                    medicineQueue.enqueue(temp.dequeue());
                }
                return;
            }
            temp.enqueue(medicineQueue.dequeue());
        }
        System.out.println("Medicine not found.");
        while(!temp.isEmpty()) {
            medicineQueue.enqueue(temp.dequeue());
        }
    }
    
    // method to traverse and print all medicines in the queue
    public void traverse() {
        System.out.printf("%-20s %-30s %-10s %-12s\n", "Name", "Description", "Dosage", "Expiry Date");
        System.out.println("--------------------------------------------------------------------------------");
        while(!medicineQueue.isEmpty()) {
            System.out.println(medicineQueue.front());
            temp.enqueue(medicineQueue.dequeue());
        } 
        while(!temp.isEmpty()) {
            medicineQueue.enqueue(temp.dequeue());
        }
    }
    
    // method to list all medicine names in the queue
    public void medList() {
        int count = 0;
        while(!medicineQueue.isEmpty()) {
            System.out.println((++count) + ". "+medicineQueue.front().name);
            temp.enqueue(medicineQueue.dequeue());
        } 
        while(!temp.isEmpty()) {
            medicineQueue.enqueue(temp.dequeue());
        }
    }
    
    // method to search for a medicine by name in the queue
    public Medicine searchMedicine(String name) {
        System.out.printf("%-20s %-30s %-10s %-12s\n", "Name", "Description", "Dosage", "Expiry Date");
        System.out.println("--------------------------------------------------------------------------------");
        while (!medicineQueue.isEmpty()) {
            if (medicineQueue.front().name.equals(name)) {
                Medicine m = medicineQueue.front();
                while(!temp.isEmpty()) {
                    medicineQueue.enqueue(temp.dequeue());
                }
                return m;
            }
            temp.enqueue(medicineQueue.dequeue());
        }
        return null;
    }
    
    // method to remove a medicine by name from the queue
    public void removeMedicine(String name) {
        while (!medicineQueue.isEmpty()) {
            if (medicineQueue.front().name.equals(name)) {
                System.out.println("Removed: " + medicineQueue.dequeue());
                while(!temp.isEmpty()) {
                    medicineQueue.enqueue(temp.dequeue());
                }
                return;
            }
            temp.enqueue(medicineQueue.dequeue());
        }
        System.out.println("Medicine not found.");
    }
    
    // method to sort medicines in the queue by a specified attribute
    public void sortMedicines(String sortBy, boolean ascending) {
        Medicine[] medicinesArray = medicineQueue.list.toArray(new Medicine[0]);
        Comparator<Medicine> comparator;
        if (sortBy.equalsIgnoreCase("name")) {
            comparator = Comparator.comparing(medicine -> medicine.name);
        } else if (sortBy.equalsIgnoreCase("expiryDate")) {
            comparator = Comparator.comparing(medicine -> medicine.expiryDate);
        } else {
            throw new IllegalArgumentException("Invalid sort criteria: " + sortBy);
        }
        if (!ascending) {
            comparator = comparator.reversed();
        }
        Arrays.sort(medicinesArray, comparator);
        medicineQueue.list.clear();
        for (Medicine medicine : medicinesArray) {
            medicineQueue.enqueue(medicine);
        }
    }
}