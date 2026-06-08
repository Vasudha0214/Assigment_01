package training;

class LoanCalculator {

    void calculateLoan(int amount) {
        System.out.println("Loan Amount: " + amount);
    }

    void calculateLoan(int amount, double interestRate) {
        System.out.println("Loan Amount: " + amount);
        System.out.println("Interest Rate: " + interestRate);
    }
}

public class LoanMain {

    public static void main(String[] args) {

        LoanCalculator l = new LoanCalculator();

        l.calculateLoan(50000);

        l.calculateLoan(50000, 8.5);
    }
}