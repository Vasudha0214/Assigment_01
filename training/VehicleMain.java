package training;

class Vehicle {

    public void fuelType() {
        System.out.println("Runs on fuel");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void fuelType() {
        System.out.println("Runs on electricity");
    }
}

public class VehicleMain {

    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        v.fuelType();

        ElectricCar e = new ElectricCar();
        e.fuelType();
    }
}