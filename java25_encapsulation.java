class Account {
    private String owner;
    private double balance;

    // Constructor
    Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Setter
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    // Another Setter
    public void withdraw(double amount) {
        if (amount <= balance) balance -= amount;
        else System.out.println("Insufficient funds!");
    }
}


public class java25_encapsulation {
    public static void main(String[] args) {
        Account a1 = new Account("Harsh", 5000);
        a1.deposit(2000);
        a1.withdraw(3000);
        System.out.println("Balance: " + a1.getBalance());
    }
}
