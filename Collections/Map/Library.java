
import java.util.HashMap;

public class Library {
    private HashMap<String, Book> books = new HashMap<>();
    private HashMap<String, Member> members = new HashMap<>();
    public void addBook (Book book){
        if(!books.containsKey(book.getBookId())){
            books.put(book.getBookId(), book);
        }
    }
    public void addMember(Member member){
        if(!members.containsKey(member.getmemberId())){
            members.put(member.getmemberId(), member);
        }
    }
    public String issueBook(String bookId, String memberId){
        if(!books.containsKey(bookId)){
            return "Book not found";
        }
        if(!members.containsKey(memberId)){
            return "Member not found";
        }
        Book book = books.get(bookId);
        if(book.isIssued()){
            return "Book already issued";
        }
        book.issueBook();
        return "Book issued Successfully";
    }
    public String returnBook(String bookId, String memberId){
        if(!books.containsKey(bookId)){
            return "Book not found";
        }
        if(!members.containsKey(memberId)){
            return "Member not found";
        }
        Book book = books.get(bookId);
        if(!book.isIssued()){
            return "Book not issued";
        }
        book.returnBook();
        return"Book returned Successfully";
    }
}
