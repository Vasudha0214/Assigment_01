package training;

class Engine {

    void engineInfo() {
        System.out.println("Engine: 1200 CC");
    }
}

class Car {

    Engine engine = new Engine();

    void carInfo() {
        System.out.println("Car Details");
        engine.engineInfo();
    }
}

public class CarMain {

    public static void main(String[] args) {

        Car c = new Car();

        c.carInfo();
    }
}