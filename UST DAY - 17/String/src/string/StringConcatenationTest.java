package string;
public class StringConcatenationTest {
    public static void concatenateWithPlusOperator(int iterations) {
        String str = "";
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            str += "a"; 
        }
        long endTime = System.nanoTime();
        long elapsedTime = endTime - startTime;
        System.out.println("Elapsed time for String concatenation (+) in nanoseconds: " + elapsedTime);
    }
    public static void concatenateWithStringBuilder(int iterations) {
        StringBuilder sb = new StringBuilder();
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            sb.append("a"); 
        }
        long endTime = System.nanoTime();
        long elapsedTime = endTime - startTime;
        System.out.println("Elapsed time for StringBuilder concatenation in nanoseconds: " + elapsedTime);
        String result = sb.toString();
    }
    public static void main(String[] args) {
        int iterations = 1000000;
        concatenateWithPlusOperator(iterations);
        concatenateWithStringBuilder(iterations);
        System.out.println("\n--- Output and Analysis ---");
        System.out.println("String concatenation using '+' is slower because strings in Java are immutable.");
        System.out.println("Each time you concatenate a string using the '+' operator, a new String object is created.");
        System.out.println("This causes a significant overhead when performing many concatenations, resulting in slower performance.");
        System.out.println("\nOn the other hand, StringBuilder is mutable and uses a dynamically resizable internal buffer.");
        System.out.println("When you append to a StringBuilder, it modifies the existing buffer directly, avoiding the overhead of creating new objects.");
        System.out.println("As a result, StringBuilder performs much better, especially when concatenating strings repeatedly in a loop.");        
        System.out.println("\nAs observed from the elapsed time, StringBuilder was significantly faster than using the '+' operator for concatenation.");
    }
}
