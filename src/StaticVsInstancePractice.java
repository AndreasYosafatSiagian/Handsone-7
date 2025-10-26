public class StaticVsInstancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Static vs Instance
         */

        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");

        Counter c1 = new Counter("Counter A");
        Counter c2 = new Counter("Counter B");
        Counter c3 = new Counter("Counter C");

        c1.displayCounterInfo();
        c2.displayCounterInfo();
        c3.displayCounterInfo();

        System.out.println("Total global count (shared): " + Counter.getGlobalCount());

        // ===== STATIC METHODS DEMO =====
        System.out.println("\n=== STATIC METHODS DEMO ===");
        double area = MathUtils.calculateCircleArea(7);
        double distance = MathUtils.calculateDistance(0, 0, 3, 4);
        System.out.println("Luas lingkaran (r=7): " + area);
        System.out.println("Jarak (0,0) ke (3,4): " + distance);
        System.out.println("Apakah 17 bilangan prima? " + MathUtils.isPrime(17));
        System.out.println("Faktorial 5: " + MathUtils.factorial(5));
        System.out.println("2 pangkat 8: " + MathUtils.power(2, 8));

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");
        Student.setUniversityName("Universitas Teknologi Yosafatsgn");

        Student s1 = new Student("S001", "Andreas", "Informatika", 3.9);
        Student s2 = new Student("S002", "Yosafatsgn", "Sistem Informasi", 3.4);
        Student s3 = new Student("S003", "Siagian", "Teknik Komputer", 3.8);

        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();

        System.out.println("Total mahasiswa: " + Student.getTotalStudents());

        // ===== STATIC INITIALIZATION =====
        System.out.println("\n=== STATIC INITIALIZATION ===");
        DatabaseConnection conn1 = DatabaseConnection.getConnection();
        conn1.connect();
        conn1.executeQuery("SELECT * FROM mahasiswa");
        conn1.disconnect();

        DatabaseConnection conn2 = DatabaseConnection.getConnection();
        System.out.println("Koneksi aktif saat ini: " + DatabaseConnection.getActiveConnectionCount());

        // ===== BEST PRACTICES =====
        System.out.println("\n=== BEST PRACTICES ===");
        Counter.displayAppInfo();
    }
}

// ===== CLASS DEFINITIONS =====
class Counter {
    static int globalCount = 0;
    static final String APP_NAME = "CounterApp v1.0";

    int instanceCount;
    String counterName;

    static {
        System.out.println("Static block Counter: inisialisasi APP_NAME = " + APP_NAME);
    }

    Counter(String counterName) {
        this.counterName = counterName;
        globalCount++;
        instanceCount++;
    }

    static int getGlobalCount() {
        return globalCount;
    }

    static void resetGlobalCount() {
        globalCount = 0;
    }

    static void displayAppInfo() {
        System.out.println("Aplikasi: " + APP_NAME + " | Total count: " + globalCount);
    }

    int getInstanceCount() {
        return instanceCount;
    }

    void incrementInstance() {
        instanceCount++;
    }

    void displayCounterInfo() {
        System.out.println(counterName + " → Instance count: " + instanceCount + " | Global count: " + globalCount);
    }
}

class MathUtils {
    static final double PI = 3.14159;
    static final double E = 2.71828;

    private MathUtils() {
        // Utility class - tidak boleh diinstansiasi
    }

    static double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }

    static double calculateDistance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }
}

class DatabaseConnection {
    static int maxConnections = 3;
    static int activeConnections = 0;
    static boolean isInitialized = false;

    String connectionId;
    boolean isConnected = false;
    String database = "LocalDB";

    static {
        System.out.println("Static block DatabaseConnection: Pool siap digunakan.");
        isInitialized = true;
    }

    private DatabaseConnection(String id) {
        this.connectionId = id;
    }

    static DatabaseConnection getConnection() {
        if (activeConnections >= maxConnections) {
            System.out.println("Tidak bisa membuat koneksi baru. Pool penuh!");
            return null;
        }
        activeConnections++;
        return new DatabaseConnection("CONN-" + activeConnections);
    }

    static void closeAllConnections() {
        activeConnections = 0;
        System.out.println("Semua koneksi ditutup.");
    }

    static int getActiveConnectionCount() {
        return activeConnections;
    }

    void connect() {
        if (!isConnected) {
            isConnected = true;
            System.out.println(connectionId + " terhubung ke " + database);
        }
    }

    void disconnect() {
        if (isConnected) {
            isConnected = false;
            activeConnections--;
            System.out.println(connectionId + " terputus.");
        }
    }

    void executeQuery(String query) {
        if (isConnected) {
            System.out.println(connectionId + " menjalankan query: " + query);
        } else {
            System.out.println("Tidak dapat menjalankan query, koneksi belum aktif!");
        }
    }
}

class Student {
    static String universityName = "Belum ditentukan";
    static int totalStudents = 0;

    String studentId;
    String name;
    String major;
    double gpa;

    Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    static int getTotalStudents() {
        return totalStudents;
    }

    static void setUniversityName(String name) {
        universityName = name;
    }

    static String getUniversityName() {
        return universityName;
    }

    void updateGPA(double newGPA) {
        if (newGPA >= 0 && newGPA <= 4.0) {
            this.gpa = newGPA;
        }
    }

    void displayStudentInfo() {
        System.out.println(name + " (" + studentId + ") - " + major + " | GPA: " + gpa +
                " | Kampus: " + universityName +
                " | Honor: " + (isHonorStudent() ? "Ya" : "Tidak"));
    }

    boolean isHonorStudent() {
        return gpa >= 3.75;
    }
}
