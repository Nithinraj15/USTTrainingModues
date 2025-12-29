
import java.util.Scanner;

public class BookMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookList list = new BookList();
        int Choice;
        do{
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add a Book");
            System.out.println("2. Remove a Book");
            System.out.println("3. Search for a Book by Title");
            System.out.println("4. Search for a Book by Author");
            System.out.println("5. Display All Books");
            System.out.println("6. Sort Books by Title");
            System.out.println("7. Sort Books by Author");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            Choice = sc.nextInt();
            sc.nextLine();
            switch(Choice){
                case 1:
                    System.out.println("Enter the ISBN: ");
                    String ISBN = sc.nextLine();
                    System.out.println("Enter the name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter the author: ");
                    String author = sc.nextLine();
                    if(!list.availableBook(ISBN)){
                            Book newBook = new Book(ISBN, name, author);
                            list.addBook(newBook);
                    }else{
                        System.out.println("Book Already Found");
                    }
                    break;

                case 2:
                    System.out.println("Enter the ISBN to remove: ");
                    String ISBNRE = sc.nextLine();
                    if(list.removeBook(ISBNRE)){
                        System.out.println("Your Book removed Successfully");
                    }else{
                        System.out.println("Book not Found");
                    }
                    break;

                case 3:
                    System.out.println("Enter the Book Name to search: ");
                    String bookname = sc.nextLine();
                    if(list.SearchBook(bookname) != null){
                        System.out.println("Book Found " + list.SearchBook(bookname));
                    }else{
                        System.out.println("Book not Found");
                    }
                    break;
                case 4:
                    System.out.println("Enter the Book author to search: ");
                    String Bookauthor = sc.nextLine();
                    if(list.searchAuthor(Bookauthor) != null){
                        System.out.println("Author Found " + list.searchAuthor(Bookauthor));
                    }else{
                        System.out.println("Author not Found");
                    }
                    break;
                case 5:
                    list.DisplayBook();
                    break;
                case 6:
                    list.sortname();
                     System.out.println("Books sorted by title.");
                     list.DisplayBook();
                    break;
                case 7:
                    list.sortAuthor();
                     System.out.println("Books sorted by Author.");
                     list.DisplayBook();
                    break;
                case 8:
                    System.out.println("Existing");
                    break;
                 default:
                    System.out.println("Invalid choice! Please choose again.");
            }
        }while(Choice<=8);
    }
}
