class Shape {
    double area() { return 0; }
    String name() { return "Shape"; }
}
class Circle extends Shape {
    private double radius;
    Circle(double radius) { this.radius = radius; }
    @Override
    double area() { return Math.PI * radius * radius; }
    @Override
    String name() { return "Circle"; }
}
class Square extends Shape {
    private double side;
    Square(double side) { this.side = side; }
    @Override
    double area() { return side * side; }
    @Override
    String name() { return "Square"; }
}
class Triangle extends Shape {
    private double base, height;
    Triangle(double base, double height) {
        this.base = base; this.height = height;
    }
    @Override
    double area() { return 0.5 * base * height; }
    @Override
    String name() { return "Triangle"; }
}
public class Main {
    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;
        Shape largestShape = shapes[0];
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].area() > largestShape.area())
                largestShape = shapes[i];
        }
        return largestShape;
    }
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5), new Square(4), new Triangle(6, 8)
        };
        Shape result = largest(shapes);
        if (result != null) {
            System.out.println("Largest shape: " + result.name());
            System.out.println("Largest area: " + result.area());
        }
    }
}