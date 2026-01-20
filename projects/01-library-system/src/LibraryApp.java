import java.time.LocalDate;
import java.util.*;

/**
 * LIBRARY MANAGEMENT SYSTEM
 * Aplikasi manajemen perpustakaan sederhana.
 * 
 * DSA yang digunakan:
 * - HashMap untuk indexing buku dan member
 * - ArrayList untuk koleksi
 * - Sorting untuk laporan
 */
public class LibraryApp {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     LIBRARY MANAGEMENT SYSTEM            ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        Library library = new Library();

        // Setup sample data
        setupSampleData(library);

        // Demo operations
        demonstrateOperations(library);
    }

    private static void setupSampleData(Library library) {
        // Add books
        library.addBook(new Book("B001", "Clean Code", "Robert C. Martin", "978-0132350884"));
        library.addBook(new Book("B002", "Design Patterns", "Gang of Four", "978-0201633610"));
        library.addBook(new Book("B003", "The Pragmatic Programmer", "David Thomas", "978-0135957059"));
        library.addBook(new Book("B004", "Effective Java", "Joshua Bloch", "978-0134685991"));
        library.addBook(new Book("B005", "Java Concurrency", "Brian Goetz", "978-0321349606"));

        // Add members
        library.addMember(new Member("M001", "Andi Pratama", "andi@email.com"));
        library.addMember(new Member("M002", "Budi Santoso", "budi@email.com"));
        library.addMember(new Member("M003", "Citra Dewi", "citra@email.com"));
    }

    private static void demonstrateOperations(Library library) {
        // Display all books
        System.out.println("📚 DAFTAR BUKU");
        System.out.println("-".repeat(60));
        library.displayAllBooks();

        // Search books
        System.out.println("\n🔍 PENCARIAN BUKU: 'Java'");
        System.out.println("-".repeat(60));
        library.searchBooks("Java").forEach(System.out::println);

        // Borrow books
        System.out.println("\n📤 PEMINJAMAN BUKU");
        System.out.println("-".repeat(60));
        library.borrowBook("M001", "B001");
        library.borrowBook("M001", "B002");
        library.borrowBook("M002", "B003");

        // Display member loans
        System.out.println("\n👤 PINJAMAN MEMBER M001");
        System.out.println("-".repeat(60));
        library.displayMemberLoans("M001");

        // Return book
        System.out.println("\n📥 PENGEMBALIAN BUKU");
        System.out.println("-".repeat(60));
        library.returnBook("M001", "B001");

        // Report: Available books
        System.out.println("\n📊 LAPORAN: BUKU TERSEDIA");
        System.out.println("-".repeat(60));
        library.displayAvailableBooks();

        // Report: Borrowed books
        System.out.println("\n📊 LAPORAN: BUKU DIPINJAM");
        System.out.println("-".repeat(60));
        library.displayBorrowedBooks();

        // Simulate late return with fine
        System.out.println("\n💰 SIMULASI DENDA KETERLAMBATAN");
        System.out.println("-".repeat(60));
        library.simulateLateReturn("M002", "B003", 5);
    }
}

// =============================================================================
// ENTITY CLASSES
// =============================================================================

class Book {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    public Book(String id, String title, String author, String isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        String status = available ? "✅ Available" : "❌ Borrowed";
        return String.format("[%s] %s by %s (%s) - %s", id, title, author, isbn, status);
    }
}

class Member {
    private String id;
    private String name;
    private String email;
    private LocalDate joinDate;

    public Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.joinDate = LocalDate.now();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", id, name, email);
    }
}

class Loan {
    private String memberId;
    private String bookId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private static final int LOAN_PERIOD_DAYS = 14;
    private static final int FINE_PER_DAY = 1000; // Rp 1000 per hari

    public Loan(String memberId, String bookId) {
        this.memberId = memberId;
        this.bookId = bookId;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(LOAN_PERIOD_DAYS);
    }

    public String getMemberId() {
        return memberId;
    }

    public String getBookId() {
        return bookId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
    }

    public void returnBook(LocalDate date) {
        this.returnDate = date;
    }

