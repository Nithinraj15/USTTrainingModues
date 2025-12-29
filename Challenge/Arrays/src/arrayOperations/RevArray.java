package arrayOperations;

import java.util.Arrays;
import java.util.Scanner;

public class RevArray {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		int temp;
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Before Reversing : " + Arrays.toString(arr));
		// Method - 1
//		for(int i=0; i<n/2; i++) {
//			temp = arr[i];
//			arr[i] = arr[n-1-i];
//			arr[n-1-i] = temp;
//		}
		// Method -1
		Arrays.sort(arr);
//		int start = 0;
//		int end = n-1;
//		while(start<end) {
//			temp = arr[start];
//			arr[start] = arr[end];
//			arr[end] = temp;
//			start ++;
//			end--;
//		}
		System.out.println("After Reversing : " + Arrays.toString(arr));
	}
}
