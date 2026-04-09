import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// ===================== MODEL CLASSES =====================

class Transaction {
    private final String type;
    private final int amount;
    private final int balanceAfter;
    private final String timestamp;

    public Transaction(String type, int amount, int balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public String getType() { return type; }
    public int getAmount() { return amount; }
    public int getBalanceAfter() { return balanceAfter; }
    public String getTimestamp() { return timestamp; }
}

class Account {
    private final String accountNumber;
    private final String holderName;
    private int pin;
    private int balance;
    private final List<Transaction> transactions;

    public Account(String accountNumber, String holderName, int pin, int initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
    }

    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public boolean deposit(int amount) {
        if (amount <= 0) return false;
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
        return true;
    }

    public boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, balance));
        return true;
    }

    public boolean changePin(int oldPin, int newPin) {
        if (!validatePin(oldPin)) return false;
        if (String.valueOf(newPin).length() != 4) return false;
        this.pin = newPin;
        return true;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public int getBalance() { return balance; }
    public List<Transaction> getTransactions() { return transactions; }
}

// ===================== SERVICE CLASS =====================

class BankService {
    private final List<Account> accounts = new ArrayList<>();

    public BankService() {
        // Pre-loaded demo accounts
        accounts.add(new Account("ACC001", "Yashdeep Rathore", 1234, 50000));
        accounts.add(new Account("ACC002", "Aryan Nautiyal", 5678, 30000));
    }

    public Account login(String accountNumber, int pin) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(accountNumber)
                    && acc.validatePin(pin)) {
                return acc;
            }
        }
        return null;
    }

    public boolean accountExists(String accountNumber) {
        return accounts.stream()
                .anyMatch(a -> a.getAccountNumber().equalsIgnoreCase(accountNumber));
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }
}

// ===================== UI HELPERS =====================

class UIHelper {
    static final Color PRIMARY   = new Color(25, 118, 210);
    static final Color SUCCESS   = new Color(46, 125, 50);
    static final Color DANGER    = new Color(198, 40, 40);
    static final Color BG        = new Color(245, 247, 250);
    static final Color CARD_BG   = Color.WHITE;
    static final Font  TITLE     = new Font("Segoe UI", Font.BOLD, 20);
    static final Font  LABEL     = new Font("Segoe UI", Font.PLAIN, 14);
    static final Font  BUTTON    = new Font("Segoe UI", Font.BOLD, 13);

