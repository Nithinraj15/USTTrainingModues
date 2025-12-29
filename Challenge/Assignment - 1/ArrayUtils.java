public class ArrayUtils{
    public static int findLargest(int[] numbers){
        int largest = numbers[0];
        for(int i=0; i<numbers.length; i++){
            if(numbers[i] > largest){
                largest = numbers[i];
            }
        }
         return largest;
    }
    public static void main(String[] args) {
        System.out.println(findLargest(new int[]{1,5,2,9,3}));
        System.out.println(findLargest(new int[]{-10,-5,-2}));
        System.out.println(findLargest(new int[]{7}));
    }
}