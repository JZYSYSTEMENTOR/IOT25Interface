package klass13;

public class Main {
    public static void main(String[] args){
        SavingsAccount Account1 = new SavingsAccount(1111, "Queenie", 3000);
        SavingsAccount Account2 = new SavingsAccount(2222, "Joy", 5000);

        Account1.deposit(500);
        Account1.withdraw(2000);
        Account1.displayAccountInfo();

        Account2.deposit(100);
        Account2.withdraw(2000);
        Account2.displayAccountInfo();
    }
}
