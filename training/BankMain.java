package training;

class Bank {

    final String IFSC = "HDFC0001";

    final void showIFSC() {
        System.out.println("IFSC: " + IFSC);
    }
}

class HDFCBank extends Bank {

 
}

public class BankMain {

    public static void main(String[] args) {

        HDFCBank h = new HDFCBank();
        h.showIFSC();
    }
}