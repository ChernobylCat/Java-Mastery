package com.javamastery.fundamentals.oop;

/**
 * OOP CONCEPTS DI JAVA
 * Object-Oriented Programming: Classes, Objects, Inheritance,
 * Polymorphism, Encapsulation, dan Abstraction.
 */
public class OOPConcepts {

    public static void main(String[] args) {
        System.out.println("=== OOP CONCEPTS ===\n");

        demonstrateClassesAndObjects();
        demonstrateEncapsulation();
        demonstrateInheritance();
        demonstratePolymorphism();
        demonstrateAbstraction();
    }

    public static void demonstrateClassesAndObjects() {
        System.out.println("📦 CLASSES & OBJECTS");
        System.out.println("-".repeat(40));

        // Membuat object dari class
        Mobil mobil1 = new Mobil("Toyota", "Avanza", 2023);
        Mobil mobil2 = new Mobil("Honda", "Jazz", 2022);

        mobil1.displayInfo();
        mobil2.displayInfo();

        mobil1.startEngine();
        mobil1.accelerate(60);
        mobil1.brake();
    }

    public static void demonstrateEncapsulation() {
        System.out.println("\n🔒 ENCAPSULATION");
        System.out.println("-".repeat(40));

        BankAccount account = new BankAccount("123456", "Budi");
        account.deposit(1000000);
        account.withdraw(300000);
        account.displayBalance();

        // Tidak bisa akses langsung: account.balance (private)
        // Harus melalui getter: account.getBalance()
    }

    public static void demonstrateInheritance() {
        System.out.println("\n🔗 INHERITANCE");
        System.out.println("-".repeat(40));

        Dog dog = new Dog("Buddy", 3);
        Cat cat = new Cat("Whiskers", 2);

        dog.displayInfo();
        dog.makeSound();
        dog.fetch();

        cat.displayInfo();
        cat.makeSound();
        cat.scratch();
    }

    public static void demonstratePolymorphism() {
        System.out.println("\n🎭 POLYMORPHISM");
        System.out.println("-".repeat(40));

        // Polymorphism: satu interface, banyak implementasi
        Animal[] animals = {
                new Dog("Max", 4),
                new Cat("Luna", 1),
                new Dog("Rocky", 2)
        };

        System.out.println("Semua hewan bersuara:");
        for (Animal animal : animals) {
            System.out.print("  ");
            animal.makeSound(); // method yang dipanggil tergantung tipe actual
        }

        // Method overloading (compile-time polymorphism)
        Calculator calc = new Calculator();
        System.out.println("\nMethod Overloading:");
        System.out.println("  add(5, 3) = " + calc.add(5, 3));
        System.out.println("  add(5, 3, 2) = " + calc.add(5, 3, 2));
        System.out.println("  add(5.5, 3.2) = " + calc.add(5.5, 3.2));
    }

    public static void demonstrateAbstraction() {
        System.out.println("\n🎨 ABSTRACTION");
        System.out.println("-".repeat(40));

        // Abstract class
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println("Circle: area = " + circle.calculateArea());
        System.out.println("Rectangle: area = " + rectangle.calculateArea());

        // Interface
        Drawable[] drawables = { circle, rectangle };
        for (Drawable d : drawables) {
            d.draw();
        }
    }
}

// =============================================================================
// SUPPORTING CLASSES
// =============================================================================

// Basic class
class Mobil {
    // Fields (properties)
    private String brand;
    private String model;
    private int year;
    private int speed = 0;

    // Constructor
    public Mobil(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Methods
    public void displayInfo() {
        System.out.println(brand + " " + model + " (" + year + ")");
    }

    public void startEngine() {
        System.out.println("Engine started!");
    }

    public void accelerate(int increase) {
        speed += increase;
        System.out.println("Speed: " + speed + " km/h");
    }

    public void brake() {
        speed = 0;
        System.out.println("Stopped.");
    }
}

// Encapsulation example
class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance; // private - tidak bisa diakses langsung

    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0;
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Public methods untuk mengontrol akses
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit: Rp " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw: Rp " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void displayBalance() {
        System.out.println("Balance: Rp " + balance);
    }
}

// Inheritance - Base class
class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println(name + " (" + age + " years old)");
    }

    public void makeSound() {
        System.out.println("Some sound...");
    }
}

// Inheritance - Derived classes
class Dog extends Animal {
    public Dog(String name, int age) {
        super(name, age); // call parent constructor
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Woof! Woof!");
    }

    public void fetch() {
        System.out.println(name + " is fetching the ball!");
    }
}

class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Meow!");
    }

    public void scratch() {
        System.out.println(name + " is scratching!");
    }
}

// Method overloading
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }
}

// Abstraction - Interface
interface Drawable {
    void draw();
}

// Abstraction - Abstract class
abstract class Shape implements Drawable {
    protected String color = "Black";

    public abstract double calculateArea();

    @Override
    public void draw() {
        System.out.println("Drawing " + getClass().getSimpleName());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}
