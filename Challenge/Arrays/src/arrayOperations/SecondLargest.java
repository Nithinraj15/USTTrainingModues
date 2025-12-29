package arrayOperations;

public class SecondLargest {
	public static void main(String[] args) {
		int []arr = {51,10,35,13,24};
		int largest = Integer.MIN_VALUE;
		int secondlargest = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				secondlargest = largest;
				largest = arr[i];
			}else if(arr[i]>secondlargest && largest!=arr[i]) {
				secondlargest = arr[i];
			}
		}
		System.out.println("Second largest number in array is: " + secondlargest);
	}
}
