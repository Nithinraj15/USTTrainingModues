package string;

public class StringOperation {
    public static void main(String args[]){
        //created a original String
        String originalString = "Hello Java";
        //Printing the Original String
        System.out.println("Original String: " + originalString);
        //Changing the Original String to UpperCase
        String upperCaseString = originalString.toUpperCase();
        //Printing the Uppercase String
        System.out.println("UpperCase String: " + upperCaseString);
        //Printing the Original String
        System.out.println("Original String: " + originalString);
        String replacedString = originalString.replace("Java","World");
        System.out.println("Replaced String: " + replacedString);
        //Printing the Original String
        System.out.println("Original String: " + originalString);
        String concatenatedString = originalString.concat(" Welcome!");
        //Printing the Concatenated String
        System.out.println("Concatenated String: " + concatenatedString);
        //Printing the Original String
        System.out.println("Original String: " + originalString);
    }
}

