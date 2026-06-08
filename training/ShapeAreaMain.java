package training;

class ShapeArea {

    int length = 5;

    void square() {
        System.out.println("Area of Square = " + (length * length));
    }

    void rectangle() {
        int breadth = 4;
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    void circle() {
        double area = 3.14 * length * length;
        System.out.println("Area of Circle = " + area);
    }
}

public class ShapeAreaMain {

    public static void main(String[] args) {

    	ShapeArea s = new ShapeArea();
    	
        s.square();
        s.rectangle();
        s.circle();
    }
}