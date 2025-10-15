package Ex13;

// kan inte skapa objekt direkt av BankAccount
public abstract class BankAccount {
    protected int accountNumber;
    protected String accountHolder;
    protected double balance;

    // Konstruktor
    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Abstrakta metoder (implementeras i subklasser)
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract void displayAccountInfo();

}
