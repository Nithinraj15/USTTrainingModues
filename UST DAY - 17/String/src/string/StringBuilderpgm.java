package string;

public class StringBuilderpgm {
	public static void main(String args[]) {
		StringBuilder str =  new StringBuilder("The quick brown fox ");
		//Appending the String with new String 
		System.out.println("Appended String is: " + str.append("jumps over the lazy dog."));
		//Inserting the new String before the one String
		System.out.println("Inserting the word at specific index: " + str.insert(4, "really "));
		//Finding the start and end index of the string "Brown "
		int start = str.indexOf("brown");
		int end = start+"brown".length()+1;
		System.out.println("Deleting the particular word: " + str.delete(start,end));
		//Print the String after all the operations
		System.out.println(str);
	}
}
