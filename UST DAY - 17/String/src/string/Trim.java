package string;

public class Trim {
    public static void main(String args[]){
        String rawMessage = "  * Hello World! This is a secret message. Code: XYZ-789. Do not share! * ";
        System.out.println("Original Message: " + rawMessage);
        String cleanedMessage = rawMessage.trim();
        if(cleanedMessage.startsWith("*") && cleanedMessage.endsWith("*")) {
        	cleanedMessage = cleanedMessage.substring(1,cleanedMessage.length()-1).trim();
        }
        System.out.println("Length of cleaned Message: " + cleanedMessage.length());
        System.out.println("cleaned Message: " + cleanedMessage);
        System.out.println("cleaned Message to UpperCase: " + cleanedMessage.toUpperCase());
        System.out.println("First index of the cleaned Message: " + cleanedMessage.indexOf("secret"));
        System.out.println("check the cleaned Message contains (Code:) ?...: " + cleanedMessage.contains("Code:"));
        int indexfin = cleanedMessage.indexOf("Code:")+"Code:".length();
        int indexend = cleanedMessage.indexOf(".",indexfin);
        System.out.println("Extract Message: " + cleanedMessage.substring(indexfin,indexend).trim());
        String replacedString = cleanedMessage.replace("secret", "confidential");
        System.out.println(replacedString);
        System.out.println(cleanedMessage.startsWith("Hello World!"));
    }
}

