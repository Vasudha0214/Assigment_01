package training;

interface Transport {

    void booking();
}

class Bus implements Transport {

    public void booking() {
        System.out.println("Bus Ticket Booked");
    }
}

class Flight implements Transport {

    public void booking() {
        System.out.println("Flight Ticket Booked");
    }
}

public class TransportMain {

    public static void main(String[] args) {

        Transport t;

        t = new Bus();
        t.booking();

        t = new Flight();
        t.booking();
    }
}