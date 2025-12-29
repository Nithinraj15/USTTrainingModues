package arrayOperations;

public class LinearSearch {

	public static void main(String[] args) {
		int [] arr = {21,56,12,32,87,11,5};
		int target = 56;
		boolean isfound = false;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i] == target) {
				isfound = true;
				System.out.println("Element found at: " + i);
				break;
			}
		}
		System.out.println(isfound);
	}

}
