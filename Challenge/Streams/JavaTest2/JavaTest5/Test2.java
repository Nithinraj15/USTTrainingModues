import java.util.Scanner;

public class SimpleCalculator {

	public int add(int a, int b) {
		int sum = a+b;
		return sum;
	}

	public int subtract(int a, int b) {
		int subt = a-b;
		return subt;
	}

	public int multiply(int a, int b) {
		int mul = a*b;
		return mul;
	}

	public double divide(int a, int b) {
        try{
		double div = a/b;
        return div;
        }catch(ArithmeticException e){
            System.err.println(e.getMessage());
        }
            return 0;
	}

	public static void performCalculation() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter first number: ");
		int num1 = scanner.nextInt();
		System.out.print("Enter second number: ");
		int num2 = scanner.nextInt();
		System.out.print("Enter operation (+, -, *, /): ");
		String operation = scanner.next();
		
		SimpleCalculator calculator = new SimpleCalculator();
         double result = 0; // Store result
        
        // Perform calculation based on the operation
        switch (operation) {
            case "+":
                result = calculator.add(num1, num2);
                break;
            case "-":
                result = calculator.subtract(num1, num2);
                break;
            case "*":
                result = calculator.multiply(num1, num2);
                break;
            case "/":
                result = calculator.divide(num1, num2);
                break;
            default:
                System.out.println("Invalid operation!");
                return; // Exit if operation is invalid
        }

        // Print the result of the operation
        System.out.println("Result: " + result);
	
	}

	public static void main(String[] args) {
        performCalculation();
	}
}