# Project 1: Library Management System

**Kompleksitas: ⭐⭐ (Beginner-Intermediate)**

## Deskripsi
Sistem manajemen perpustakaan yang memungkinkan pengelolaan buku, anggota, dan proses peminjaman/pengembalian.

## Fitur
- ✅ CRUD operasi untuk buku dan anggota
- ✅ Sistem peminjaman dan pengembalian
- ✅ Pencarian buku (by title, author, ISBN)
- ✅ Laporan buku tersedia/dipinjam
- ✅ Kalkulasi denda keterlambatan

## DSA yang Digunakan
- **HashMap** - Indexing buku dan anggota by ID
- **ArrayList** - Koleksi buku dan daftar peminjaman
- **Sorting** - Mengurutkan laporan

## Cara Menjalankan
```bash
cd projects/01-library-system
javac -d out src/*.java
java -cp out LibraryApp
```

## Struktur File
```
01-library-system/
├── README.md
└── src/
    ├── LibraryApp.java      # Main application
    ├── Book.java            # Book entity
    ├── Member.java          # Member entity
    ├── Loan.java            # Loan record
    └── Library.java         # Core library logic
```
