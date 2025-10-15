package klass13;

abstract class BankAccount {
    int AccountNumber;
    String AccountHolder;
    double balance;

public BankAccount(int AccountNumber, String AccountHolder, double balance){
     this.AccountNumber = AccountNumber;
     this.AccountHolder = AccountHolder;
     this.balance = balance;
}
  abstract void deposit(double Amount);
  abstract void withdraw(double Amount);
  abstract void displayAccountInfo();
}