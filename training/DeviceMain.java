package training;

class Device {

    void start() {
        System.out.println("Device Started");
    }
}

class Mobile extends Device {

    void calling() {
        System.out.println("Calling Feature");
    }
}

class SmartPhone extends Mobile {

    void internet() {
        System.out.println("Internet Feature");
    }
}

public class DeviceMain {

    public static void main(String[] args) {

        SmartPhone s = new SmartPhone();

        s.start();
        s.calling();
        s.internet();
    }
}