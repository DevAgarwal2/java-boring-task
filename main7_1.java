public class main7_1 {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(4, 5);
        Shape s2 = new Circle(3);
        Shape s3 = new Triangle(4, 6);
        System.out.println("Rectangle Area: " + s1.getArea());
        System.out.println("Circle Area: " + s2.getArea());
        System.out.println("Triangle Area: " + s3.getArea());
    }
}
interface Shape {
    double getArea();
}

class Rectangle implements Shape {
    double length, width;
    Rectangle(double l, double w) {
        length = l;
        width = w;
    }
    public double getArea() {
        return length * width;
    }
}

class Circle implements Shape {
    double radius;
    Circle(double r) {
        radius = r;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle implements Shape {
    double base, height;
    Triangle(double b, double h) {
        base = b;
        height = h;
    }
    public double getArea() {
        return 0.5 * base * height;
    }
}


