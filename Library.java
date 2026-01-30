import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<LibraryItem> items;
    
    // Constructor
    public Library() {
        items = new ArrayList<>();
    }
    
    // Add item to library
    public void addItem(LibraryItem item) {
        items.add(item);
    }
    
    // Borrow item by ID
    public void borrowItem(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                item.borrowItem();
                return;
            }
        }
    }
    
    // Return item by ID
    public void returnItem(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                item.returnItem();
                return;
            }
        }
    }
    
    // Display all items
    public void displayAllItems() {
        if (items.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        
        System.out.println("\n=== Library Items ===");
        for (LibraryItem item : items) {
            item.displayInfo();
        }
        System.out.println("=====================\n");
    }
    
    // Get count of items
    public int getItemCount() {
        return items.size();
    }
}