    public int calculateFine(LocalDate returnDate) {
        if (returnDate.isAfter(dueDate)) {
            long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, returnDate);
            return (int) (daysLate * FINE_PER_DAY);
        }
        return 0;
    }

    @Override
    public String toString() {
        return String.format("Loan[book=%s, borrow=%s, due=%s]",
                bookId, borrowDate, dueDate);
    }
}

// =============================================================================
// LIBRARY SERVICE
// =============================================================================

class Library {
    // HashMap untuk O(1) lookup by ID
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private List<Loan> loans = new ArrayList<>();

    // ==================== BOOK OPERATIONS ====================

    public void addBook(Book book) {
        books.put(book.getId(), book);
        System.out.println("Book added: " + book.getTitle());
    }

    public Book findBook(String id) {
        return books.get(id);
    }

    public void removeBook(String id) {
        Book removed = books.remove(id);
        if (removed != null) {
            System.out.println("Book removed: " + removed.getTitle());
        }
    }

    public List<Book> searchBooks(String keyword) {
        String lower = keyword.toLowerCase();
        return books.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lower) ||
                        b.getAuthor().toLowerCase().contains(lower) ||
                        b.getIsbn().contains(keyword))
                .toList();
    }

    public void displayAllBooks() {
        books.values().stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(System.out::println);
    }

    public void displayAvailableBooks() {
        books.values().stream()
                .filter(Book::isAvailable)
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(System.out::println);
    }

    public void displayBorrowedBooks() {
        books.values().stream()
                .filter(b -> !b.isAvailable())
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(System.out::println);
    }

    // ==================== MEMBER OPERATIONS ====================

    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    public Member findMember(String id) {
        return members.get(id);
    }

    // ==================== LOAN OPERATIONS ====================

    public void borrowBook(String memberId, String bookId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null) {
            System.out.println("❌ Book not found: " + bookId);
            return;
        }
        if (member == null) {
            System.out.println("❌ Member not found: " + memberId);
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("❌ Book not available: " + book.getTitle());
            return;
        }

        book.setAvailable(false);
        Loan loan = new Loan(memberId, bookId);
        loans.add(loan);

        System.out.println("✅ " + member.getName() + " borrowed \"" + book.getTitle() + "\"");
        System.out.println("   Due date: " + loan.getDueDate());
    }

    public void returnBook(String memberId, String bookId) {
        Loan loan = findActiveLoan(memberId, bookId);

        if (loan == null) {
            System.out.println("❌ No active loan found");
            return;
        }

        loan.returnBook();
        Book book = books.get(bookId);
        book.setAvailable(true);

        int fine = loan.calculateFine(LocalDate.now());
        System.out.println("✅ Book returned: " + book.getTitle());
        if (fine > 0) {
            System.out.println("💰 Late fine: Rp " + fine);
        }
    }

    public void simulateLateReturn(String memberId, String bookId, int daysLate) {
        Loan loan = findActiveLoan(memberId, bookId);

        if (loan == null) {
            System.out.println("❌ No active loan found");
            return;
        }

        LocalDate lateDate = loan.getDueDate().plusDays(daysLate);
        loan.returnBook(lateDate);
        Book book = books.get(bookId);
        book.setAvailable(true);

        int fine = loan.calculateFine(lateDate);
        System.out.println("📖 Book: " + book.getTitle());
        System.out.println("📅 Due date: " + loan.getDueDate());
        System.out.println("📅 Return date: " + lateDate);
        System.out.println("⏰ Days late: " + daysLate);
        System.out.println("💰 Fine: Rp " + fine);
    }

    private Loan findActiveLoan(String memberId, String bookId) {
        return loans.stream()
                .filter(l -> l.getMemberId().equals(memberId) &&
                        l.getBookId().equals(bookId) &&
                        !l.isReturned())
                .findFirst()
                .orElse(null);
    }

    public void displayMemberLoans(String memberId) {
        Member member = members.get(memberId);
        if (member != null) {
            System.out.println("Member: " + member.getName());
        }

        loans.stream()
                .filter(l -> l.getMemberId().equals(memberId) && !l.isReturned())
                .forEach(loan -> {
                    Book book = books.get(loan.getBookId());
                    System.out.println("  - " + book.getTitle() + " (due: " + loan.getDueDate() + ")");
                });
    }
}
