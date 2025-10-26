public class AccessModifiersPractice {
    public static void main(String[] args) {
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        // Public variable bisa diubah dari luar secara bebas (tidak aman)
        BadExample bad = new BadExample("Andreas", 25, 5000000, "andreas@mail.com");
        System.out.println("Sebelum korupsi data: " + bad);

        // Data dirusak dari luar
        bad.age = -10;
        bad.salary = -9999;
        bad.email = "tidak_valid";
        System.out.println("Setelah korupsi data: " + bad);

        System.out.println("\n=== ENCAPSULATION SOLUTION ===");

        // Menggunakan class yang terenkripsi dan tervalidasi
        GoodExample good = new GoodExample("Yosafat", 28, 6000000, "yosafatsgn.com");
        System.out.println(good);

        // Coba ubah dengan data invalid
        good.setAge(120);
        good.setSalary(-1000);
        good.setEmail("salahformat");
        System.out.println("Setelah mencoba ubah data invalid: " + good);

        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");

        AccessModifierDemo demo = new AccessModifierDemo();
        demo.testAccess(); // panggil semua method dari dalam class

        System.out.println("\n=== GETTER/SETTER BEST PRACTICES ===");

        BankAccountSecure acc = new BankAccountSecure("ACC123", "1234", 1000000);
        acc.deposit(500000);
        acc.checkBalance("1234");
        acc.withdraw(200000, "1234");
        acc.changePin("1234", "5678");
        acc.checkBalance("5678");
    }
}

// ==================================================
// CLASS DENGAN MASALAH PUBLIC VARIABLES
// ==================================================
class BadExample {
    public String name;
    public int age;
    public double salary;
    public String email;

    public BadExample(String name, int age, double salary, String email) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
    }

    @Override
    public String toString() {
        return "[BadExample] " + name + " | Umur: " + age + " | Gaji: " + salary + " | Email: " + email;
    }
}

// ==================================================
// CLASS DENGAN ENCAPSULATION & VALIDATION
// ==================================================
class GoodExample {
    private String name;
    private int age;
    private double salary;
    private String email;

    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // ===== GETTER =====
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }

    // ===== SETTER DENGAN VALIDASI =====
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name;
        else System.out.println(" Nama tidak boleh kosong");
    }

    public void setAge(int age) {
        if (age >= 17 && age <= 65) this.age = age;
        else System.out.println(" Umur harus antara 17 dan 65 tahun");
    }

    public void setSalary(double salary) {
        if (salary > 0) this.salary = salary;
        else System.out.println(" Gaji harus positif");
    }

    public void setEmail(String email) {
        if (validateEmail(email)) this.email = email;
        else System.out.println(" Format email tidak valid");
    }

    // ===== BUSINESS METHODS =====
    private boolean validateEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public boolean isRetirementAge() {
        return age >= 60;
    }

    public double calculateTax() {
        return salary * 0.1; // pajak 10%
    }

    @Override
    public String toString() {
        return "[GoodExample] " + name + " | Umur: " + age + " | Gaji: " + salary + " | Email: " + email;
    }
}

// ==================================================
// CLASS DENGAN ENCAPSULATION & SECURITY LOGIC
// ==================================================
class BankAccountSecure {
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked = false;

    public BankAccountSecure(String accountNumber, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = Math.max(balance, 0); // pastikan tidak negatif
    }

    public void deposit(double amount) {
        if (isValidAmount(amount) && !isLocked) {
            balance += amount;
            System.out.println("Deposit berhasil: +" + amount);
        } else {
            System.out.println("Deposit gagal");
        }
    }

    public void withdraw(double amount, String pin) {
        if (!validatePin(pin)) return;
        if (!isValidAmount(amount)) {
            System.out.println("Jumlah tidak valid");
            return;
        }
        if (amount > balance) {
            System.out.println("Saldo tidak cukup");
            return;
        }
        balance -= amount;
        System.out.println("Penarikan berhasil: -" + amount);
    }

    public void checkBalance(String pin) {
        if (validatePin(pin))
            System.out.println("Saldo saat ini: Rp" + balance);
    }

    public void changePin(String oldPin, String newPin) {
        if (validatePin(oldPin) && newPin.length() >= 4) {
            this.pin = newPin;
            System.out.println("PIN berhasil diganti");
        } else {
            System.out.println("PIN lama salah atau PIN baru tidak valid");
        }
    }

    // ===== PRIVATE METHODS =====
    private boolean validatePin(String pin) {
        if (this.pin.equals(pin)) return true;
        System.out.println("PIN salah!");
        return false;
    }

    private void lockAccount() {
        this.isLocked = true;
        System.out.println("Akun dikunci karena aktivitas mencurigakan");
    }

    private boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // ===== READ-ONLY PROPERTIES =====
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountStatus() {
        return isLocked ? "Locked" : "Active";
    }

    // ===== WRITE-ONLY PROPERTY (contoh jarang dipakai) =====
    public void setSecurityLevel(int level) {
        System.out.println("Security level set to: " + level);
    }
}

// ==================================================
// DEMO BERBAGAI ACCESS MODIFIER
// ==================================================
class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default";
    public String publicField = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }

    protected void protectedMethod() {
        System.out.println("Protected method called");
    }

    void defaultMethod() {
        System.out.println("Default method called");
    }

    public void publicMethod() {
        System.out.println("Public method called");
    }

    public void testAccess() {
        System.out.println("=== Test Access dari dalam class ===");
        System.out.println(privateField);
        System.out.println(protectedField);
        System.out.println(defaultField);
        System.out.println(publicField);

        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();
    }
}

