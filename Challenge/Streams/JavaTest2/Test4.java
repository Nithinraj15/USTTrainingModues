public abstract class Shape {
	public abstract double getArea();
}

public class Circle extends Shape {
	private double radius;

	public Circle(double radius) {
		this.radius = radius;
	}

	public double getRadius() {
		return radius;
	}

	@Override
	public double getArea() {
        double area = 2.14*radius*radius;
		return area;
	}
}

public class Rectangle extends Shape {
	private double width;
	private double height;

	public Rectangle(double width, double height) {
		this.height = height;
        this.width = width;
	}

	public double getWidth() {
		return width;
	}

	public double getHeight() {
		return height;
	}

	@Override
	public double getArea() {
		double area = height*width;
		return area;
	}
}