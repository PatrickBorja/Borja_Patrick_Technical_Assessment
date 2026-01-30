public class Magazine extends LibraryItem {
    private int issueNumber;
    
    // Constructor
    public Magazine(String id, String title, int issueNumber) {
        super(id, title);  // Call parent constructor
        this.issueNumber = issueNumber;
    }
    
    // Getter
    public int getIssueNumber() {
        return issueNumber;
    }
    
    // Implement abstract method
    @Override
    public String getItemType() {
        return "Magazine";
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("-------------------");
    }
}