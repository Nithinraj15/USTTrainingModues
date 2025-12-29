class Animal {
	public Animal() {
		System.out.println("Animal constructor called.");
	}
	public void makeSound() {
		System.out.println("Animal makes a sound.");
	}
}

class Mammal extends Animal {
	public Mammal() {
		// Your code here: Call super constructor if needed, print Mammal constructor message
		super();
		System.out.println("Mammal constructor called.");
	}

	// Your code here: Override makeSound() for Mammal
	@Override
	public void makeSound() {
		System.out.println("Mammal roars.");
	}
}

class Dog extends Mammal {
	// Your code here: Add instance initializer block
	{
		System.out.println("Dog instance initializer block.");
	}

	public Dog() {
		// Your code here: Call super constructor if needed, print Dog constructor message
		super();
		System.out.println("Dog constructor called.");
	}

	// Your code here: Override makeSound() for Dog, calling super.makeSound()
	@Override
	public void makeSound() {
		super.makeSound();
		System.out.println("Dog barks.");
	}
}