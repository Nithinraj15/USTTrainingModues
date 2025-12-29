import java.util.Scanner;

// Custom Exception
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

public class SalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine();

            System.out.print("Enter basic salary: ");
            double basicSalary = Double.parseDouble(sc.nextLine());

            System.out.print("Enter bonus: ");
            double bonus = Double.parseDouble(sc.nextLine());

            // Validation
            if (basicSalary < 0 || bonus < 0) {
                throw new InvalidSalaryException("Salary or bonus cannot be negative!");
            }

            // Salary Calculation
            double totalSalary = basicSalary + bonus;
            System.out.println("Employee: " + name);
            System.out.println("Total Salary: " + totalSalary);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter numeric values for salary and bonus.");
        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Calculation finished.");
        }

        sc.close();
    }
}
