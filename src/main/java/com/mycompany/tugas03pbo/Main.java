package com.mycompany.Tugas03PBO;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. OBJECT FROM CONSTRUCTOR 1 (Default) ===");
        Laptop laptop1 = new Laptop();
        laptop1.createRecord();
        
        System.out.println("\n=== 2. OBJECT FROM CONSTRUCTOR 2 (Partial) ===");
        Laptop laptop2 = new Laptop("ASUS", "ROG Zephyrus");
        laptop2.id = 2; // Setting ID manually for SQL demonstration
        laptop2.price = 25000000;
        laptop2.createRecord();
        
        System.out.println("\n=== 3. OBJECT FROM CONSTRUCTOR 3 (All Args) ===");
        Laptop laptop3 = new Laptop(3, "Lenovo", "Legion 5", 16, 18500000.0);
        laptop3.createRecord();
        
        // Running other CRUD methods on laptop3
        System.out.println(laptop3.readRecord()); // READ
        laptop3.updateRecord(17500000.0);         // UPDATE
        boolean isDeleted = laptop3.deleteRecord(); // DELETE
        System.out.println("Was laptop3 deleted? " + isDeleted);

        System.out.println("\n=== 4. OBJECT FROM SUBCLASS (GamingLaptop) ===");
        // Instantiating the subclass
        GamingLaptop gamingLaptop = new GamingLaptop(4, "ASUS", "ROG Strix G15", 32, 28999000.0, "NVIDIA RTX 4060", true);
        
        // Running inherited methods (CRUD)
        gamingLaptop.createRecord();
        System.out.println(gamingLaptop.readRecord());
        
        // Running subclass specific methods
        gamingLaptop.startGamingMode();
        System.out.println(gamingLaptop.checkGamingPerformance());
    }
}