package Task1;

public class StringUtils {
	public static String reverseString(String input) {
		if(input == null) {
			return null;
		}
		StringBuilder str = new StringBuilder(input);
		String reverse = str.reverse().toString();
		return reverse;
	}
	public  static boolean isPalindrome(String str1) {
		if(str1 == null) {
			return false;
		}
		if (str1.isEmpty()) {
            return true; 
        }

		String palinou = str1.replaceAll("\\s+", "").toLowerCase();
		String reversedStr = reverseString(palinou);
		return palinou.equals(reversedStr);
	}
	public static void main(String args[]) {
		String str = "hello";
        System.out.println("Reversed String: " + reverseString(str));
        String palindromeTest = "A man a plan a canal Panama";
        System.out.println("Is palindrome: " + isPalindrome(palindromeTest));
        System.out.println("Is 'Racecar' palindrome: " + isPalindrome("Racecar"));
        System.out.println("Is 'hello' palindrome: " + isPalindrome("hello"));
        System.out.println("Is empty string palindrome: " + isPalindrome(""));
	}
}
