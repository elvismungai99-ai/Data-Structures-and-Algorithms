import java.util.Scanner;

class BankAccount {
    String accountNumber;
    double balance;

    BankAccount(String number, double initialDeposit){
        this.accountNumber = number;
        this.balance = initialDeposit;
    }

    void deposit (double amount) {
        balance = balance + amount;
    }
    void withdraw (double amount) {
        if (balance>=amount) {
            balance = balance - amount;
        }else {
            System.out.println("Error : insufficient funds");
        }
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    SavingsAccount (String number, double initialDeposit, double rate) {
        super(number, initialDeposit);
        this.interestRate = rate;
    }

    void addInterest() {
        double interest = balance * (interestRate /100);
        deposit(interest);
    }
}

class CurrentAccount extends BankAccount {
    double overdraftLimit;
    CurrentAccount (String number, double initialDeposit, double limit) {
        super(number, initialDeposit);
        this.overdraftLimit = limit;
    }
    @Override
    void withdraw (double amount) {
        if ((balance + overdraftLimit) >=amount) {
            balance = balance - amount;
        }else {
            System.out.println("Error: overdraft limit exceeded");
        }
    }
}

//main method



public class BankingSystem {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter account number");
        String userActNum = scanner.nextLine();

        System.out.println("enter initial deposit");
        double userInitialDeposit = scanner.nextDouble();

        System.out.println("enter interest rate for savings");
        double userRate = scanner.nextDouble();

        System.out.println("overdraft limit for current account");
        double userLimit = scanner.nextDouble();

        SavingsAccount savingsObj = new SavingsAccount(userActNum, userInitialDeposit, userRate);
        CurrentAccount currentObj = new CurrentAccount(userActNum, userInitialDeposit, userLimit);

        System.out.println("testing savings account");
        savingsObj.addInterest();
        System.out.println("balance after interest: " + savingsObj.balance);

        System.out.println("Testing the current account");
        System.out.println("enter amount to withdraw from the current account");
        double withdrawAmt = scanner.nextDouble();

        currentObj.withdraw(withdrawAmt);
        System.out.println("current balance: " + currentObj.balance);

        scanner.close();
    }
}
