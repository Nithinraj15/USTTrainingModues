import java.util.ArrayList;
import java.util.List;

public class Task1 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Laptop");
        list.add("Monitor");
        list.add("Keyboard");
        list.add("Webcam");
        list.add("Speaker");
        list.add("Printer");
        list.add("Headphones");
        System.out.println("Original List: " + list);
        System.out.println("After Added to Stream");
        list.stream().forEach(i-> System.out.println(i));
        long result = list.stream().filter(s->s.toLowerCase().startsWith("M")).count();
        System.out.println("count of filtered the value start with 'M': " + result);
        list.stream()
        .filter(s->s.length()>6)
        .map(String::toUpperCase)
        .forEach(System.out::println);
    }
}
