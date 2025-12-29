public class StringUtil {
    public String reverseString(String str) {
        if (str == null) {
            return null;
        }
        if (str.isEmpty()) {
            return "";
        }
        StringBuilder reversedBuilder = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversedBuilder.append(str.charAt(i));
        }
        return reversedBuilder.toString();
    }
}