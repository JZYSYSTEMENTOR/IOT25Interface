package Ex13;

public class SavingsAccount extends BankAccount {
    private double interestRate; // ex: ränta 2.5%
    private double minBalance = 0.0; // får inte gå under noll

    // Konstruktor
    public SavingsAccount(int accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Överskriver metod (BankAccount)
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("\n"+ accountHolder + " put in " + amount + " kr. New currency: "
             + balance + " kr.");
        } else {
            System.out.println("You need to put in a postive amount");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("\n" + accountHolder + " withdraw " + amount + 
            " kr. Remaing amount on card: " + balance + " kr.");
        } else {
            System.out.println("Withdraw failed. The amount on the card is too low.");
        }
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("\nAccount: " + accountNumber);
        System.out.println("Owner: " + accountHolder);
        System.out.println("Balance: " + balance + " kr.");
        System.out.println("Rate: " + interestRate + "%");
    
    }

    // Räkna ut ränta
    public void applyInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
        System.out.println("\nInterest rate on: " + interest + " kr has been added. New currency: "
        + " kr.");
    }
}
