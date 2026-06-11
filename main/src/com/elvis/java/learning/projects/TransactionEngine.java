package com.elvis.java.learning.projects;

import java.util.*;

class User{
    String id;
    String pin;

    public User(String id,String pin){
        this.id=id;
        this.pin=pin;
    }
}
public class TransactionEngine {
    private Map<String, Long> globalState = new HashMap<>();
    private final Stack<Map<String, Long>> transactionStack = new Stack<>();
    private final Map<String, User> users = new HashMap<>();

    private final List<String> auditLog = new ArrayList<>();//new audit log

    //log helper method
    private void log(String message) {
        auditLog.add(new Date() + ":" + message);
    }

    //account generation using random numbers
    private String generateAccountId() {
        Random random = new Random();
        int number = 10000000 + random.nextInt(90000000);
        return String.valueOf(number);
    }


    //pin generation using random numbers
    private String generatePin() {
        Random random = new Random();
        int number = 1000 + random.nextInt(9000);
        return String.valueOf(number);
    }

    //creating a method for the account
    public void createAccount(String name, long initialDeposit) {
        String id = generateAccountId();
        String pin = generatePin();
        users.put(name, new User(id, pin));
        deposit(name, initialDeposit);

        System.out.println("\nAccount generation successful");
        System.out.println("User: " + name);
        System.out.println("AccountId: " + id);
        System.out.println("pin: " + pin);

        log("Account created for " + name);
    }

    //creating the login method
    public boolean login(String name, String pin) {
        User user = users.get(name);
        if (user == null) {
            return false;
        }
        return user.pin.equals(pin);
    }

//    private void validateCredentials(String id,String pin){
//        if(!id.matches("\\d{8}")){
//            throw new IllegalArgumentException("error! id should be exactly 8 digits");
//        }
//        if(!pin.matches("\\d{4}")){
//            throw new IllegalArgumentException("error! pin should be exactly 4 digits ");
//        }
//    }


    public void begin() {
        Map<String, Long> currentState = transactionStack.isEmpty()
                ? new HashMap<>(globalState) //if empty create a copy of the globalState
                : new HashMap<>(transactionStack.peek());// if not empty look at the top of the stack and copy that instead
        transactionStack.push(currentState);//pushes currentState to the transactionStack
    }

    public void commit() { // commit state of the transaction
        if (transactionStack.isEmpty()) throw new IllegalStateException("no active transaction");
        Map<String, Long> commitedState = transactionStack.pop();
        if (transactionStack.isEmpty()) {
            globalState = commitedState;
        } else {
            transactionStack.set(transactionStack.size() - 1, commitedState);// this does the merging
        }
        log("transaction commited ");
    }

    public void rollback() {
        if (transactionStack.isEmpty()) throw new RuntimeException("no active transaction");
        transactionStack.pop();
        log("transaction rolled back");
    }

    private Map<String, Long> workingState() {
        return transactionStack.isEmpty() ? globalState : transactionStack.peek();
    }
//    public boolean authenticate(String name,String pin){
//        User user=users.get(name);
//        return user!=null && user.pin.equals(pin);
//    }

    //deposit log
    public void deposit(String account, Long amount) {
        workingState().merge(String.valueOf(account), amount, Long::sum);
        log("Deposit " + amount + "to " + account);
    }


    //withdrawal log
    public void withdraw(String account, Long amount) {
        Map<String, Long> State = workingState();
        if (State.getOrDefault(account, 0L) < amount) {
            throw new RuntimeException("insufficient funds");
        }
        State.put(account, State.get(account) - amount);
        log("Withdraw " + amount + "to " + account);
    }

    //atomic transfers
    public void transfer(String from, String to, Long amount) {
        withdraw(from, amount);
        deposit(to, amount);
        log("Transfer " + amount + "from" + from + "to " + to);
    }


    public long getBalance(String account) {
        return workingState().getOrDefault(account, 0L);
    }

    //balance check
    public void checkBalance(String account) {
        long balance = getBalance(account);
        System.out.println("Balance for " + account + ": " + balance);
        log("balance checked for " + account);
    }

    public void showAuditLog() {
        System.out.println("\n audit log");
        for (String entry : auditLog) {
            System.out.println(entry);
        }
    }


