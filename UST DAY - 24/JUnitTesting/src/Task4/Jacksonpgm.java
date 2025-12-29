package Task4;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
public class Jacksonpgm {
	public static void main(String args[])throws Exception {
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
		ObjectMapper mapper = new ObjectMapper();
		List<Book> books = 
		
	}
}
