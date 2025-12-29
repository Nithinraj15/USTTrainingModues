package test;
class InvalidEmployeeIdException extends Exception {
	public InvalidEmployeeIdException(String message) {
		super(message);
	}
}

class Employee {
	
	private String id;
	private String name;
	private double salary;

	public Employee(String id, String name, double salary) throws InvalidEmployeeIdException {
		// Your code here to validate ID format using regex or other string methods
		// Throw InvalidEmployeeIdException if format is incorrect
		if(!id.matches("EMP\\d{3}")) {
			throw new InvalidEmployeeIdException("Invalid Employee ID format. ID should be like 'EMP123'.");
		}
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public String getId() { return id; }
	public String getName() { return name; }
	public double getSalary() { return salary; }

	@Override
	public String toString() {
		return "Employee ID: " + id + ", Name: " + name + ", Salary: " + salary;
	}
}

