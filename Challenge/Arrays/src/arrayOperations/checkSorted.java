package arrayOperations;

public class checkSorted {
	public static void main(String args[]) {
		int[] arr = {12,14,16,18,20};
		boolean isSorted = false;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]<arr[i+1]) {
				isSorted = true;
			}
		}
		System.out.println(isSorted);
	}
}
