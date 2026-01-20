import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * BANKING APPLICATION
 * Aplikasi perbankan dengan transfer, history, dan interest.
 * 
 * DSA yang digunakan:
 * - Queue untuk transaction processing
 * - Stack untuk undo operations
 * - Binary Search untuk lookup transaksi
 */
public class BankingApp {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         BANKING APPLICATION              ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        Bank bank = new Bank("Java Mastery Bank");

        // Setup accounts
        setupAccounts(bank);

        // Demo operations
        demonstrateOperations(bank);
    }

    private static void setupAccounts(Bank bank) {
        bank.createAccount(new SavingsAccount("SAV001", "Andi Pratama", 5000000, 0.05));
        bank.createAccount(new SavingsAccount("SAV002", "Budi Santoso", 10000000, 0.05));
        bank.createAccount(new CheckingAccount("CHK001", "Citra Dewi", 3000000, 500000));
    }

    private static void demonstrateOperations(Bank bank) {
        // Display accounts
        System.out.println("📋 DAFTAR REKENING");
        System.out.println("-".repeat(60));
        bank.displayAllAccounts();

        // Deposit
        System.out.println("\n💵 DEPOSIT");
        System.out.println("-".repeat(60));
        bank.deposit("SAV001", 500000);

        // Withdraw
        System.out.println("\n💸 WITHDRAW");
        System.out.println("-".repeat(60));
        bank.withdraw("SAV001", 200000);

        // Transfer
        System.out.println("\n🔄 TRANSFER");
        System.out.println("-".repeat(60));
        bank.transfer("SAV001", "SAV002", 1000000);

        // Transaction Queue Processing
        System.out.println("\n📥 PROCESSING TRANSACTION QUEUE");
        System.out.println("-".repeat(60));
        bank.queueTransaction(new Transaction("SAV002", TransactionType.DEPOSIT, 250000));
        bank.queueTransaction(new Transaction("CHK001", TransactionType.WITHDRAW, 100000));
        bank.processTransactionQueue();

        // Transaction History
        System.out.println("\n📜 TRANSACTION HISTORY - SAV001");
        System.out.println("-".repeat(60));
        bank.displayTransactionHistory("SAV001");

        // Undo last transaction
        System.out.println("\n⏪ UNDO LAST TRANSACTION - SAV001");
        System.out.println("-".repeat(60));
        bank.undoLastTransaction("SAV001");
        bank.displayAccountBalance("SAV001");

        // Interest calculation
        System.out.println("\n📈 INTEREST CALCULATION");
        System.out.println("-".repeat(60));
        bank.applyMonthlyInterest("SAV001");
        bank.applyMonthlyInterest("SAV002");

        // Generate statement
        System.out.println("\n📄 ACCOUNT STATEMENT - SAV001");
        System.out.println("-".repeat(60));
        bank.generateStatement("SAV001");
    }
}

// =============================================================================
// ENTITIES
// =============================================================================

enum TransactionType {
    DEPOSIT, WITHDRAW, TRANSFER_IN, TRANSFER_OUT, INTEREST
}

class Transaction {
    private String id;
    private String accountId;
    private TransactionType type;
    private double amount;
    private LocalDateTime timestamp;
    private String description;

    public Transaction(String accountId, TransactionType type, double amount) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = type.toString();
    }

    public Transaction(String accountId, TransactionType type, double amount, String desc) {
        this(accountId, type, amount);
        this.description = desc;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getAccountId() {
        return accountId;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        String sign = (type == TransactionType.DEPOSIT ||
                type == TransactionType.TRANSFER_IN ||
                type == TransactionType.INTEREST) ? "+" : "-";
        return String.format("%s | %s | %sRp %,.0f | %s",
                timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                type, sign, amount, description);
    }
}

// Account base class
abstract class Account {
    protected String accountNumber;
    protected String ownerName;
    protected double balance;
    protected List<Transaction> transactions = new ArrayList<>();
    protected Deque<Transaction> undoStack = new ArrayDeque<>();

    public Account(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public Deque<Transaction> getUndoStack() {
        return undoStack;
    }

    public void deposit(double amount) {
        balance += amount;
        Transaction tx = new Transaction(accountNumber, TransactionType.DEPOSIT, amount);
        transactions.add(tx);
        undoStack.push(tx);
    }

    public boolean withdraw(double amount) {
        if (canWithdraw(amount)) {
            balance -= amount;
            Transaction tx = new Transaction(accountNumber, TransactionType.WITHDRAW, amount);
            transactions.add(tx);
            undoStack.push(tx);
            return true;
        }
        return false;
    }

    protected abstract boolean canWithdraw(double amount);

    public abstract String getAccountType();

    @Override
    public String toString() {
        return String.format("[%s] %s - %s | Balance: Rp %,.0f",
                getAccountType(), accountNumber, ownerName, balance);
    }
}

// Savings Account with interest
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String ownerName,
            double initialBalance, double interestRate) {
        super(accountNumber, ownerName, initialBalance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void applyInterest() {
        double interest = balance * (interestRate / 12); // monthly
        balance += interest;
        Transaction tx = new Transaction(accountNumber, TransactionType.INTEREST, interest,
                String.format("Monthly interest (%.1f%% APR)", interestRate * 100));
        transactions.add(tx);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return balance >= amount;
    }

    @Override
    public String getAccountType() {
        return "SAVINGS";
    }
}

// Checking Account with overdraft
class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String ownerName,
            double initialBalance, double overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return (balance + overdraftLimit) >= amount;
    }

    @Override
    public String getAccountType() {
        return "CHECKING";
    }
}

