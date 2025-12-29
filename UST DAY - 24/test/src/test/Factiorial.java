package test;

import java.util.LinkedHashMap;
import java.util.Map;

public class Factiorial {
	public static void main(String args[]) {
		int a = 20;
		int b = 40;
		Map<Integer, Integer> maplist = new LinkedHashMap<>();
		for(int i=a; i<=b;i++) {
			int fact = 1;
			for(int j=1;j<=i;j++) {
				fact = fact*j;
			}
			maplist.put(i, fact);
		}
		System.out.println(maplist);
	}
}
