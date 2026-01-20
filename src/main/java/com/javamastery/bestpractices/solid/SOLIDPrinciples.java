package com.javamastery.bestpractices.solid;

/**
 * SOLID PRINCIPLES
 * 5 prinsip desain OOP untuk kode yang maintainable.
 */
public class SOLIDPrinciples {

    public static void main(String[] args) {
        System.out.println("=== SOLID PRINCIPLES ===\n");

        singleResponsibility();
        openClosed();
        liskovSubstitution();
        interfaceSegregation();
        dependencyInversion();
    }

    // =========================================================================
    // S - SINGLE RESPONSIBILITY PRINCIPLE
    // =========================================================================

    public static void singleResponsibility() {
        System.out.println("📌 S - SINGLE RESPONSIBILITY PRINCIPLE");
        System.out.println("-".repeat(50));
        System.out.println("Setiap class hanya punya SATU alasan untuk berubah.\n");

        // ❌ BAD: Employee melakukan banyak hal
        System.out.println("❌ BAD: Satu class melakukan semua");
        System.out.println("   class Employee {");
        System.out.println("       calculateSalary() {...}");
        System.out.println("       saveToDatabase() {...}  // DB logic");
        System.out.println("       generateReport() {...}  // Report logic");
        System.out.println("   }");

        // ✅ GOOD: Pisahkan responsibility
        System.out.println("\n✅ GOOD: Pisahkan berdasarkan responsibility");
        System.out.println("   class Employee { ... }         // Data saja");
        System.out.println("   class SalaryCalculator { ... } // Hitung gaji");
        System.out.println("   class EmployeeRepository { ... } // Database");
        System.out.println("   class ReportGenerator { ... }  // Laporan");
    }

    // =========================================================================
    // O - OPEN/CLOSED PRINCIPLE
    // =========================================================================

    public static void openClosed() {
        System.out.println("\n\n📌 O - OPEN/CLOSED PRINCIPLE");
        System.out.println("-".repeat(50));
        System.out.println("Open for extension, closed for modification.\n");

        // Demo dengan Shape
        Shape[] shapes = { new Circle(5), new Rectangle(4, 6) };

        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.area();
        }
        System.out.println("Total area: " + totalArea);

        System.out.println("\n✅ Menambah shape baru TIDAK perlu modifikasi kode existing");
        System.out.println("   Cukup buat class baru yang implements Shape");
    }

    // =========================================================================
    // L - LISKOV SUBSTITUTION PRINCIPLE
    // =========================================================================

    public static void liskovSubstitution() {
        System.out.println("\n\n📌 L - LISKOV SUBSTITUTION PRINCIPLE");
        System.out.println("-".repeat(50));
        System.out.println("Subclass harus bisa menggantikan parent class.\n");

        // ❌ BAD example
        System.out.println("❌ BAD: Square extends Rectangle");
        System.out.println("   Rectangle r = new Square();");
        System.out.println("   r.setWidth(5); r.setHeight(10);");
        System.out.println("   // Square tidak bisa punya width != height!");

        // ✅ GOOD: Gunakan interface atau abstract class dengan benar
        System.out.println("\n✅ GOOD: Gunakan abstraksi yang tepat");

        Bird sparrow = new Sparrow();
        Bird penguin = new Penguin();

        System.out.print("   Sparrow: ");
        sparrow.move();
        System.out.print("   Penguin: ");
        penguin.move();
    }

    // =========================================================================
    // I - INTERFACE SEGREGATION PRINCIPLE
    // =========================================================================

    public static void interfaceSegregation() {
        System.out.println("\n\n📌 I - INTERFACE SEGREGATION PRINCIPLE");
        System.out.println("-".repeat(50));
        System.out.println("Client tidak boleh dipaksa depend pada method yang tidak digunakan.\n");

        // ❌ BAD: Fat interface
        System.out.println("❌ BAD: Interface terlalu besar");
        System.out.println("   interface Worker {");
        System.out.println("       work();");
        System.out.println("       eat();");
        System.out.println("       sleep();");
        System.out.println("   }");
        System.out.println("   // Robot tidak perlu eat() dan sleep()!");

        // ✅ GOOD: Pecah interface
        System.out.println("\n✅ GOOD: Pecah interface kecil-kecil");
        System.out.println("   interface Workable { work(); }");
        System.out.println("   interface Eatable { eat(); }");
        System.out.println("   interface Sleepable { sleep(); }");
        System.out.println("   ");
        System.out.println("   class Human implements Workable, Eatable, Sleepable");
        System.out.println("   class Robot implements Workable  // Only what it needs");
    }

    // =========================================================================
    // D - DEPENDENCY INVERSION PRINCIPLE
    // =========================================================================

    public static void dependencyInversion() {
        System.out.println("\n\n📌 D - DEPENDENCY INVERSION PRINCIPLE");
        System.out.println("-".repeat(50));
        System.out.println("High-level modules tidak boleh depend pada low-level modules.");
        System.out.println("Keduanya harus depend pada abstraksi.\n");

        // ❌ BAD
        System.out.println("❌ BAD: High-level depends on low-level");
        System.out.println("   class NotificationService {");
        System.out.println("       private EmailSender email = new EmailSender();");
        System.out.println("       // Tight coupling! Tidak bisa ganti ke SMS");
        System.out.println("   }");

        // ✅ GOOD
        System.out.println("\n✅ GOOD: Depend on abstraction");

        MessageSender emailSender = new EmailSender2();
        MessageSender smsSender = new SmsSender();

        NotificationService service = new NotificationService(emailSender);
        service.notify("Hello via Email!");

        service = new NotificationService(smsSender);
        service.notify("Hello via SMS!");
    }
}

// =============================================================================
// SUPPORTING CLASSES
// =============================================================================

// Open/Closed Principle
interface Shape {
    double area();
}

class Circle implements Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    private double width, height;

    Rectangle(double w, double h) {
        width = w;
        height = h;
    }

    @Override
    public double area() {
        return width * height;
    }
}

// Liskov Substitution
abstract class Bird {
    abstract void move();
}

class Sparrow extends Bird {
    @Override
    void move() {
        System.out.println("Flying...");
    }
}

class Penguin extends Bird {
    @Override
    void move() {
        System.out.println("Swimming...");
    }
}

// Dependency Inversion
interface MessageSender {
    void send(String message);
}

class EmailSender2 implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("   Email sent: " + message);
    }
}

class SmsSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("   SMS sent: " + message);
    }
}

class NotificationService {
    private MessageSender sender;

    NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    void notify(String message) {
        sender.send(message);
    }
}
