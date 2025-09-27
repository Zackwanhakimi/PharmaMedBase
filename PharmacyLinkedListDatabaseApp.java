import java.util.*;
import java.io.*;
public class PharmacyLinkedListDatabaseApp {
    static PharmacyLinkedListDatabase data = new PharmacyLinkedListDatabase();
    
    // Main method to run the application
    public static void main(String[] args) {
        loadDataFromFile("medicines.txt"); // Load data from file
        while (true){ 
            // terminal interface
            clrscr();
            Scanner in =  new Scanner(System.in);
            System.out.println("+-------------------------------------------+");
            System.out.println("|     PharmaMedBase (LL) Database System    |");
            System.out.println("+-------------------------------------------+");
            System.out.println("| Function List                             |");
            System.out.println("| [1] Search Medicine                       |");
            System.out.println("| [2] View Medicine Inventory Movement      |");
            System.out.println("| [3] Update Medicine Inventory             |");
            System.out.println("| [4] Register new Medicine                 |");
            System.out.println("| [5] Remove Medicine                       |");
            System.out.println("| [6] Sort Medicine                         |");
            System.out.println("| [7] View Medicine List                    |");
            System.out.println("| [0] Exit                                  |");
            System.out.println("+-------------------------------------------+");
            System.out.print("Enter your choice: "); 
            String choice = in.nextLine(); // user input
            if (choice.equals("1")) {
                SearchMedicine();
            }
            else if (choice.equals("2")) {
                ViewMedicineInventoryMovement();
            }
            else if (choice.equals("3")) {
                UpdateMedicineInventory();
            }
            else if (choice.equals("4")) {
                RegisterNewMedicine();
            }
            else if (choice.equals("5")) {
                RemoveMedicine();
            }
            else if (choice.equals("6")) {
                sortMedicine();
            }
            else if (choice.equals("7")) {
                MedicineList();
            }
            else if (choice.equals("0")) {System.exit(0);} //terminate system
        }
    }
    
    // Method to load initial data from file
    public static void loadDataFromFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String name = parts[0].trim();
                    String description = parts[1].trim();
                    String dosage = parts[2].trim();
                    String expiryDate = parts[3].trim();
                    Medicine medicine = new Medicine(name, description, dosage, expiryDate);
                    data.insertMedicine(medicine);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
    
    // Method to search for a medicine
    public static void SearchMedicine() {
        // terminal interface
        clrscr();
        Scanner in =  new Scanner(System.in);
        System.out.println("+-------------------------------------------+");
        System.out.println("|              Search Medicine              |");
        System.out.println("+-------------------------------------------+");
        System.out.print("| Please enter name of the medicine: "); 
        String med = in.nextLine(); // user input
        System.out.println(data.searchMedicine(med));
        in.nextLine();
    }
    
    // Method to view medicine inventory movement
    public static void ViewMedicineInventoryMovement() {
        // terminal interface
        clrscr();
        Scanner in =  new Scanner(System.in);
        System.out.println("+-------------------------------------------+");
        System.out.println("|        Medicine Inventory Movement        |");
        System.out.println("+-------------------------------------------+");
        System.out.println("| Medicine Inventory Movement");
        data.traverse();
        in.nextLine();
    }
    
    // Method to update medicine inventory
    public static void UpdateMedicineInventory() {
        // terminal interface
        clrscr();
        Scanner in =  new Scanner(System.in);
        System.out.println("+-------------------------------------------+");
        System.out.println("|        Update Medicine Inventory          |");
        System.out.println("+-------------------------------------------+");
        System.out.print("| Medicine Name: ");
        String n = in.nextLine();
        System.out.print("| Medicine description: ");
        String desc = in.nextLine();
        System.out.print("| Medicine dosage: ");
        String dos = in.nextLine();
        System.out.print("| Medicine expiry date: ");
        String e = in.nextLine();
        data.updateMedicine(n, desc, dos, e);
        in.nextLine();
    }
    
    // Method to register a new medicine
    public static void RegisterNewMedicine() {
        // terminal interface
        clrscr();
        Scanner in =  new Scanner(System.in);
        System.out.println("+-------------------------------------------+");
        System.out.println("|           Register new Medicine           |");
        System.out.println("+-------------------------------------------+");
        System.out.print("| Medicine Name: ");
        String n = in.nextLine();
        System.out.print("| Medicine description: ");
        String desc = in.nextLine();
        System.out.print("| Medicine dosage: ");
        String dos = in.nextLine();
        System.out.print("| Medicine expiry date: ");
        String e = in.nextLine();
        Medicine med = new Medicine(n, desc, dos, e);
        data.insertMedicine(med);
        in.nextLine();
    }
    
    // Method to remove a medicine
    public static void RemoveMedicine() {
        // terminal interface
        clrscr();
        Scanner in =  new Scanner(System.in);
        System.out.println("+-------------------------------------------+");
        System.out.println("|              Remove Medicine              |");
        System.out.println("+-------------------------------------------+");
        System.out.print("| Please enter name of the medicine: "); 
        String med = in.nextLine(); // user input
        data.removeMedicine(med);
        in.nextLine();
    }
    
    // Method to sort medicines
    public static void sortMedicine() {
        clrscr();
        Scanner in = new Scanner(System.in);
        System.out.println("+-------------------------------------------+");
        System.out.println("|               Sort Medicine               |");
        System.out.println("+-------------------------------------------+");
        System.out.println("| Sort By?                                  |");
        System.out.println("| [1] Name                                  |");
        System.out.println("| [2] Expiry date                           |");
        System.out.println("| [0] Don't sort                            |");
        System.out.println("+-------------------------------------------+");
        System.out.print("Enter your choice: ");
        String choice = in.nextLine();
        String sortBy = null;
        Boolean order = true;

        if (choice.equals("1")) {
            sortBy = "name";
        } else if (choice.equals("2")) {
            sortBy = "expiryDate";
        } else if (choice.equals("0")) {
            ViewMedicineInventoryMovement();
            return;
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        clrscr();
        System.out.println("+-------------------------------------------+");
        System.out.println("|               Sort Order                  |");
        System.out.println("+-------------------------------------------+");
        System.out.println("| Order?                                    |");
        System.out.println("| [1] Ascending                             |");
        System.out.println("| [2] Descending                            |");
        System.out.println("+-------------------------------------------+");
        System.out.print("Enter your choice: ");
        choice = in.nextLine();
        if (choice.equals("1")) {
            order = true;
        } else if (choice.equals("2")) {
            order = false;
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        data.sortMedicines(sortBy, order);
        ViewMedicineInventoryMovement();
    }
    
    // Method to display medicine list
    public static void MedicineList() {
        // terminal interface
        clrscr();
        Scanner in =  new Scanner(System.in);
        System.out.println("+-------------------------------------------+");
        System.out.println("|              Medicine List                |");
        System.out.println("+-------------------------------------------+");
        System.out.println("| Medicine List");
        data.medList();
        in.nextLine(); 
    }
    
    // Method to clear the screen
    static void clrscr(){ //clear terminal method
        try {
            if (System.getProperty("os.name").contains("Windows"))
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor(); // get clear screen method
            else    
                Runtime .getRuntime().exec("clear"); // get clear screen method
        } catch (IOException | InterruptedException ex) {}
    }
}
