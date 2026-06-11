//import javax.swing.*;
//import javax.swing.border.EmptyBorder;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//
//class BankAccount {
//
//    private double balance;
//    private String accountNumber;
//    private String owner;
//
//    public BankAccount(String owner, String accountNumber, double initialBalance){
//        if (owner == null || owner.trim().isEmpty()) {
//            throw new IllegalArgumentException("owner name cannot be empty");
//        }
//        if (accountNumber == null || accountNumber.trim().isEmpty()) {
//            throw new IllegalArgumentException("Account number cannot be empty");
//        }
//        if (initialBalance < 0) {
//            throw new IllegalArgumentException("initial balance cannot be negative");
//        }
//
//        this.owner = owner.trim();
//        this.accountNumber = accountNumber.trim();
//        this.balance = initialBalance;
//    }
//
//    public double getBalance() {
//
//        return balance;
//    }
//
//    public String getAccountNumber() {
//
//        return accountNumber;
//    }
//
//    public String getOwner() {
//        return owner;
//    }
//
//    public void deposit(double amount) {
//        if (amount <= 0) {
//            throw new IllegalArgumentException("deposit amount must be positive");
//        }
//        balance += amount;
//    }
//
//    public void withdraw (double amount) {
//        if (amount <= 0) {
//            throw new IllegalArgumentException("withdrwal amount must be positive");
//        }
//        if (amount > balance) {
//            throw new IllegalArgumentException("insufficient funds - cannot overdraw");
//        }
//        balance -= amount;
//    }
//
//    @Override
//    public String toString() {
//        return  String.format("Account | Owner | Balance", accountNumber, owner,balance);
//    }
//}
//
//
//
//public class BankAccountSystem extends JFrame {
//
//    private BankAccount account; // Will be created after user inputs details
//
//    // GUI Components
//    private JTextField ownerField, accountNumberField, amountField;
//    private JLabel balanceLabel, statusLabel;
//    private JButton createBtn, depositBtn, withdrawBtn, refreshBtn;
//
//    public BankAccountSystem() {
//        // Set modern look & feel (FlatLaf recommended - see note below)
//        try {
//            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
//        } catch (Exception ignored) {}
//
//        setTitle("Secure Bank Account System");
//        setSize(520, 420);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//        setResizable(false);
//
//        // Main panel with padding and nice background
//        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
//        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
//        mainPanel.setBackground(new Color(240, 248, 255)); // Light blueish background
//
//        // ====================== HEADER ======================
//        JLabel header = new JLabel("SECURE BANK ACCOUNT", SwingConstants.CENTER);
//        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
//        header.setForeground(new Color(0, 51, 102)); // Deep blue
//        mainPanel.add(header, BorderLayout.NORTH);
//
//        // ====================== INPUT PANEL ======================
//        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 12));
//        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
//        inputPanel.setBackground(new Color(240, 248, 255));
//
//        inputPanel.add(new JLabel("Owner Name:"));
//        ownerField = new JTextField();
//        inputPanel.add(ownerField);
//
//        inputPanel.add(new JLabel("Account Number:"));
//        accountNumberField = new JTextField();
//        inputPanel.add(accountNumberField);
//
//        inputPanel.add(new JLabel("Initial Deposit ($):"));
//        JTextField initialField = new JTextField();
//        inputPanel.add(initialField);
//
//        inputPanel.add(new JLabel("Amount ($):"));
//        amountField = new JTextField();
//        inputPanel.add(amountField);
//
//        mainPanel.add(inputPanel, BorderLayout.CENTER);
//
//        // ====================== BUTTONS ======================
//        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
//        buttonPanel.setBackground(new Color(240, 248, 255));
//
//        createBtn = new JButton("Create Account");
//        createBtn.setBackground(new Color(0, 102, 204));
//        createBtn.setForeground(Color.WHITE);
//        createBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
//
//        depositBtn = new JButton("Deposit");
//        depositBtn.setBackground(new Color(0, 153, 76));
//        depositBtn.setForeground(Color.WHITE);
//        depositBtn.setEnabled(false);
//
//        withdrawBtn = new JButton("Withdraw");
//        withdrawBtn.setBackground(new Color(204, 51, 51));
//        withdrawBtn.setForeground(Color.WHITE);
//        withdrawBtn.setEnabled(false);
//
//        refreshBtn = new JButton("Refresh Balance");
//        refreshBtn.setBackground(new Color(51, 102, 153));
//        refreshBtn.setForeground(Color.WHITE);
//        refreshBtn.setEnabled(false);
//
//        buttonPanel.add(createBtn);
//        buttonPanel.add(depositBtn);
//        buttonPanel.add(withdrawBtn);
//        buttonPanel.add(refreshBtn);
//
//        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
//
//        // ====================== STATUS & BALANCE AREA ======================
//        JPanel statusPanel = new JPanel(new BorderLayout());
//        statusPanel.setBackground(new Color(240, 248, 255));
//
//        balanceLabel = new JLabel("Balance: $0.00", SwingConstants.CENTER);
//        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
//        balanceLabel.setForeground(new Color(0, 102, 0));
//
//        statusLabel = new JLabel(" ", SwingConstants.CENTER);
//        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
//
//        statusPanel.add(balanceLabel, BorderLayout.NORTH);
//        statusPanel.add(statusLabel, BorderLayout.CENTER);
//
//        mainPanel.add(statusPanel, BorderLayout.EAST); // Small area for balance
//
//        add(mainPanel);
//
//        // ====================== EVENT LISTENERS ======================
//
//        // Create Account
//        createBtn.addActionListener((ActionEvent e) -> {
//            try {
//                String owner = ownerField.getText().trim();
//                String accNo = accountNumberField.getText().trim();
//                double initial = Double.parseDouble(initialField.getText().trim());
//
//                account = new BankAccount(owner, accNo, initial);  // Note: field is final, so we use a temp or make it non-final
//
//                // Wait, correction: since account is final, we'll declare it without initializer
//                // (I'll fix in the complete code below)
//
//                updateBalanceDisplay();
//                statusLabel.setText("✓ Account created successfully!");
//                statusLabel.setForeground(new Color(0, 153, 76));
//
//                // Enable transaction buttons
//                depositBtn.setEnabled(true);
//                withdrawBtn.setEnabled(true);
//                refreshBtn.setEnabled(true);
//
//                // Disable create button after success
//                createBtn.setEnabled(false);
//
//            } catch (Exception ex) {
//                statusLabel.setText("✘ Error: " + ex.getMessage());
//                statusLabel.setForeground(Color.RED);
//            }
//        });
//
//        // Deposit
//        depositBtn.addActionListener(e -> performTransaction("deposit"));
//
//        // Withdraw
//        withdrawBtn.addActionListener(e -> performTransaction("withdraw"));
//
//        // Refresh
//        refreshBtn.addActionListener(e -> {
//            if (account != null) {
//                updateBalanceDisplay();
//                statusLabel.setText("Balance refreshed");
//            }
//        });
//    }
//
//    private void performTransaction(String type) {
//        if (account == null) return;
//
//        try {
//            double amount = Double.parseDouble(amountField.getText().trim());
//            if (type.equals("deposit")) {
//                account.deposit(amount);
//                statusLabel.setText("✓ Deposit successful!");
//                statusLabel.setForeground(new Color(0, 153, 76));
//            } else {
//                account.withdraw(amount);
//                statusLabel.setText("✓ Withdrawal successful!");
//                statusLabel.setForeground(new Color(0, 153, 76));
//            }
//            updateBalanceDisplay();
//            amountField.setText("");
//        } catch (Exception ex) {
//            statusLabel.setText("✘ " + ex.getMessage());
//            statusLabel.setForeground(Color.RED);
//        }
//    }
//
//    private void updateBalanceDisplay() {
//        if (account != null) {
//            balanceLabel.setText(String.format("Balance: $%.2f", account.getBalance()));
//        }
//    }
//
//    // ====================== MAIN METHOD ======================
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            new BankAccountSystem().setVisible(true);
//        });
//    }
//}