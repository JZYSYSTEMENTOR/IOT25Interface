package klass13;

class SavingsAccount extends BankAccount{
    public SavingsAccount(int AccountNumber, String AccountHolder, double balance){
       super(AccountNumber,AccountHolder,balance);
}
    void deposit(double Amount){
        balance += Amount;
    }
    void withdraw(double Amount){
        if(balance - Amount >=0){
            balance -= Amount;
        } else {
            System.out.println("You don't have enough balance");
        }
    }
    public void displayAccountInfo() {
        System.out.println("Account number: " + AccountNumber);
        System.out.println("Account holder: " + AccountHolder);
        System.out.println("Account balance: " + balance);
    }
}