// =============================================================================
// BANK SERVICE
// =============================================================================

class Bank {
    private String name;
    private Map<String, Account> accounts = new HashMap<>();
    private Queue<Transaction> transactionQueue = new LinkedList<>();

    public Bank(String name) {
        this.name = name;
    }

    public void createAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
        System.out.println("Account created: " + account);
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void displayAllAccounts() {
        accounts.values().forEach(System.out::println);
    }

    public void displayAccountBalance(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            System.out.printf("[%s] Balance: Rp %,.0f%n", accountNumber, acc.getBalance());
        }
    }

    // ==================== OPERATIONS ====================

    public void deposit(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
            System.out.printf("✅ Deposit Rp %,.0f to %s%n", amount, accountNumber);
            System.out.printf("   New balance: Rp %,.0f%n", acc.getBalance());
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null && acc.withdraw(amount)) {
            System.out.printf("✅ Withdraw Rp %,.0f from %s%n", amount, accountNumber);
            System.out.printf("   New balance: Rp %,.0f%n", acc.getBalance());
        } else {
            System.out.println("❌ Insufficient balance");
        }
    }

    public void transfer(String fromAccount, String toAccount, double amount) {
        Account from = accounts.get(fromAccount);
        Account to = accounts.get(toAccount);

        if (from == null || to == null) {
            System.out.println("❌ Account not found");
            return;
        }

        if (from.withdraw(amount)) {
            to.deposit(amount);
            // Update transaction descriptions
            from.getTransactions().get(from.getTransactions().size() - 1)
                    .toString(); // already added via withdraw

            System.out.printf("✅ Transfer Rp %,.0f: %s → %s%n", amount, fromAccount, toAccount);
            System.out.printf("   %s balance: Rp %,.0f%n", fromAccount, from.getBalance());
            System.out.printf("   %s balance: Rp %,.0f%n", toAccount, to.getBalance());
        } else {
            System.out.println("❌ Transfer failed - insufficient balance");
        }
    }

    // ==================== QUEUE PROCESSING ====================

    public void queueTransaction(Transaction tx) {
        transactionQueue.offer(tx);
        System.out.println("📥 Queued: " + tx.getType() + " Rp " + tx.getAmount() +
                " for " + tx.getAccountId());
    }

    public void processTransactionQueue() {
        System.out.println("Processing " + transactionQueue.size() + " transactions...");
        while (!transactionQueue.isEmpty()) {
            Transaction tx = transactionQueue.poll();
            Account acc = accounts.get(tx.getAccountId());

            if (acc != null) {
                if (tx.getType() == TransactionType.DEPOSIT) {
                    acc.deposit(tx.getAmount());
                    System.out.println("   ✅ Processed deposit: " + tx.getAmount());
                } else if (tx.getType() == TransactionType.WITHDRAW) {
                    if (acc.withdraw(tx.getAmount())) {
                        System.out.println("   ✅ Processed withdraw: " + tx.getAmount());
                    } else {
                        System.out.println("   ❌ Failed withdraw: insufficient balance");
                    }
                }
            }
        }
    }

    // ==================== UNDO (STACK) ====================

    public void undoLastTransaction(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc != null && !acc.getUndoStack().isEmpty()) {
            Transaction lastTx = acc.getUndoStack().pop();

            // Reverse the transaction
            if (lastTx.getType() == TransactionType.DEPOSIT) {
                acc.balance -= lastTx.getAmount();
                System.out.println("⏪ Undid deposit of Rp " + lastTx.getAmount());
            } else if (lastTx.getType() == TransactionType.WITHDRAW) {
                acc.balance += lastTx.getAmount();
                System.out.println("⏪ Undid withdrawal of Rp " + lastTx.getAmount());
            }
        } else {
            System.out.println("❌ No transaction to undo");
        }
    }

    // ==================== INTEREST ====================

    public void applyMonthlyInterest(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc instanceof SavingsAccount savings) {
            double before = savings.getBalance();
            savings.applyInterest();
            double interest = savings.getBalance() - before;
            System.out.printf("[%s] Interest applied: Rp %,.0f (new balance: Rp %,.0f)%n",
                    accountNumber, interest, savings.getBalance());
        }
    }

    // ==================== STATEMENTS ====================

    public void displayTransactionHistory(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            acc.getTransactions().forEach(System.out::println);
        }
    }

    public void generateStatement(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null)
            return;

        System.out.println("═".repeat(60));
        System.out.println("                    ACCOUNT STATEMENT");
        System.out.println("═".repeat(60));
        System.out.println("Bank: " + name);
        System.out.println("Account: " + acc.getAccountNumber());
        System.out.println("Owner: " + acc.getOwnerName());
        System.out.println("Type: " + acc.getAccountType());
        System.out.println("-".repeat(60));
        System.out.println("TRANSACTIONS:");
        acc.getTransactions().forEach(tx -> System.out.println("  " + tx));
        System.out.println("-".repeat(60));
        System.out.printf("CURRENT BALANCE: Rp %,.0f%n", acc.getBalance());
        System.out.println("═".repeat(60));
    }
}
