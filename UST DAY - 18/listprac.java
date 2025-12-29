import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class listprac {
    public static void main(String[] args) {
        // Using ArrayList
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        System.out.println("ArrayList: " + arrayList);

        // Using LinkedList
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        System.out.println("LinkedList: " + linkedList);
        int [] arr = new int[linkedList.size()];
        for (int i = 0; i < linkedList.size(); i++) {
                arr[i] = linkedList.get(i);
        }
        System.out.print(Arrays.toString(arr));
        int arr3[] = {1,2,3,4};
        Integer arr4[] = new Integer[arr3];
        ArrayList <Integer> list1 = Arrays.asList(arr4);
    }
}
