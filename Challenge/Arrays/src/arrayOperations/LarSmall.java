package arrayOperations;

import java.util.Arrays;
import java.util.Scanner;

public class LarSmall {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter the " + i + " element: ");
			System.out.println();
			arr[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		int smallest = arr[0];
		int largest = arr[0];
		for(int num : arr) {
			if(num > largest) {
				largest = num;
				largest++;
			}
			if(num < smallest) {
				smallest = num;
			}
		}
		System.out.println("Largest Number is : " + largest);
		System.out.println("Smallest Number is : " + smallest);
	}
}
