package string;

public class StringBufferpgm {
	public static void main(String args[]) {
		StringBuffer str = new StringBuffer("Mutable Strings Are Great!");
		str.reverse();
		int start = str.indexOf("sgnirtS");
		int end = start + "sgnirtS".length();
		str.replace(start,end,"Objects");
		System.out.println(str);
	}
}