    static JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(BUTTON);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 38));
        return btn;
    }

    static JTextField createField() {
        JTextField field = new JTextField();
        field.setFont(LABEL);
        field.setPreferredSize(new Dimension(220, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return field;
    }

    static JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(LABEL);
        field.setPreferredSize(new Dimension(220, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return field;
    }

    static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL);
        return label;
    }

    static void showError(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    static void showSuccess(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}

// ===================== MAIN APPLICATION =====================

public class BankApp {

    private static final BankService bankService = new BankService();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankApp::showLoginScreen);
    }

    // ---- LOGIN SCREEN ----
    static void showLoginScreen() {
        JFrame frame = new JFrame("Banking Application - Login");
        frame.setSize(420, 380);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(UIHelper.BG);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UIHelper.CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)));

        JLabel title = new JLabel("🏦 Secure Login");
        title.setFont(UIHelper.TITLE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel accLabel = UIHelper.createLabel("Account Number");
        JTextField accField = UIHelper.createField();

        JLabel pinLabel = UIHelper.createLabel("PIN");
        JPasswordField pinField = UIHelper.createPasswordField();

        JLabel msgLabel = new JLabel(" ");
        msgLabel.setFont(UIHelper.LABEL);
        msgLabel.setForeground(UIHelper.DANGER);
        msgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton loginBtn = UIHelper.createButton("Login", UIHelper.PRIMARY);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton registerBtn = UIHelper.createButton("Create New Account", UIHelper.SUCCESS);
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginBtn.addActionListener(e -> {
            String accNum = accField.getText().trim();
            String pinStr = new String(pinField.getPassword()).trim();

            if (accNum.isEmpty() || pinStr.isEmpty()) {
                msgLabel.setText("Please fill all fields");
                return;
            }

            try {
                int pin = Integer.parseInt(pinStr);
                Account account = bankService.login(accNum, pin);
                if (account != null) {
                    frame.dispose();
                    showDashboard(account);
                } else {
                    msgLabel.setText("Invalid account number or PIN");
                    pinField.setText("");
                }
            } catch (NumberFormatException ex) {
                msgLabel.setText("PIN must be a number");
            }
        });

        registerBtn.addActionListener(e -> {
            frame.dispose();
            showRegisterScreen();
        });

        card.add(title);
        card.add(Box.createVerticalStrut(25));
        card.add(accLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(accField);
        card.add(Box.createVerticalStrut(15));
        card.add(pinLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(pinField);
        card.add(Box.createVerticalStrut(15));
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(registerBtn);
        card.add(Box.createVerticalStrut(10));
        card.add(msgLabel);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UIHelper.BG);
        wrapper.add(card);

        frame.add(wrapper);
        frame.setVisible(true);
    }

    // ---- REGISTER SCREEN ----
    static void showRegisterScreen() {
        JFrame frame = new JFrame("Create New Account");
        frame.setSize(420, 420);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UIHelper.CARD_BG);
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Create Account");
        title.setFont(UIHelper.TITLE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField nameField = UIHelper.createField();
        JTextField accField = UIHelper.createField();
        JPasswordField pinField = UIHelper.createPasswordField();
        JTextField balanceField = UIHelper.createField();

        JButton createBtn = UIHelper.createButton("Create Account", UIHelper.SUCCESS);
        createBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton backBtn = UIHelper.createButton("Back to Login", UIHelper.DANGER);
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        createBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String accNum = accField.getText().trim();
            String pinStr = new String(pinField.getPassword()).trim();
            String balStr = balanceField.getText().trim();

            if (name.isEmpty() || accNum.isEmpty() || pinStr.isEmpty() || balStr.isEmpty()) {
                UIHelper.showError("All fields are required");
                return;
            }

            if (bankService.accountExists(accNum)) {
                UIHelper.showError("Account number already exists");
                return;
            }

            try {
                int pin = Integer.parseInt(pinStr);
                int balance = Integer.parseInt(balStr);

                if (String.valueOf(pin).length() != 4) {
                    UIHelper.showError("PIN must be exactly 4 digits");
                    return;
                }
                if (balance < 0) {
                    UIHelper.showError("Initial balance cannot be negative");
                    return;
                }

                Account newAccount = new Account(accNum, name, pin, balance);
                bankService.addAccount(newAccount);
                UIHelper.showSuccess("Account created successfully!\nAccount: " + accNum);
                frame.dispose();
                showLoginScreen();

            } catch (NumberFormatException ex) {
                UIHelper.showError("PIN and Balance must be valid numbers");
            }
        });

        backBtn.addActionListener(e -> {
            frame.dispose();
            showLoginScreen();
        });

        card.add(title);
        card.add(Box.createVerticalStrut(20));
        card.add(UIHelper.createLabel("Full Name"));
        card.add(Box.createVerticalStrut(5)); card.add(nameField);
        card.add(Box.createVerticalStrut(12));
        card.add(UIHelper.createLabel("Account Number"));
        card.add(Box.createVerticalStrut(5)); card.add(accField);
        card.add(Box.createVerticalStrut(12));
        card.add(UIHelper.createLabel("4-Digit PIN"));
        card.add(Box.createVerticalStrut(5)); card.add(pinField);
        card.add(Box.createVerticalStrut(12));
        card.add(UIHelper.createLabel("Initial Balance (₹)"));
        card.add(Box.createVerticalStrut(5)); card.add(balanceField);
        card.add(Box.createVerticalStrut(20));
        card.add(createBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(backBtn);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UIHelper.BG);
        wrapper.add(card);
        frame.add(wrapper);
        frame.setVisible(true);
    }

    // ---- DASHBOARD ----
    static void showDashboard(Account account) {
        JFrame frame = new JFrame("Dashboard - " + account.getHolderName());
        frame.setSize(480, 480);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(UIHelper.BG);
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UIHelper.PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel nameLabel = new JLabel("👤 " + account.getHolderName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        nameLabel.setForeground(Color.WHITE);

        JLabel accLabel = new JLabel("Acc: " + account.getAccountNumber());
        accLabel.setFont(UIHelper.LABEL);
        accLabel.setForeground(new Color(200, 230, 255));

        JLabel balanceLabel = new JLabel("₹" + account.getBalance());
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        JPanel headerLeft = new JPanel(new GridLayout(2, 1));
        headerLeft.setOpaque(false);
        headerLeft.add(nameLabel);
        headerLeft.add(accLabel);

        header.add(headerLeft, BorderLayout.WEST);
        header.add(balanceLabel, BorderLayout.EAST);

        // Buttons grid
        JPanel btnPanel = new JPanel(new GridLayout(3, 2, 12, 12));
        btnPanel.setBackground(UIHelper.BG);

        JButton depositBtn    = UIHelper.createButton("💰 Deposit", UIHelper.SUCCESS);
        JButton withdrawBtn   = UIHelper.createButton("💸 Withdraw", UIHelper.DANGER);
        JButton historyBtn    = UIHelper.createButton("📋 Transactions", UIHelper.PRIMARY);
        JButton changePinBtn  = UIHelper.createButton("🔐 Change PIN", new Color(123, 31, 162));
        JButton refreshBtn    = UIHelper.createButton("🔄 Refresh Balance", new Color(0, 131, 143));
        JButton logoutBtn     = UIHelper.createButton("🚪 Logout", new Color(97, 97, 97));

        depositBtn.addActionListener(e -> {
            performTransaction(account, "deposit");
            balanceLabel.setText("₹" + account.getBalance());
        });

        withdrawBtn.addActionListener(e -> {
            performTransaction(account, "withdraw");
            balanceLabel.setText("₹" + account.getBalance());
        });

        historyBtn.addActionListener(e -> showTransactionHistory(account));

        changePinBtn.addActionListener(e -> changePin(account));

        refreshBtn.addActionListener(e -> {
            balanceLabel.setText("₹" + account.getBalance());
            UIHelper.showSuccess("Balance refreshed: ₹" + account.getBalance());
        });

        logoutBtn.addActionListener(e -> {
            frame.dispose();
            showLoginScreen();
        });

        btnPanel.add(depositBtn);
        btnPanel.add(withdrawBtn);
        btnPanel.add(historyBtn);
        btnPanel.add(changePinBtn);
        btnPanel.add(refreshBtn);
        btnPanel.add(logoutBtn);

        main.add(header, BorderLayout.NORTH);
        main.add(btnPanel, BorderLayout.CENTER);

        frame.add(main);
        frame.setVisible(true);
    }

    // ---- TRANSACTION (DEPOSIT / WITHDRAW) ----
    static void performTransaction(Account account, String type) {
        String label = type.equals("deposit") ? "Deposit" : "Withdraw";
        String input = JOptionPane.showInputDialog(null,
                "Enter amount to " + label + " (₹):",
                label, JOptionPane.PLAIN_MESSAGE);

        if (input == null || input.trim().isEmpty()) return;

        try {
            int amount = Integer.parseInt(input.trim());
            boolean success = type.equals("deposit")
                    ? account.deposit(amount)
                    : account.withdraw(amount);

            if (success) {
                UIHelper.showSuccess(label + " of ₹" + amount + " successful!\nNew Balance: ₹" + account.getBalance());
            } else {
                UIHelper.showError(type.equals("withdraw")
                        ? "Insufficient balance or invalid amount"
                        : "Invalid amount. Must be greater than 0");
            }
        } catch (NumberFormatException e) {
            UIHelper.showError("Please enter a valid number");
        }
    }

    // ---- TRANSACTION HISTORY ----
    static void showTransactionHistory(Account account) {
        JFrame frame = new JFrame("Transaction History - " + account.getHolderName());
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);

        String[] columns = {"#", "Type", "Amount (₹)", "Balance After (₹)", "Date & Time"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        List<Transaction> transactions = account.getTransactions();
        if (transactions.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No transactions yet.", "History", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            model.addRow(new Object[]{
                    i + 1,
                    t.getType(),
                    "₹" + t.getAmount(),
                    "₹" + t.getBalanceAfter(),
                    t.getTimestamp()
            });
        }

        JTable table = new JTable(model);
        table.setFont(UIHelper.LABEL);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(UIHelper.PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);
        frame.setVisible(true);
    }

    // ---- CHANGE PIN ----
    static void changePin(Account account) {
        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        JPasswordField oldPin = UIHelper.createPasswordField();
        JPasswordField newPin = UIHelper.createPasswordField();
        JPasswordField confirmPin = UIHelper.createPasswordField();

        panel.add(new JLabel("Current PIN:")); panel.add(oldPin);
        panel.add(new JLabel("New PIN (4 digits):")); panel.add(newPin);
        panel.add(new JLabel("Confirm New PIN:")); panel.add(confirmPin);

        int result = JOptionPane.showConfirmDialog(null, panel,
                "Change PIN", JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) return;

        String newPinStr = new String(newPin.getPassword());
        String confirmPinStr = new String(confirmPin.getPassword());

        if (!newPinStr.equals(confirmPinStr)) {
            UIHelper.showError("New PINs do not match");
            return;
        }

        try {
            int oldPinInt = Integer.parseInt(new String(oldPin.getPassword()));
            int newPinInt = Integer.parseInt(newPinStr);

            if (account.changePin(oldPinInt, newPinInt)) {
                UIHelper.showSuccess("PIN changed successfully!");
            } else {
                UIHelper.showError("Incorrect current PIN or new PIN must be 4 digits");
            }
        } catch (NumberFormatException e) {
            UIHelper.showError("PINs must be numeric");
        }
    }
}
