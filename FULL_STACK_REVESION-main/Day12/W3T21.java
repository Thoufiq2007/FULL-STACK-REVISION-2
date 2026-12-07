class W3T21 {

    static class Shape {
        double area() {
            return 0;
        }
    }

    static class Circle extends Shape {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        double area() {
            return 3.14 * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        double length, width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        double area() {
            return length * width;
        }
    }

    static class Triangle extends Shape {
        double base, height;

        Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }

        double area() {
            return 0.5 * base * height;
        }
    }

    public static void main(String[] args) {

        Shape s;

        s = new Circle(5);
        System.out.println("Circle Area: " + s.area());

        s = new Rectangle(10, 5);
        System.out.println("Rectangle Area: " + s.area());

        s = new Triangle(8, 6);
        System.out.println("Triangle Area: " + s.area());
    }
}