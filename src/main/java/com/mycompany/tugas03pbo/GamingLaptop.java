package com.mycompany.Tugas03PBO;

public class GamingLaptop extends Laptop {
    
    // Atribut tambahan untuk gaming laptop
    private String gpuType;         // Tipe GPU (contoh: NVIDIA RTX 4060)
    private boolean hasRGBKeyboard; // Apakah ada lampu RGB

    // Constructor
    public GamingLaptop(int id, String brand, String model, int ramSize, double price, 
                        String gpuType, boolean hasRGBKeyboard) {
        // Memanggil constructor parent (Laptop)
        super(id, brand, model, ramSize, price);
        this.gpuType = gpuType;
        this.hasRGBKeyboard = hasRGBKeyboard;
    }

    // Method 1: TANPA nilai balik (void)
    public void startGamingMode() {
        System.out.println("🎮 Starting gaming mode on " + getBrand() + " " + getModel() 
                           + " with " + this.gpuType + " GPU!");
        if (this.hasRGBKeyboard) {
            System.out.println("✨ RGB Keyboard effects activated!");
        } else {
            System.out.println("⌨️ Standard keyboard (no RGB)");
        }
    }

    // Method 2: DENGAN nilai balik (String)
    public String checkGamingPerformance() {
        if (this.ramSize >= 32 && this.gpuType.contains("RTX 40")) {
            return "Excellent - Can run AAA games at Ultra settings!";
        } else if (this.ramSize >= 16 && this.gpuType.contains("RTX")) {
            return "Very Good - Can run AAA games at High settings!";
        } else if (this.ramSize >= 8 && this.gpuType.contains("GTX")) {
            return "Good - Suitable for eSports titles!";
        } else {
            return "Fair - For light gaming only!";
        }
    }
    
    // Override method readRecord dari parent
    @Override
    public String readRecord() {
        return super.readRecord() + " | GPU: " + this.gpuType + " | RGB: " + this.hasRGBKeyboard;
    }
}