    //main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TransactionEngine engine = new TransactionEngine();

        boolean running = true;
        String currentUser = null;

        while (running) {
            System.out.println("\n BANK MENU ");
            System.out.println("1. create account");
            System.out.println("2. login");
            System.out.println("3. deposit");
            System.out.println("4. withdrawal");
            System.out.println("5. transfer");
            System.out.println("6. check balance");
            System.out.println("7. show audit log");
            System.out.println("8. exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("enter username");
                    String name = scanner.nextLine();

                    System.out.println("initial deposit");
                    long deposit = scanner.nextLong();

                    engine.createAccount(name, deposit);
                    break;

                case 2:
                    System.out.println("Enter username");
                    String loginName = scanner.nextLine();

                    System.out.println("enter pin");
                    String pin = scanner.nextLine();
                    if (engine.login(loginName, pin)) {
                        currentUser = loginName;
                        System.out.println("log in successful");
                    } else {
                        System.out.println("login failed");
                    }
                    break;
                case 3:
                    if (currentUser == null) {
                        System.out.println("first login");
                        break;
                    }
                    System.out.println("amount");
                    long dep = scanner.nextLong();
                    engine.deposit(currentUser,dep);
                    break;
                case 4:
                    if (currentUser == null) {
                        System.out.println("first login");
                        break;
                    }
                    System.out.println("amount");
                    long with = scanner.nextLong();
                    engine.withdraw(currentUser, with);
                    break;
                case 5:
                    if (currentUser == null) {
                        System.out.println("first login");
                        break;
                    }
                    System.out.println("transfer to:");
                    String receiver = scanner.next();
                    System.out.println("amount");
                    long amt = scanner.nextLong();
                    engine.begin();

                    try {
                        engine.transfer(currentUser, receiver, amt);
                        engine.commit();
                        System.out.println("transfer successful");
                    } catch (Exception e) {
                        engine.rollback();
                        System.out.println("transfer failed: " + e.getMessage());
                    }
                    break;
                case 6:
                    if (currentUser == null) {
                        System.out.println("login first");
                        break;
                    }
                    engine.checkBalance(currentUser);
                    break;
                case 7:
                    engine.showAuditLog();
                    break;
                case 8:
                    System.out.println("program exited.");
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
}


//        System.out.println("Enter name for account 1: ");
//        String user1 = scanner.nextLine();
//
//        System.out.println("set id number for:"+ user1);
//        String id1= scanner.nextLine();
//
//        System.out.println("set pin number for: "+ user1);
//        String pin1=scanner.nextLine();
//
//        engine.validateCredentials(id1,pin1);//enforcing the rule
//        engine.users.put(user1, new User(id1,pin1));
//
//        System.out.println("new deposit for account 1: " + user1);
//        engine.deposit(user1, scanner.nextLong());
//        scanner.nextLine();
//
//        System.out.println("Enter name for account 2: ");
//        String user2 = scanner.next();
//
//        System.out.println("set id number for: "+ user2);
//        String id2= scanner.next();
//
//        System.out.println("set pin for: "+ user2);
//        String pin2= scanner.next();
//
//        engine.validateCredentials(id2,pin2);
//        engine.users.put(user2, new User(id2,pin2));
//
//        System.out.println("new deposit for account 2: " + user2);
//        engine.deposit(user2, scanner.nextLong());
//        scanner.nextLine();
//
//
//        System.out.println("transaction transfer");
//        System.out.println("transfer from " + user1 + "to: " + user2);
//        System.out.println("enter amount");
//        long transferAmount = scanner.nextLong();
//        scanner.nextLine();
//
//        engine.begin();
//        try {
//            engine.transfer(user1, user2, transferAmount);
//            System.out.println("transfer executed");
//
//            System.out.println("commit transaction (true/false):");
//            if (scanner.nextBoolean()) {
//                engine.commit();
//                System.out.println("transaction commited.");
//            } else {
//                engine.rollback();
//            }
//        } catch (Exception e) {
//            System.out.println("failed transaction: " + e.getMessage());
//            engine.rollback();
//        }
//        System.out.println("final balance: " + user1 + engine.getBalance(user1) + user2 + ": " + engine.getBalance(user2));
//        scanner.close();
//    }
//}
