//import java.util.Scanner;
//import java.util.regex.Pattern;
//
//class PaymentResults{
//    private final boolean success;
//    private final String transactionId;
//    private final String error;
//
//    public  PaymentResults(boolean success, String transactionId, String error){
//        this.success = success;
//        this.transactionId = transactionId;
//        this.error = error;
//    }
//
//    public boolean isSuccess() {
//        return success;
//    }
//
//    public String getTransactionId() {
//        return transactionId;
//    }
//
//    public String getError() {
//        return error;
//    }
//}
//
//abstract class PaymentDetails{}
//
//class CreditCardDetails extends PaymentDetails{
//    String cardNumber;
//    String cvv;
//    String expiryDate;
//
//    public CreditCardDetails(String cardNumber, String cvv, String expiryDate){
//        this.cardNumber = cardNumber;
//        this.cvv = cvv;
//        this.expiryDate = expiryDate;
//    }
//}
//
//class PayPalDetails extends PaymentDetails{
//    String email;
//
//    public PayPalDetails(String email){
//        this.email = email;
//    }
//}
//
//class MpesaDetails extends PaymentDetails{
//    String phoneNumber;
//
//    public MpesaDetails(String phoneNumber){
//        this.phoneNumber = phoneNumber;
//    }
//}
//
//class CreditCardConfig{
//    int expectedCardNumberLength;
//    int expectedCvvLength;
//    String bankAuthorizationApiUrl;
//    String bankReversalApiUrl;
//    String declinedErrorMessage;
//}
//
//class PayPalConfig {
//    String emailValidationPattern;
//    String paypalApiUrl;
//    String paypalRefundEndpoint;
//    String paymentErrorMessage;
//}
//
//class MpesaConfig {
//    String phoneNumberPattern;
//    int expectedPhoneNumberLength;
//    String darajaApiUrl;
//    String darajaB2cApiUrl;
//    String stkPushErrorMessage;
//}
//
//interface PaymentProcessor {
//    boolean validateDetails(PaymentDetails details);
//    PaymentResults processPayment(double amount, PaymentDetails details);
//    boolean refund(String transactionId, double amount);
//}
//
//class CreditCardProcessor implements PaymentProcessor {
//    private final CreditCardConfig config;
//    public CreditCardProcessor(CreditCardConfig config) {
//        this.config = config;
//    }
//
//    @Override
//    public boolean validateDetails(PaymentDetails details) {
//        if (!(details instanceof  CreditCardDetails)) return  false;
//        CreditCardDetails card = (CreditCardDetails) details;
//
//        boolean validCardLength = card.cardNumber.length() == config.expectedCardNumberLength;
//        boolean validCvvLength = card.cvv.length() == config.expectedCvvLength;
//        boolean validExpiry = isExpiryInFuture(card.expiryDate);
//
//        return validCardLength && validCvvLength && validExpiry;
//    }
//
//    private boolean isExpiryInFuture(String expiryDate) {
//        return true;   // Always return true for demo
//    }
//
//    @Override
//    public PaymentResults processPayment(double amount, PaymentDetails details) {
//        System.out.println("processing credit card payment using: " + config.bankAuthorizationApiUrl);
//
//        String transactionId = "CC " + System.currentTimeMillis();
//        return  new PaymentResults(true,transactionId, null);
//    }
//
//    @Override
//    public boolean refund(String transactionId, double amount) {
//        System.out.println("refunding credit card via: " + config.bankAuthorizationApiUrl);
//        return true;
//    }
//}
//
//class PayPalProcessor implements PaymentProcessor {
//    private  final PayPalConfig config;
//
//    public PayPalProcessor(PayPalConfig config){
//        this.config = config;
//    }
//
//    @Override
//    public boolean validateDetails(PaymentDetails details) {
//        if (!(details instanceof PayPalDetails)) return false;
//        PayPalDetails paypal = (PayPalDetails) details;
//        return Pattern.matches(config.emailValidationPattern, paypal.email);
//    }
//
//    @Override
//    public PaymentResults processPayment(double amount, PaymentDetails details) {
//        System.out.println("processing paypal payment via: " + config.paypalApiUrl);
//
//        String transactionId = "pp " + System.currentTimeMillis();
//        return new PaymentResults(true, transactionId, null);
//    }
//
//    @Override
//    public boolean refund(String transactionId, double amount) {
//        System.out.println("refunding paypal via: " + config.paypalRefundEndpoint);
//        return true;
//    }
//}
//
//class MpesaProcessor implements  PaymentProcessor {
//    private final MpesaConfig config;
//
//    public  MpesaProcessor(MpesaConfig config) {
//        this.config = config;
//    }
//
//    @Override
//    public boolean validateDetails(PaymentDetails details) {
//        if (!(details instanceof  MpesaDetails)) return  false;
//        MpesaDetails mpesa = (MpesaDetails) details;
//
//        boolean matchesPattern = Pattern.matches(config.phoneNumberPattern, mpesa.phoneNumber);
//        boolean correctLength = mpesa.phoneNumber.length() == config.expectedPhoneNumberLength;
//
//        return matchesPattern && correctLength;
//    }
//
//    @Override
//    public PaymentResults processPayment(double amount, PaymentDetails details) {
//        MpesaDetails mpesa = (MpesaDetails) details;
//        System.out.println("triggering M-Pesa STK push to " + mpesa.phoneNumber + "via: " + config.darajaApiUrl);
//
//        String transactionId = "MP " + System.currentTimeMillis();
//        return new PaymentResults(true, transactionId, null);
//    }
//
//    @Override
//    public boolean refund (String transactionId, double amount) {
//        System.out.println("refunding M-Pesa Via: " + config.darajaB2cApiUrl);
//        return true;
//    }
//}
//
//class PaymentService2 {
//    private final PaymentProcessor processor;
//
//    public PaymentService2(PaymentProcessor processor) {
//        this.processor = processor;
//    }
//
//    public PaymentResults executePayment(double amount, PaymentDetails details) {
//        if (!processor.validateDetails(details)) {
//            throw new RuntimeException("Invalid payment details");
//        }
//        PaymentResults results = processor.processPayment(amount, details);
//
//        if (results.isSuccess()) {
//            System.out.println("payment of " + amount + "succeded! transaction id: " + results.getTransactionId());
//            return results;
//        }else {
//            throw new RuntimeException("invalid payment details");
//        }
//    }
//    public boolean issueRefund(String transactionId, double amount) {
//        return processor.refund(transactionId, amount);
//    }
//}
//
//public class PaymentService {
//    public static void main(String[] args) {
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("=== Configure Credit Card Settings ===");
//        CreditCardConfig ccConfig = new CreditCardConfig();
//        System.out.print("Expected card number length: ");
//        ccConfig.expectedCardNumberLength = Integer.parseInt(scanner.nextLine().trim());
//        System.out.print("Expected CVV length: ");
//        ccConfig.expectedCvvLength = Integer.parseInt(scanner.nextLine().trim());
//        System.out.print("Bank authorization API URL: ");
//        ccConfig.bankAuthorizationApiUrl = scanner.nextLine().trim();
//        System.out.print("Bank reversal API URL: ");
//        ccConfig.bankReversalApiUrl = scanner.nextLine().trim();
//        System.out.print("Declined error message: ");
//        ccConfig.declinedErrorMessage = scanner.nextLine().trim();
//
//        System.out.println("\n=== Configure PayPal Settings ===");
//        PayPalConfig paypalConfig = new PayPalConfig();
//        System.out.print("Email validation pattern (regex): ");
//        paypalConfig.emailValidationPattern = scanner.nextLine().trim();
//        System.out.print("PayPal API URL: ");
//        paypalConfig.paypalApiUrl = scanner.nextLine().trim();
//        System.out.print("PayPal refund endpoint: ");
//        paypalConfig.paypalRefundEndpoint = scanner.nextLine().trim();
//        System.out.print("Payment error message: ");
//        paypalConfig.paymentErrorMessage = scanner.nextLine().trim();
//
//        System.out.println("\n=== Configure M-Pesa Settings ===");
//        MpesaConfig mpesaConfig = new MpesaConfig();
//        System.out.print("Phone number pattern (regex): ");
//        mpesaConfig.phoneNumberPattern = scanner.nextLine().trim();
//        System.out.print("Expected phone number length: ");
//        mpesaConfig.expectedPhoneNumberLength = Integer.parseInt(scanner.nextLine().trim());
//        System.out.print("Daraja STK push API URL: ");
//        mpesaConfig.darajaApiUrl = scanner.nextLine().trim();
//        System.out.print("Daraja B2C API URL: ");
//        mpesaConfig.darajaB2cApiUrl = scanner.nextLine().trim();
//        System.out.print("STK push error message: ");
//        mpesaConfig.stkPushErrorMessage = scanner.nextLine().trim();
//
//        // 2. Create Processors
//        CreditCardProcessor ccProcessor = new CreditCardProcessor(ccConfig);
//        PayPalProcessor paypalProcessor = new PayPalProcessor(paypalConfig);
//        MpesaProcessor mpesaProcessor = new MpesaProcessor(mpesaConfig);
//
//        // 3. Create Services using different processors (Polymorphism)
//        PaymentService2 ccService = new PaymentService2(ccProcessor);
//        PaymentService2 paypalService = new PaymentService2(paypalProcessor);
//        PaymentService2 mpesaService = new PaymentService2(mpesaProcessor);
//
//        // 4. Collect Payment Details from user
//        System.out.println("\n=== Enter Credit Card Payment Details ===");
//        System.out.print("Card number: ");
//        String cardNumber = scanner.nextLine().trim();
//        System.out.print("CVV: ");
//        String cvv = scanner.nextLine().trim();
//        System.out.print("Expiry date (MM/yyyy): ");
//        String expiryDate = scanner.nextLine().trim();
//        System.out.print("Amount to charge (Credit Card): ");
//        double ccAmount = Double.parseDouble(scanner.nextLine().trim());
//
//        System.out.println("\n=== Enter PayPal Payment Details ===");
//        System.out.print("PayPal email: ");
//        String email = scanner.nextLine().trim();
//        System.out.print("Amount to charge (PayPal): ");
//        double paypalAmount = Double.parseDouble(scanner.nextLine().trim());
//
//        System.out.println("\n=== Enter M-Pesa Payment Details ===");
//        System.out.print("Phone number (e.g. 254712345678): ");
//        String phoneNumber = scanner.nextLine().trim();
//        System.out.print("Amount to charge (M-Pesa): ");
//        double mpesaAmount = Double.parseDouble(scanner.nextLine().trim());
//
//        CreditCardDetails cardDetails = new CreditCardDetails(cardNumber, cvv, expiryDate);
//        PayPalDetails paypalDetails = new PayPalDetails(email);
//        MpesaDetails mpesaDetails = new MpesaDetails(phoneNumber);
//
//        System.out.println("\n=== Payment System Demo Started ===\n");
//
//        // 5. Execute Payments
//        try {
//            ccService.executePayment(ccAmount, cardDetails);
//            paypalService.executePayment(paypalAmount, paypalDetails);
//            mpesaService.executePayment(mpesaAmount, mpesaDetails);
//        } catch (Exception e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//
//        System.out.println("\n=== All payments completed successfully! ===");
//
//        scanner.close();
//    }
//}