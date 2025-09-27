import java.util.*;
class PharmacyLinkedListDatabase {
    // data attributes
    LinkedList<Medicine> medicineList;

    // default constructor
    public PharmacyLinkedListDatabase() {
        this.medicineList = new LinkedList<>();
    }
    
    // Inserting a medicine
    public void insertMedicine(Medicine medicine) {
        medicineList.addLast(medicine);
        System.out.println("Inserted: " + medicine);
    }
    
    // Updating a medicine
    public void updateMedicine(String name, String description, String dosage, String expiryDate) {
        ListIterator<Medicine> iterator = medicineList.listIterator();
        while (iterator.hasNext()) {
            Medicine medicine = iterator.next();
            if (medicine.name.equals(name)) {
                iterator.set(new Medicine(name, description, dosage, expiryDate));
                System.out.println("Updated: " + medicine);
                return;
            }
        }
        System.out.println("Medicine not found.");
    }
    
    // Traversing the list
    public void traverse() {
        ListIterator<Medicine> iterator = medicineList.listIterator();
        System.out.printf("%-20s %-30s %-10s %-12s\n", "Name", "Description", "Dosage", "Expiry Date");
        System.out.println("--------------------------------------------------------------------------------");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
    
    // Listing all medicines
    public void medList() {
        int count = 0;
        ListIterator<Medicine> iterator = medicineList.listIterator();
        while (iterator.hasNext()) {
            System.out.println((++count) + ". " + iterator.next().name);
        }
    }
    
    // Searching for a medicine
    public Medicine searchMedicine(String name) {
        ListIterator<Medicine> iterator = medicineList.listIterator();
        while (iterator.hasNext()) {
            Medicine medicine = iterator.next();
            if (medicine.name.equals(name)) {
                return medicine;
            }
        }
        return null;
    }
    
    // Removing a medicine
    public void removeMedicine(String name) {
        ListIterator<Medicine> iterator = medicineList.listIterator();
        while (iterator.hasNext()) {
            Medicine medicine = iterator.next();
            if (medicine.name.equals(name)) {
                iterator.remove();
                System.out.println("Removed: " + medicine);
                return;
            }
        }
        System.out.println("Medicine not found.");
    }
    
    // Sorting medicines
    public void sortMedicines(String sortBy, boolean ascending) {
        Medicine[] medicinesArray = medicineList.toArray(new Medicine[0]);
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
        medicineList.clear();
        for (Medicine medicine : medicinesArray) {
            medicineList.add(medicine);
        }
    }
}