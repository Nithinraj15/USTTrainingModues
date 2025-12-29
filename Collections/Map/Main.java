public class Main {
    public static void main(String[] args) {
        // Create a library instance
        Library library = new Library();

        // Create some books and members
        Book book1 = new Book("B001", "Java Programming");
        Book book2 = new Book("B002", "Data Structures");
        Member member1 = new Member("M001", "Alice");
        Member member2 = new Member("M002", "Bob");

        // Add books and members to the library
        library.addBook(book1);
        library.addBook(book2);
        library.addMember(member1);
        library.addMember(member2);

        // Issue a book to a member
        System.out.println(library.issueBook("B001", "M001")); // Success
        System.out.println(library.issueBook("B001", "M002")); // Already issued

        // Return a book
        System.out.println(library.returnBook("B001", "M001")); // Success
        System.out.println(library.returnBook("B001", "M001")); // Not issued
    }
}
