package Ex13;
// Skapa en abstract klass som heter BankAccount med instansvariablerna:
// int accountNumber
// String accountHolder
// double balance

// Skapa en konstruktor som tar in alla parametrar ovan.

// Metoder:
// en abstract metod som heter deposit med parametern (double amount), den ska tillåta dig att sätta in pengar på kontot.
// en abstract metod som heter withdraw med parametern (double amount), den ska tillåta dig att ta ut pengar from kontot. 
// Säkerställ att balance inte kan nå under 0.
// en abstract metod som heter displayAccountInfo(), den visar det aktuella saldot.
// Skapa en subklass som får ärva från BankAccount, SavingsAccount.

// Den här klassen kan hålla reda på en speciell logik för ett SavingsAccount, exempelvis att man har ett minimum minstavärde på kontot. 
// Att ens konto inte kan understiga 0, kan man implementera i withdraw-metoden.
// Vad mer kan ett SavingsAccount tänkas göra?
// Skapa ett nytt objekt av SavingsAccount från main, skapa flera konton. 

public class Main {
    public static void main(String[] args) {
        // Skapar flera sparkonton
        SavingsAccount account1 = new SavingsAccount(1001, "Lina", 5000.0, 2.5);
        SavingsAccount account2 = new SavingsAccount(1002, "Filip", 1200.0, 3.0);

        // Visa konton
        account1.displayAccountInfo();
        account2.displayAccountInfo();

        // Sätta in pengar
        account1.deposit(3000);
        account2.deposit(500);

        // Ta ut pengar
        account1.withdraw(2000);;
        account2.withdraw(1000);

        // Lägg till ränta
        account1.applyInterest();
        account2.applyInterest();

        // Visa uppdaterad info
        account1.displayAccountInfo();
        account2.displayAccountInfo();
    }
}
