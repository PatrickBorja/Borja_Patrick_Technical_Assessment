public class Book extends LibraryItem {
    private String author;
    
    // Constructor
    public Book(String id, String title, String author) {
        super(id, title);  // Call parent constructor
        this.author = author;
    }
    
    // Getter
    public String getAuthor() {
        return author;
    }
    
    @Override
    public String getItemType() {
        return "Book";
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Author: " + author);
        System.out.println("-------------------");
    }
}