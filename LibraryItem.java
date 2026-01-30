
public abstract class LibraryItem {
    private String id;
    private String title;
    private boolean isBorrowed;
    
    // Constructor
    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
        this.isBorrowed = false;
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public boolean isBorrowed() {
        return isBorrowed;
    }
    
    // Borrow and return methods
    public void borrowItem() {
        isBorrowed = true;
    }
    
    public void returnItem() {
        isBorrowed = false;
    }
    
    public abstract String getItemType();
    
    // Display method
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Type: " + getItemType());
        System.out.println("Status: " + (isBorrowed ? "Borrowed" : "Available"));
    }
}