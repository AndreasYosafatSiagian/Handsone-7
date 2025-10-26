import java.util.Scanner;
import java.util.ArrayList;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Latihan 1: Data mahasiswa dengan variabel terpisah (cara lama)
        String namaMhs1 = "Andreas";
        String nimMhs1 = "2482024";
        String jurusanMhs1 = "Sistem Informasi";
        double ipkMhs1 = 3.5;

        String namaMhs2 = "Yosafat";
        String nimMhs2 = "2482025";
        String jurusanMhs2 = "Informatika";
        double ipkMhs2 = 3.0;

        String namaMhs3 = "Siagian";
        String nimMhs3 = "2482026";
        String jurusanMhs3 = "Teknik Komputer";
        double ipkMhs3 = 2.5;

        // Print semua data mahasiswa secara prosedural
        System.out.println("Mahasiswa 1: " + namaMhs1 + " (" + nimMhs1 + "), " + jurusanMhs1 + ", IPK: " + ipkMhs1);
        System.out.println("Mahasiswa 2: " + namaMhs2 + " (" + nimMhs2 + "), " + jurusanMhs2 + ", IPK: " + ipkMhs2);
        System.out.println("Mahasiswa 3: " + namaMhs3 + " (" + nimMhs3 + "), " + jurusanMhs3 + ", IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        /*
         1. Terlalu banyak variabel — sulit dikelola jika datanya banyak.
         2. Tidak ada keterkaitan antar data (nama, NIM, IPK terpisah).
         3. Tidak mudah dikembangkan (tidak bisa buat method/mekanisme otomatis).
         */

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Latihan 2: Menggunakan class Mahasiswa
        Mahasiswa m1 = new Mahasiswa("Andreas", "2482024", "Sistem Informasi", 3.5);
        Mahasiswa m2 = new Mahasiswa("Yosafat", "2482025", "Informatika", 3.0);
        Mahasiswa m3 = new Mahasiswa("Siagian", "2482026", "Teknik Komputer", 2.5);

        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA ===");

        Buku b1 = new Buku("Pendidikan Kewarganegaraan", "Siti Nurbaya", "ISBN001", 2020);
        Buku b2 = new Buku("Bahasa Indonesia", "H Abdul Muis", "ISBN002", 2018);
        Buku b3 = new Buku("Dasar Algoritma", "Elmasri", "ISBN003", 2022);

        Perpustakaan perpustakaan = new Perpustakaan();
        perpustakaan.tambahBuku(b1);
        perpustakaan.tambahBuku(b2);
        perpustakaan.tambahBuku(b3);

        perpustakaan.tampilkanSemuaBuku();

        System.out.println("\nSimulasi peminjaman buku oleh mahasiswa:");
        perpustakaan.pinjamBuku("ISBN001", m1);
        perpustakaan.pinjamBuku("ISBN002", m3);

        perpustakaan.tampilkanSemuaBuku();

        System.out.println("\nSimulasi pengembalian buku:");
        perpustakaan.kembalikanBuku("ISBN001");

        perpustakaan.tampilkanSemuaBuku();

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\n=== KEUNTUNGAN OOP ===");
        /*
         1. Kode lebih terstruktur dan mudah dibaca.
         2. Reusable — class bisa dipakai berulang kali.
         3. Mudah dikembangkan dan diperluas.
         4. Setiap object merepresentasikan dunia nyata.
         5. Memisahkan data dan perilaku dalam satu entitas (enkapsulasi).
         */
    }
}

// ===== DEFINISI CLASS =====
class Mahasiswa {
    String nama;
    String nim;
    String jurusan;
    double ipk;

    // Constructor
    Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Method untuk menampilkan informasi mahasiswa
    void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | NIM: " + nim + " | Jurusan: " + jurusan +
                " | IPK: " + ipk + " | Lulus: " + (isLulus() ? "Ya" : "Tidak") +
                " | Predikat: " + getPredikat());
    }

    // Mengecek apakah mahasiswa lulus
    boolean isLulus() {
        return ipk >= 2.75;
    }

    // Menghitung predikat berdasarkan IPK
    String getPredikat() {
        if (ipk >= 3.5) return "Cumlaude";
        else if (ipk >= 3.0) return "Baik";
        else if (ipk >= 2.75) return "Cukup";
        else return "Kurang";
    }
}

// Class Buku
class Buku {
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;

    Buku(String judul, String penulis, String isbn, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = true;
    }

    void tampilkanInfo() {
        System.out.println("Buku: " + judul + " | Penulis: " + penulis + " | Tahun: " + tahunTerbit +
                " | ISBN: " + isbn + " | Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
    }

    void pinjam() {
        if (tersedia) {
            tersedia = false;
            System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" sedang dipinjam.");
        }
    }

    void kembalikan() {
        if (!tersedia) {
            tersedia = true;
            System.out.println("Buku \"" + judul + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Buku \"" + judul + "\" sudah tersedia di perpustakaan.");
        }
    }
}

// Class Perpustakaan
class Perpustakaan {
    ArrayList<Buku> daftarBuku = new ArrayList<>();

    void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    void tampilkanSemuaBuku() {
        System.out.println("\nDaftar Buku di Perpustakaan:");
        for (Buku b : daftarBuku) {
            b.tampilkanInfo();
        }
    }

    void pinjamBuku(String isbn, Mahasiswa mhs) {
        for (Buku b : daftarBuku) {
            if (b.isbn.equals(isbn)) {
                System.out.println(mhs.nama + " mencoba meminjam buku \"" + b.judul + "\"");
                b.pinjam();
                return;
            }
        }
        System.out.println("Buku dengan ISBN " + isbn + " tidak ditemukan.");
    }

    void kembalikanBuku(String isbn) {
        for (Buku b : daftarBuku) {
            if (b.isbn.equals(isbn)) {
                b.kembalikan();
                return;
            }
        }
        System.out.println("Buku dengan ISBN " + isbn + " tidak ditemukan.");
    }
}
