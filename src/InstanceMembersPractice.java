import java.util.*;

// =============== MAIN CLASS ===============
public class InstanceMembersPractice {
    public static void main(String[] args) {
        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        // Membuat 3 objek BankAccount dengan data berbeda
        BankAccount acc1 = new BankAccount("001", "Andreas", "Tabungan", 1000000);
        BankAccount acc2 = new BankAccount("002", "Yosafat", "Giro", 500000);
        BankAccount acc3 = new BankAccount("003", "Siagian", "Tabungan", 750000);

        // Tampilkan saldo masing-masing
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // Transaksi: deposit & withdraw
        acc1.deposit(200000);
        acc2.withdraw(100000);
        acc3.deposit(50000);

        // Menunjukkan bahwa setiap object terpisah
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        System.out.println("\n=== INSTANCE METHODS ADVANCED ===");
        acc1.calculateInterest(0.05); // bunga 5%
        acc1.displayBalance();

        System.out.println("\n=== METHOD INTERACTION ===");
        acc1.printStatement();

        System.out.println("\n=== OBJECT COLLABORATION ===");
        acc1.transfer(acc2, 150000);
        acc1.printStatement();
        acc2.printStatement();

        // Demonstrasi Customer
        Customer c1 = new Customer("C001", "Andreas Yosafat", "08123456789", "andreas@example.com");
        c1.addAccount(acc1);
        c1.addAccount(acc2);
        c1.displayAllAccounts();
    }
}

// =============== CLASS BANKACCOUNT ===============
class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private double balance;
    private boolean isActive;
    private List<Transaction> history = new ArrayList<>();

    // Constructor
    public BankAccount(String accountNumber, String name, String type, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = name;
        this.accountType = type;
        this.balance = balance;
        this.isActive = true;
        history.add(new Transaction("INIT", balance, "Akun dibuat"));
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add(new Transaction("DEPOSIT", amount, "Setoran tunai"));
            System.out.println(accountHolderName + " menyetor " + amount);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (canWithdraw(amount)) {
            balance -= amount;
            history.add(new Transaction("WITHDRAW", amount, "Penarikan tunai"));
            System.out.println(accountHolderName + " menarik " + amount);
        } else {
            System.out.println("Penarikan gagal untuk " + accountHolderName);
        }
    }

    // Transfer antar akun
    public void transfer(BankAccount target, double amount) {
        if (canWithdraw(amount)) {
            this.withdraw(amount);
            target.deposit(amount);
            history.add(new Transaction("TRANSFER_OUT", amount, "Transfer ke " + target.accountHolderName));
            target.history.add(new Transaction("TRANSFER_IN", amount, "Transfer dari " + this.accountHolderName));
        } else {
            System.out.println("Transfer gagal dari " + this.accountHolderName + " ke " + target.accountHolderName);
        }
    }

    // Cek apakah saldo cukup
    public boolean canWithdraw(double amount) {
        return isActive && balance >= amount && amount > 0;
    }

    // Hitung bunga
    public void calculateInterest(double rate) {
        double interest = balance * rate;
        deposit(interest);
        history.add(new Transaction("INTEREST", interest, "Bunga tahunan"));
    }

    // Info akun
    public String getAccountInfo() {
        return "No: " + accountNumber + " | Nama: " + accountHolderName + " | Saldo: " + balance;
    }

    // Tampilkan saldo
    public void displayBalance() {
        System.out.println(accountHolderName + " - Saldo: Rp" + balance);
    }

    // Cetak riwayat transaksi
    public void printStatement() {
        System.out.println("\n--- Mutasi Rekening " + accountHolderName + " ---");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

    // Getter untuk saldo
    public double getBalance() {
        return balance;
    }
}

// =============== CLASS TRANSACTION ===============
class Transaction {
    private static int counter = 1;
    private String transactionId;
    private String type;
    private double amount;
    private Date timestamp;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.transactionId = "T" + (counter++);
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = new Date();
    }

    @Override
    public String toString() {
        return transactionId + " | " + type + " | Rp" + amount + " | " + timestamp + " | " + description;
    }
}

// =============== CLASS CUSTOMER ===============
class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private List<BankAccount> accounts = new ArrayList<>();

    public Customer(String id, String name, String phone, String email) {
        this.customerId = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public void displayAllAccounts() {
        System.out.println("\n=== Akun milik " + name + " ===");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountInfo());
        }
    }
}

