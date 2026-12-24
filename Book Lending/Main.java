public class Main {
    public static void main(String[] args) {
        // Create two Book objects and one Magazine object independently (Aggregation requirement)
        Book book1 = new Book("B001", "Java Programming", "BC123", "S-101", "Dr. Bhatti");
        Book book2 = new Book("B002", "Data Structures", "BC124", "S-102", "Mark Allen");
        Magazine mag1 = new Magazine("M001", "Tech Monthly", "MC999", "S-201", 45);

        // Create one LibrarySection with capacity 4
        LibrarySection computingSection = new LibrarySection("Computing Section", 4);

        // Add the first 3 items
        computingSection.addItem(book1);
        computingSection.addItem(book2);
        computingSection.addItem(mag1);
        Book book3 = new Book("B003", "Digital Logic Design", "BC125", "S-103", "Dr. Imran");
        Magazine mag2 = new Magazine("M002", "AI Trends", "MC888", "S-202", 12);

        // Add 4th item (should succeed)
        computingSection.addItem(book3);

        // Try adding the 5th item (should show "Section full")
        computingSection.addItem(mag2);

        // Print section name and information of all stored items
        computingSection.displayItems();
    }
}