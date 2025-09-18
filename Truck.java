package WarehouseLoadingSystem;

public class Truck {
	String plate;
    String driver;

    public Truck(String plate, String driver) {
        this.plate = plate;
        this.driver = driver;
    }

    public String toString() {
        return String.format("%-8s | %-20s", plate, driver);
    }
    
    public String toInlineString() {
        return String.format("%s | %s", plate, driver);
    }
}