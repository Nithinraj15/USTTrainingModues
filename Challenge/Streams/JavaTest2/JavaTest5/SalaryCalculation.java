import java.util.*;

// Custom exceptions
class InvalidHoursException extends Exception {
    public InvalidHoursException(String message) {
        super(message);
    }
}

class InvalidWageException extends Exception {
    public InvalidWageException(String message) {
        super(message);

    }
}

public class SalaryCalculation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SalaryCalculation sc = new SalaryCalculation();

        // Keep asking until valid hours and wages are entered
        double hr = 0;
        double wage = 0;

        // Get valid hours
        while (true) {
            System.out.println("Welcome");
            try {
                hr = sc.hours(scanner);
                break; // exit loop if valid
            } catch (InvalidHoursException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Get valid wage
        while (true) {
            try {
                wage = sc.wages(scanner);
                break; // exit loop if valid
            } catch (InvalidWageException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // Calculate salary
        double sal = hr * wage;
        sc.salary(sal);
    }

    public double hours(Scanner scanner) throws InvalidHoursException {
        System.out.println("Enter hours worked:");
        try{
        double hr = scanner.nextDouble();
        if (hr > 168 || hr < 0) { // max hours in a week, no negatives
            throw new InvalidHoursException("Hours must be between 0 and 168.");
        } else {
            System.out.println("Hours Worked: " + hr);
            return hr;
        }
    }catch(InputMismatchException e){
        scanner.next();
        throw new InvalidHoursException("Hour cannot be String.");
         
    }
    }

    public double wages(Scanner scanner) throws InvalidWageException {
        System.out.println("Enter hourly wage:");
        if(!scanner.hasNextDouble()){
            scanner.next();
            throw new InvalidWageException("Wage cannot be String.");
        }
        double wages = scanner.nextDouble();
        if (wages <= 0) {
            throw new InvalidWageException("Wage cannot be negative.");
        } else {
            System.out.println("Entered wage: " + wages);
            return wages;
        }
    
    }

    public void salary(double salry) {
        System.out.println("Salary: " + salry);
        System.out.println("Good Bye!");
    }
}
