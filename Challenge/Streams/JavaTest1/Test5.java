import java.io.IOException;

class Processor {
	public Object process() throws Exception {
		// Your code here: Return an Object or throw an Exception
		return "Processing generic object";
	}
}

class StringProcessor extends Processor {
	// Your code here: Override process() with covariant return type and specific exception
	@Override
	public String process() throws IOException {
		// Example: throw new IOException("Error processing string");
		return "Processing specific string";
	}
}


public class Main {
	public static void main(String[] args) {
		Processor p = new Processor();
		try {
			System.out.println(p.process());
		} catch (Exception e) {
			System.out.println("Processor caught: " + e.getClass().getSimpleName());
		}

		StringProcessor sp = new StringProcessor();
		try {
			System.out.println(sp.process());
		} catch (IOException e) {
			System.out.println("StringProcessor caught: " + e.getClass().getSimpleName());
		} catch (Exception e) { // Catch broader exception if StringProcessor.process() does not throw IOException
			System.out.println("StringProcessor caught: " + e.getClass().getSimpleName());
		}

		Processor polyProc = new StringProcessor(); // Polymorphic call
		try {
			System.out.println(polyProc.process());
		} catch (Exception e) { // Must catch general Exception because declared in Processor
			System.out.println("Polymorphic call caught: " + e.getClass().getSimpleName());
		}
	}
}