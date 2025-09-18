package WarehouseLoadingSystem;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
        Deque<Item> warehouseStack = new ArrayDeque<>();
        Deque<Truck> truckQueue = new ArrayDeque<>();
 
        while (true) {
            System.out.print(
            "========= WAREHOUSE LOADING SYSTEM =========\n" 
            + "[1] Store item (push)\n" 
            + "[2] View warehouse stack\n" 
            + "[3] Register arriving truck (enqueue)\n" 
            + "[4] View waiting trucks\n" 
            + "[5] Load next truck (pop item + poll truck)\n" 
            + "[0] Exit\n" 
            + "Choose an option: "
            );
 
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input. Please enter a number from 0 to 5.\n");
                continue;
            }
 
            System.out.println();
 
            switch (choice) {
                case 1: // Store item
                    System.out.print("Enter item code: ");
                    String code = scanner.nextLine();
 
                    System.out.print("Enter item name: ");
                    String name = scanner.nextLine();
 
                    int qty;
                    try {
                        System.out.print("Enter quantity: ");
                        qty = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("\nInvalid quantity. Must be a number.\n");
                        break;
                    }
 
                    Item item = new Item(code, name, qty);
                    warehouseStack.push(item);
                    System.out.println("\nStored: " + item.toInlineString());
                    break;
 
                case 2: // View warehouse stack
                    if (warehouseStack.isEmpty()) {
                        System.out.println("Warehouse is empty.");
                    } else {
                        System.out.println("TOP →");
                        for (Item i : warehouseStack) {
                            System.out.println(i);
                        }
                        System.out.println("← BOTTOM");
                    }
                    break;
 
                case 3: // Register truck
                    System.out.print("Truck plate: ");
                    String plate = scanner.nextLine();
 
                    System.out.print("Driver name: ");
                    String driver = scanner.nextLine();
 
                    Truck truck = new Truck(plate, driver);
                    truckQueue.offer(truck);
                    System.out.println("\nRegistered: " + truck.toInlineString());
                    break;
 
                case 4: // View waiting trucks
                    if (truckQueue.isEmpty()) {
                        System.out.println("No trucks waiting.");
                    } else {
                        System.out.println("FRONT →");
                        for (Truck t : truckQueue) {
                            System.out.println(t);
                        }
                        System.out.println("← REAR");
                    }
                    break;
 
                case 5: // Load next truck
                    if (warehouseStack.isEmpty()) {
                        System.out.println("No items to load.");
                    } else if (truckQueue.isEmpty()) {
                        System.out.println("No trucks waiting.");
                    } else {
                        Item loadedItem = warehouseStack.pop();
                        Truck loadingTruck = truckQueue.poll();
                        System.out.println("Loaded: " + loadedItem.toInlineString() + " → " + loadingTruck.toInlineString());
                        System.out.println("Remaining items in warehouse: " + warehouseStack.size());
                        System.out.println("Remaining trucks waiting: " + truckQueue.size());
                    }
                    break;
 
                case 0: // Exit
                    System.out.println("Exiting program...");
                    return;
                
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println("\n--------------------------------------------\n");
        }
    }
}