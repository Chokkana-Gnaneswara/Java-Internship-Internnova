abstract class Shape {

    abstract double calculateArea();

    public void displayMessage() {
        System.out.println("Calculating the area of the shape...");
    }
}


class Circle extends Shape {

    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return 3.14 * radius * radius;
    }
}


class Rectangle extends Shape {

    double length;
    double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double calculateArea() {
        return length * width;
    }
}


class Task_3_Main {

    public static void main(String[] args) {

        Shape circle = new Circle(5);

        Shape rectangle = new Rectangle(10, 6);

        System.out.println("===== Circle =====");

        circle.displayMessage();
        System.out.println("Circle Area: " + circle.calculateArea());

        System.out.println();

        System.out.println("===== Rectangle =====");

        rectangle.displayMessage();
        System.out.println("Rectangle Area: " + rectangle.calculateArea());
    }
}




























































