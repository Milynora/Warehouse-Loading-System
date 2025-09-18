package WarehouseLoadingSystem;

public class Item {
	String code;
    String name;
    int quantity;

    public Item(String code, String name, int quantity) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
    }

    public String toString() {
        return String.format("%-5s | %-20s | Qty=%d", code, name, quantity);
    }
    
    public String toInlineString() {
        return String.format("%s | %s | Qty=%d", code, name, quantity);
    }
}