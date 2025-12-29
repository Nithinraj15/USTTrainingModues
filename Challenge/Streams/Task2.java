import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
public class Task2 {
    public static void main(String[] args) {
        List<String> liststr = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "John", "Jane");
        Predicate<String> startsWithJ = str->str.startsWith("J");
        List<String> name = liststr.stream().filter(startsWithJ).collect(Collectors.toList());
        System.out.println("startsWithJ: "+name);
        List<Integer> listInt = Arrays.asList(10, 23, 15, 8, 30, 7);
        Predicate<Integer> isEven = inte->inte%2==0;
        List<Integer> even = listInt.stream().filter(isEven).collect(Collectors.toList());
        System.out.println("isEven: " + even);

        Consumer<String> printUppercase = st->System.out.println(st.toUpperCase() + "!");
        liststr.forEach(printUppercase);
        Consumer<Integer> printWithPrefix = in->System.out.println("Number: " + in);
        listInt.forEach(printWithPrefix);
         System.out.println("\nPrinting names that start with 'J' in uppercase with '!':");
        name.stream()
             .filter(startsWithJ)        // Step 1: Filter names starting with 'J'
             .forEach(printUppercase);  
    }
}
