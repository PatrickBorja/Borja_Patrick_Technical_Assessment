// Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Library Management System ===\n");
        
        // Create library
        Library library = new Library();
        
        // Create books
        System.out.println("Creating books...");
        Book book1 = new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald");
        Book book2 = new Book("B002", "To Kill a Mockingbird", "Harper Lee");
        Book book3 = new Book("B003", "1984", "George Orwell");
        
        // Create Magazines
        System.out.println("Creating magazines...");
        Magazine magazine1 = new Magazine("M001", "National Geographic", 256);
        Magazine magazine2 = new Magazine("M002", "Time", 432);
        Magazine magazine3 = new Magazine("M003", "Scientific American", 789);
        
        System.out.println("\n=== Adding items to library ===");
        // Adding to Library
        library.addItem(book1);
        library.addItem(book2);
        library.addItem(book3);
        library.addItem(magazine1);
        library.addItem(magazine2);
        library.addItem(magazine3);
        
        System.out.println("Total items added: " + library.getItemCount());
        
        // Display 
        System.out.println("\n=== Displaying all library items ===");
        library.displayAllItems();
        //Borrow
        System.out.println("=== Borrowing items ===");

        library.borrowItem("B001"); 
        library.borrowItem("M002");  
        
        System.out.println("\n=== After borrowing ===");
        library.displayAllItems();
        //Return
        System.out.println("=== Returning items ===");

        library.returnItem("B001");  
        //Status
        System.out.println("\n=== Final library status ===");
        library.displayAllItems();
    }
}