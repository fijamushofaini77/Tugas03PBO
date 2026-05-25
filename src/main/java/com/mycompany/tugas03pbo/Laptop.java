package com.mycompany.Tugas03PBO;

public class Laptop {
    protected int id;
    protected String brand;
    protected String model;
    protected int ramSize;
    protected double price;

    // Constructor 1
    public Laptop() {
        this.id = 0;
        this.brand = "Unknown";
        this.model = "Unknown";
        this.ramSize = 0;
        this.price = 0.0;
    }

    // Constructor 2
    public Laptop(String brand, String model) {
        this.id = 0;
        this.brand = brand;
        this.model = model;
        this.ramSize = 8;
        this.price = 0.0;
    }

    // Constructor 3
    public Laptop(int id, String brand, String model, int ramSize, double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.ramSize = ramSize;
        this.price = price;
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }

    // CRUD Methods
    public void createRecord() {
        String sql = "INSERT INTO laptops VALUES (" + id + ", '" + brand + "', '" 
                     + model + "', " + ramSize + ", " + price + ");";
        System.out.println("[CREATE] " + sql);
    }

    public String readRecord() {
        return "[READ] SELECT * FROM laptops WHERE id = " + id;
    }

    public void updateRecord(double newPrice) {
        this.price = newPrice;
        System.out.println("[UPDATE] UPDATE laptops SET price = " + price + " WHERE id = " + id);
    }

    public boolean deleteRecord() {
        System.out.println("[DELETE] DELETE FROM laptops WHERE id = " + id);
        return true;
    }
}