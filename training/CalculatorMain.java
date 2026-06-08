package training;

class MyCalculator {

    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }
}

public class CalculatorMain {

    public static void main(String[] args) {
    	
    	MyCalculator c = new MyCalculator();

        System.out.println(c.add(10, 20));
        System.out.println(c.add(10.5, 20.5));
    }
}