package training;

class Account {

    private String accountHolderName;
    private double balance;

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setBalance(double balance) {

        if(balance < 0) {
            System.out.println("Balance cannot be negative");
        } else {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class AccountMain {

    public static void main(String[] args) {

        Account a = new Account();

        a.setAccountHolderName("Vasudha");
        a.setBalance(5000);

        System.out.println(a.getAccountHolderName());
        System.out.println(a.getBalance());
    }
}