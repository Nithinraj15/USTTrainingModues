package arrayOperations;

import java.util.Arrays;

public class RemoveDup {
	public static void main(String[] args) {
		int []arr = {51,24,13,42,35,51,13,24};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		System.out.println("Sorted Array: " + Arrays.toString(arr));
		int count = 1;
		for(int i=1;i<arr.length;i++) {
			if(arr[i] != arr[i-1]) {
				arr[count++] = arr[i];
			}
		}
		arr = Arrays.copyOf(arr, count);
		System.out.println(Arrays.toString(arr));
	}
}
