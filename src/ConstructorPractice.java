import java.time.LocalDate;
import java.time.Period;

public class ConstructorPractice {
    public static void main(String[] args) {
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Default constructor (otomatis dibuat oleh Java)
        SimpleClass s1 = new SimpleClass();
        s1.message = "Ini object SimpleClass tanpa constructor custom";
        System.out.println(s1.message);

        // Custom constructor (dengan parameter)
        Product defaultProduct = new Product();
        defaultProduct.displayProductInfo();

        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        Product p1 = new Product("P001", "Laptop", "Laptop Gaming", 15000000, "Elektronik", 10, "ASUS");
        Product p2 = new Product("P002", "Mouse", 150000);
        Product p3 = new Product(p1); // copy constructor

        p1.displayProductInfo();
        p2.displayProductInfo();
        p3.displayProductInfo();

        System.out.println("\n=== KEYWORD THIS ===");

        p1.applyDiscount(10);
        p1.updateStock(5);
        System.out.println("Setelah diskon dan update stok:");
        p1.displayProductInfo();

        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        Employee e1 = new Employee();
        Employee e2 = new Employee("E001", "Andreas", "Siagian");
        Employee e3 = new Employee("E002", "Yosafat", "Siagian", "IT", "Programmer", 8000000, LocalDate.of(2020, 5, 10));

        e1.getEmployeeInfo();
        e2.getEmployeeInfo();
        e3.getEmployeeInfo();

        e3.giveRaise(10);
        System.out.println("Setelah kenaikan gaji:");
        e3.getEmployeeInfo();

        System.out.println("\n=== INITIALIZATION ORDER ===");
        InitializationDemo demo = new InitializationDemo();
    }
}

// ===== CLASS DEFINITIONS =====

// Class tanpa custom constructor
class SimpleClass {
    String message; // default constructor otomatis dari Java
}

// Class Product dengan constructor overloading
class Product {
    private String productId;
    private String name;
    private String description;
    private double price;
    private String category;
    private int inStock;
    private String supplier;

    // Constructor 1: Full parameters
    public Product(String productId, String name, String description, double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    // Constructor 2: Essential parameters only
    public Product(String productId, String name, double price) {
        this(productId, name, "No description", price, "General", 0, "Unknown");
    }

    // Constructor 3: Copy constructor
    public Product(Product other) {
        this(other.productId, other.name, other.description, other.price, other.category, other.inStock, other.supplier);
    }

    // Constructor 4: Default constructor
    public Product() {
        this("P000", "Default Product", "Default Description", 0.0, "None", 0, "None");
    }

    // Methods
    public void displayProductInfo() {
        System.out.println("[" + productId + "] " + name + " - Rp" + price);
        System.out.println("Deskripsi: " + description + " | Kategori: " + category + " | Stok: " + inStock + " | Supplier: " + supplier);
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
    }

    public void applyDiscount(double percentage) {
        this.price -= this.price * (percentage / 100);
    }

    public boolean isAvailable() {
        return this.inStock > 0;
    }
}

// Class Employee dengan constructor chaining
class Employee {
    private String employeeId;
    private String firstName;
    private String lastName;
    private String department;
    private String position;
    private double salary;
    private LocalDate hireDate;

    // Constructor chaining
    public Employee() {
        this("E000", "Unknown", "Employee");
    }

    public Employee(String id, String first, String last) {
        this(id, first, last, "Unknown", "Staff", 0.0, LocalDate.now());
    }

    public Employee(String id, String first, String last, String dept, String position, double salary, LocalDate hireDate) {
        this.employeeId = id;
        this.firstName = first;
        this.lastName = last;
        this.department = dept;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public int calculateYearsOfService() {
        return Period.between(this.hireDate, LocalDate.now()).getYears();
    }

    public void getEmployeeInfo() {
        System.out.println("[" + employeeId + "] " + getFullName() +
                " | Dept: " + department + " | Posisi: " + position +
                " | Gaji: Rp" + salary + " | Lama kerja: " + calculateYearsOfService() + " tahun");
    }

    public void giveRaise(double percentage) {
        this.salary += this.salary * (percentage / 100);
    }
}

// Class untuk menunjukkan urutan inisialisasi
class InitializationDemo {
    private String step = initMessage();

    public InitializationDemo() {
        System.out.println("Constructor dipanggil setelah inisialisasi variabel instance.");
    }

    private String initMessage() {
        System.out.println("Inisialisasi instance variable dijalankan sebelum constructor.");
        return "OK";
    }
}

