package training;

class Shape {

    public void area() {
        System.out.println("Area of Shape");
    }
}

class Rectangle extends Shape {

    @Override
    public void area() {
        System.out.println("Area of Rectangle");
    }
}

class Circle extends Shape {

    @Override
    public void area() {
        System.out.println("Area of Circle");
    }
}

public class ShapeMain {

    public static void main(String[] args) {

        Shape s;

        s = new Rectangle();
        s.area();

        s = new Circle();
        s.area();
    }
}