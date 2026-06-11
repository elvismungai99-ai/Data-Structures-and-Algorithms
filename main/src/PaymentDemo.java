import java.util.Scanner;

interface PaymentMethods {
    boolean processPayment(double amount);

    boolean validatePayment();

    String getPaymentDetails();
}


    class CreditCardPayment implements PaymentMethods {
        private String creditCardNumber;
        private String cardHolderName;
        private String expiryDate;
        private String cvv;

        public CreditCardPayment(String creditCardNumber, String cardHolderName, String expiryDate, String cvv) {
            this.creditCardNumber = creditCardNumber;
            this.cardHolderName = cardHolderName;
            this.expiryDate = expiryDate;
            this.cvv = cvv;
        }

        @Override
        public boolean processPayment(double amount) {
            if (validatePayment()) {
                System.out.println("processing credit card payment" + amount);
                System.out.println("card holder : " + cardHolderName);
                System.out.println("status: payment successful");
                return true;
            } else {
                System.out.println("Status : credit card validation failed ");
                return false;
            }
        }

        @Override
        public boolean validatePayment() {
            if (creditCardNumber.length() == 16 && cvv.length() == 3 && !expiryDate.isEmpty()) {
                return true;
            } else {
                return false;
            }
        }

        @Override
        public String getPaymentDetails() {
            String details = "Payment method: Credit Card\n" +
                    "Card holder: " + cardHolderName + "\n" +
                    "Credit card number: **** **** **** " + creditCardNumber.substring(12);
            System.out.println(details);
            return details;
        }
    }

        class PayPalPayment implements PaymentMethods {
            private String email;
            private String password;

            public PayPalPayment(String email, String password) {
                this.email = email;
                this.password = password;
            }

            @Override
            public boolean processPayment(double amount) {
                if (validatePayment()) {
                    System.out.println("processing Paypal payment" + amount);
                    System.out.println("PayPal account: " + email);
                    System.out.println("payment successful");
                    return true;
                } else {
                    System.out.println("PayPal validation failed!");
                    return false;
                }
            }

            @Override
            public boolean validatePayment() {
                if (email.contains("@") && password.length() > 6) {
                    return true;
                } else {
                    return false;
                }
            }

            @Override
            public String getPaymentDetails() {
                String details = "Payment method used: PayPal\n" +
                        "Email account: " + email;
                System.out.println(details);
                return details;
            }
        }

        class MpesaPayment implements PaymentMethods {
            private String ownersPhoneNumber;
            private String ownersName;
            private String mpesaPin;

            public MpesaPayment(String ownersPhoneNumber, String ownersName, String mpesaPin) {
                this.ownersName = ownersName;
                this.ownersPhoneNumber = ownersPhoneNumber;
                this.mpesaPin = mpesaPin;
            }

            @Override
            public boolean processPayment(double amount) {
                if (validatePayment()) {
                    System.out.println("MpesaPayment " + amount);
                    System.out.println("owners phone number " + ownersPhoneNumber);
                    System.out.println("owners name " + ownersName);
                    System.out.println("input mpesa pin " + mpesaPin);
                    return true;
                } else {
                    System.out.println("Mpesa verification failed! ");
                    return false;
                }
            }

            @Override
            public boolean validatePayment() {
                if (ownersPhoneNumber == null) return false;

                if (ownersPhoneNumber.length() != 10) return false;

                if (!ownersPhoneNumber.startsWith("07") && !ownersPhoneNumber.startsWith("01")) return false;

                if (!ownersPhoneNumber.matches("\\d+")) return false;

                if (mpesaPin.length() != 6) return false;


                return true;
            }

            @Override
            public String getPaymentDetails() {
                String details = "Payment method used: Mpesa\n" +
                        "Phone number: " + ownersPhoneNumber + "\n" +
                        "Mpesa PIN: ******";
                System.out.println(details);
                return details;
            }
        }

        class PaymentProcessor {
            public void processOrder(PaymentMethods paymentMethods, double amount) {
                System.out.println("processing your order");
                paymentMethods.getPaymentDetails();
                paymentMethods.processPayment(amount);
            }
        }

public class PaymentDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentProcessor processor = new PaymentProcessor();
        boolean running = true;

        while (running) {
            System.out.println("\\----payment process-----//");
            System.out.println("select your payment method");
            System.out.println("1: CreditCard ");
            System.out.println("2: Mpesa ");
            System.out.println("3: PayPal ");
            System.out.println("4: exit");
            System.out.println("Enter your choice");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4){
                System.out.println("exiting the payment process: GoodBye!");
                running = false;
                break;
            }

            System.out.println("enter the amount you want to pay");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("enter credit card number (16 digits)");
                    String creditCardNumber = scanner.nextLine();

                    System.out.print("enter card holders name");
                    String cardHolderName = scanner.nextLine();

                    System.out.print("enter credit card expiry date (DD/MM/YYYY) ");
                    String expiryDate = scanner.nextLine();

                    System.out.print("enter credit card CVV (3 digits)");
                    String cvv = scanner.nextLine();

                    PaymentMethods creditCard = new CreditCardPayment(creditCardNumber, cardHolderName, expiryDate, cvv);
                    processor.processOrder(creditCard, amount);
                    break;

                case 2:
                    System.out.print("enter your email address");
                    String email = scanner.nextLine();

                    System.out.print("enter your password (6 digits)");
                    String password = scanner.nextLine();

                    PaymentMethods payPal = new PayPalPayment(email,password);
                    processor.processOrder(payPal, amount);
                    break;

                case 3:
                    System.out.println("enter your phone number: (10 digits)");
                    String phoneNumber = scanner.nextLine();

                    System.out.println("enter your name ");
                    String name = scanner.nextLine();

                    System.out.print("enter your pin: (6 digits)");
                    String pin = scanner.nextLine();

                    PaymentMethods mpesa = new MpesaPayment(phoneNumber,name,pin);
                    break;

                default:
                    System.out.println("invalid choice...skipping");
                    continue;
            }

//            processor.processOrder(paymentMethod, amount);

            System.out.println("do you want to make another payment(YES/NO )");
            String again = scanner.nextLine();

            if (again.equalsIgnoreCase("NO")) {
                System.out.println("thank you for using our system ");
                running = false;
            }

        }
        scanner.close();
    }
}
