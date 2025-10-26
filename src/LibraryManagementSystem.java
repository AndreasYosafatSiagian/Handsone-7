import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

// ========================================
// MAIN CLASS
// ========================================
public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM (Yosafatsgn Edition) ===");

        // Setup library
        Library library = new Library("Perpustakaan Yosafatsgn");

        // Tambahkan buku
        library.addBook(new Book("978-1234567890", "Belajar Java", "Andreas Yosafat Siagian", "TeknoPress", 2023, BookCategory.SCIENCE));
        library.addBook(new Book("978-0987654321", "Sejarah Dunia", "Yosafatsgn", "EduMedia", 2020, BookCategory.HISTORY));
        library.addBook(new Book("978-5432109876", "Kisah Inspiratif", "Siagian", "LifeBooks", 2022, BookCategory.BIOGRAPHY));

        // Daftarkan member
        Member m1 = new Member("M001", "Andreas", "yosafat@example.com", "08123456789", "Medan", MembershipType.STUDENT);
        Member m2 = new Member("M002", "Yosafatsgn", "yosafatsgn@example.com", "08198765432", "Jakarta", MembershipType.PUBLIC);
        library.registerMember(m1);
        library.registerMember(m2);

        // Peminjaman buku
        library.borrowBook("M001", "978-1234567890");
        library.borrowBook("M002", "978-0987654321");

        // Tampilkan laporan
        library.displayLibraryStats();

        // Kembalikan buku
        library.returnBook("M001", "978-1234567890");

        // Tampilkan laporan akhir
        System.out.println("\n=== LAPORAN AKHIR ===");
        library.displayLibraryStats();
    }
}

// ========================================
// BOOK CLASS
// ========================================
class Book {
    private String isbn, title, author, publisher;
    private int yearPublished, borrowCount;
    private boolean isAvailable;
    private BookCategory category;

    static int totalBooks = 0;

    public Book(String isbn, String title, String author, String publisher, int year, BookCategory category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearPublished = year;
        this.category = category;
        this.isAvailable = true;
        totalBooks++;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }

    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            borrowCount++;
        } else {
            System.out.println("Buku \"" + title + "\" sedang dipinjam!");
        }
    }

    public void returnBook() {
        isAvailable = true;
    }

    public int getPopularityScore() {
        return borrowCount;
    }

    public void displayBookInfo() {
        System.out.println(title + " (" + isbn + ") - " + author + " | " +
                (isAvailable ? "Tersedia" : "Dipinjam"));
    }
}

// ========================================
// MEMBER CLASS
// ========================================
class Member {
    private String memberId, name, email, phone, address;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private boolean isActive;

    static int totalMembers = 0;
    static final int MAX_BOOKS_ALLOWED = 5;

    public Member(String id, String name, String email, String phone, String address, MembershipType type) {
        this.memberId = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.membershipType = type;
        this.joinDate = LocalDate.now();
        this.isActive = true;
        totalMembers++;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public boolean isActive() { return isActive; }

    public long calculateMembershipDuration() {
        return ChronoUnit.DAYS.between(joinDate, LocalDate.now());
    }

    public void displayMemberInfo() {
        System.out.println(name + " (" + membershipType + ") - Aktif: " + isActive);
    }
}

// ========================================
// BORROW RECORD CLASS
// ========================================
class BorrowRecord {
    private static int totalRecords = 0;
    private String recordId, memberId, isbn;
    private LocalDate borrowDate, dueDate, returnDate;
    private double fine;

    public BorrowRecord(String memberId, String isbn) {
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(7);
        this.fine = 0;
        totalRecords++;
        this.recordId = "BR" + totalRecords;
    }

    public String getIsbn() { return isbn; }
    public String getMemberId() { return memberId; }
    public boolean isReturned() { return returnDate != null; }

    public void returnBook() {
        this.returnDate = LocalDate.now();
        if (isOverdue()) calculateFine();
    }

    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate);
    }

    public void calculateFine() {
        long daysLate = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        if (daysLate > 0) fine = daysLate * Library.FINE_PER_DAY;
    }

    public double getFine() {
        return fine;
    }
}

// ========================================
// LIBRARY CLASS
// ========================================
class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<BorrowRecord> borrowRecords = new ArrayList<>();

    static String libraryName;
    static final double FINE_PER_DAY = 1000.0;

    private int maxBooksPerMember = 3;

    public Library(String name) {
        libraryName = name;
        System.out.println("" + libraryName + " berhasil diinisialisasi!\n");
    }

    // ==== Book Management ====
    public void addBook(Book book) {
        books.add(book);
    }

    public Book getBookByISBN(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) return b;
        }
        return null;
    }

    // ==== Member Management ====
    public void registerMember(Member m) {
        members.add(m);
        System.out.println("Member baru: " + m.getName());
    }

    public Member getMemberById(String id) {
        for (Member m : members) {
            if (m.getMemberId().equals(id)) return m;
        }
        return null;
    }

    // ==== Borrowing ====
    public void borrowBook(String memberId, String isbn) {
        Member m = getMemberById(memberId);
        Book b = getBookByISBN(isbn);
        if (m == null || b == null) {
            System.out.println("Data member atau buku tidak ditemukan!");
            return;
        }
        if (!b.isAvailable()) {
            System.out.println("Buku sudah dipinjam!");
            return;
        }
        b.borrowBook();
        borrowRecords.add(new BorrowRecord(memberId, isbn));
        System.out.println("" + m.getName() + " meminjam \"" + b.getTitle() + "\"");
    }

    public void returnBook(String memberId, String isbn) {
        for (BorrowRecord br : borrowRecords) {
            if (br.getMemberId().equals(memberId) && br.getIsbn().equals(isbn) && !br.isReturned()) {
                br.returnBook();
                getBookByISBN(isbn).returnBook();
                System.out.println("Buku " + isbn + " telah dikembalikan.");
                if (br.getFine() > 0) {
                    System.out.println("Denda: Rp" + br.getFine());
                }
                return;
            }
        }
        System.out.println("Tidak ditemukan catatan peminjaman untuk buku ini.");
    }

    // ==== Reporting ====
    public void displayLibraryStats() {
        System.out.println("\nStatistik Perpustakaan:");
        System.out.println("Total Buku: " + Book.totalBooks);
        System.out.println("Total Anggota: " + Member.totalMembers);
        System.out.println("Total Peminjaman: " + borrowRecords.size());
        System.out.println("Buku yang tersedia:");
        for (Book b : books) {
            if (b.isAvailable()) b.displayBookInfo();
        }
    }
}

// ========================================
// ENUMS
// ========================================
enum BookCategory {
    FICTION, NON_FICTION, SCIENCE, HISTORY, BIOGRAPHY
}

enum MembershipType {
    STUDENT, FACULTY, PUBLIC
}
