public class Calculator{
    public static int sum(int a, int b){
        int sum = a + b;
        return sum;
    } 
    public static void main(String[] args) {
        System.out.println(Calculator.sum(5,3));
        System.out.println(Calculator.sum(-1,10));
        System.out.println(Calculator.sum(0,0));
    }
}