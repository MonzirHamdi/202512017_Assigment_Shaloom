class Rectangle {
    double width, height;
    Rectangle() { this(1, 1); }
    Rectangle(double side) { this(side, side); }
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    double area() { return width * height; }
    double perimeter() { return 2 * (width + height); }
    void scale(double factor) {
        width *= factor; height *= factor;
    }
    void scale(double fx, double fy) {
        width *= fx; height *= fy;
    }
}
public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(4);
        Rectangle r3 = new Rectangle(5, 3);
        System.out.println("Default area: " + r1.area());
        System.out.println("Square area: " + r2.area());
        System.out.println("Rectangle area: " + r3.area());
        System.out.println("Perimeter: " + r3.perimeter());
        r3.scale(2);
        System.out.println("After scale(2): " + r3.area());
        r3.scale(2, 3);
        System.out.println("After scale(2, 3): " + r3.area());
    }
}