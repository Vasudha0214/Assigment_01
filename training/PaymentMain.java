package training;

interface Payment {

    void makePayment();
}

class UPI implements Payment {

    public void makePayment() {
        System.out.println("Payment done through UPI");
    }
}

class CreditCard implements Payment {

    public void makePayment() {
        System.out.println("Payment done through Credit Card");
    }
}

public class PaymentMain {

    public static void main(String[] args) {

        Payment p1 = new UPI();
        p1.makePayment();

        Payment p2 = new CreditCard();
        p2.makePayment();
    }
}