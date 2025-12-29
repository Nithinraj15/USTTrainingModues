package Task3;

public class StringUtility {
	public static String reverseString(String input) {
		assert input != null : "Input of the String cannot be null";
		
		StringBuilder str = new StringBuilder(input);
		String reverse = str.reverse().toString();
		assert reverse.length() == str.length(): "Reversed String length mismatch";
		assert reverseString(reverse).equals(input)  : "Double reversal did not return the original string";
		return reverse;
	}
	public static void main(String args[]) {
		System.out.println(reverseString("Java"));
		System.out.println(reverseString("madam"));
		System.out.println(reverseString("a"));
		System.out.println(reverseString(" "));
	}
}

