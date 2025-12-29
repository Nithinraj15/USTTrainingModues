class BaseClass {
	protected void performAction(int value) {
		System.out.println("BaseClass performing action with int: " + value);
	}
}

class DerivedClass extends BaseClass {
	// Your code here: Override performAction(int value) and call super.performAction()
	@Override
	public void performAction(int value) {
		System.out.println("DerivedClass overriding action with int: " + value);
		super.performAction(value);
	}

	// Your code here: Overload performAction(String message)
	public void performAction(String message) {
		System.out.println("DerivedClass performing action with String: " + message);
	}
}

/*
public class Main {
	public static void main(String[] args) {
		DerivedClass dc = new DerivedClass();
		dc.performAction(10);
		dc.performAction("Hello");

		BaseClass bc = new DerivedClass(); // Polymorphic call
		bc.performAction(20);

		// Explanation of protected:
		// The 'protected' access modifier allows a member (method or field) to be accessed
		// within its own package and by subclasses (even if in a different package).
		// This is demonstrated by DerivedClass being able to override and call super.performAction(int value).
		// If performAction in BaseClass was 'private', DerivedClass would not be able to override or access it directly.
		// If it was 'public', it would be accessible everywhere.
	}
}
*/