import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
public class JacksonExample{
    public static void main(String[] args) {
        String jsonBooksJackson = """
                    [
                    {
                        "title": "The Hitchhiker's Guide to the Galaxy",
                        "author": "Douglas Adams",
                        "publicationYear": 1979,
                        "isbn": "978-0345391803"
                    },
                    {
                        "title": "Pride and Prejudice",
                        "author": "Jane Austen",
                        "publicationYear": 1813,
                        "isbn": "978-0141439518"
                    }
                    ]
                    """;
        ObjectMapper objectmapper = new ObjectMapper();
        try {
            List<Book> mapper = objectmapper.convertValue(jsonBooksJackson, objectmapper.getTypeFactory().constructCollectionType(List.class, Book.class));
            for (Book book : books) {
                System.out.println("Title: " + book.getTitle());
                System.out.println("Author: " + book.getAuthor());
                System.out.println("Publication Year: " + book.getPublicationYear());
                System.out.println("ISBN: " + book.getIsbn());
                System.out.println();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}