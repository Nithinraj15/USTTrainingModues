class Vehicle {
	public String startEngine() {
		return "Vehicle engine started.";
	}
}

class Car extends Vehicle {
	// Your code here: Override startEngine() for Car
	@Override
	public String startEngine() {
		return "Car engine started.";
	}
}

class Motorcycle extends Vehicle {
	// Your code here: Override startEngine() for Motorcycle
	@Override
	public String startEngine() {
		return "Motorcycle engine started.";
	}
}

/*
public class Main {
	public static void main(String[] args) {
		Vehicle[] vehicles = new Vehicle[2];
		vehicles[0] = new Car();
		vehicles[1] = new Motorcycle();

		for (Vehicle v : vehicles) {
			System.out.println(v.startEngine());
		}
	}
}
*/