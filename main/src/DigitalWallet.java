import java.util.Random;
import java.util.Scanner;

public class DigitalWallet {

    //private attributes that are hidden
    private double balance;
    private int pin = 0;
    private final double transactionLimit;

    public DigitalWallet (double initialBalance, double limit) {
        this.balance = initialBalance;
        this.pin = pin;
        this.transactionLimit = limit;

        //auto generate the four digit pin
        Random rand = new Random();
        this.pin = 1000 + rand.nextInt(9000);
        System.out.println("walllet created: your pin is : " + this.pin);
    }

    public String sendMoney (double amount, int enteredPin) {
        if (enteredPin != this.pin) {
            System.out.println("Error! invalid pin");
        }

        if (amount > this.transactionLimit) {
            System.out.println("Eror: transaction limit exceeds amount: " + this.transactionLimit);
        }

        if (amount > this.balance) {
            System.out.println("Error! you do not have enough funds:");
        }

        this.balance -= amount;
        System.out.println("Success! money sent" + amount + ".New Balance: " + this.balance);
        return "";
    }

    public void showBalance(int enteredPin) {
        if (enteredPin == this.pin) {
            System.out.println("Access granted: currentbalance: " + this.balance);
        }else{
            System.out.println("Access denied: wrong pin and cannot access the balance.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter your initial deposit: ");
        double startBalance = scanner.nextDouble();

        System.out.print("set your pre transaction limit: ");
        double setLimit = scanner.nextDouble();

        DigitalWallet userWallet = new DigitalWallet(setLimit, startBalance);
        System.out.print("enter your oin to see your balance");
        int inputPin = scanner.nextInt();
        userWallet.showBalance(inputPin);

        System.out.print("enter amount you want to send: ");
        double sendAmt = scanner.nextDouble();
        System.out.print("confirm pin: ");
        int confirmPin = scanner.nextInt();
        userWallet.sendMoney(sendAmt, confirmPin);

        scanner.close();
    }
}

