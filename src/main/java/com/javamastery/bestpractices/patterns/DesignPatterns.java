package com.javamastery.bestpractices.patterns;

import java.util.*;

/**
 * DESIGN PATTERNS
 * Pola desain umum untuk memecahkan masalah software.
 */
public class DesignPatterns {

    public static void main(String[] args) {
        System.out.println("=== DESIGN PATTERNS ===\n");

        // Creational
        singletonDemo();
        factoryDemo();
        builderDemo();

        // Structural
        adapterDemo();
        decoratorDemo();

        // Behavioral
        observerDemo();
        strategyDemo();
    }

    // =========================================================================
    // CREATIONAL PATTERNS
    // =========================================================================

    public static void singletonDemo() {
        System.out.println("🏗️ SINGLETON PATTERN");
        System.out.println("-".repeat(40));
        System.out.println("Memastikan hanya ada SATU instance dari class.\n");

        Database db1 = Database.getInstance();
        Database db2 = Database.getInstance();

        System.out.println("db1 == db2 ? " + (db1 == db2));
        db1.query("SELECT * FROM users");
    }

    public static void factoryDemo() {
        System.out.println("\n\n🏗️ FACTORY PATTERN");
        System.out.println("-".repeat(40));
        System.out.println("Membuat objek tanpa specify exact class.\n");

        Vehicle car = VehicleFactory.create("car");
        Vehicle bike = VehicleFactory.create("bike");

        car.drive();
        bike.drive();
    }

    public static void builderDemo() {
        System.out.println("\n\n🏗️ BUILDER PATTERN");
        System.out.println("-".repeat(40));
        System.out.println("Membangun objek kompleks step-by-step.\n");

        User user = new User.Builder("john@email.com")
                .name("John Doe")
                .age(25)
                .phone("081234567890")
                .build();

        System.out.println(user);
    }

    // =========================================================================
    // STRUCTURAL PATTERNS
    // =========================================================================

    public static void adapterDemo() {
        System.out.println("\n\n🔌 ADAPTER PATTERN");
        System.out.println("-".repeat(40));
        System.out.println("Mengubah interface class agar kompatibel.\n");

        // Legacy system returns XML
        LegacyXmlData legacy = new LegacyXmlData();

        // Modern system needs JSON
        JsonData adapter = new XmlToJsonAdapter(legacy);

        System.out.println("Original XML: " + legacy.getXml());
        System.out.println("Adapted JSON: " + adapter.getJson());
    }

    public static void decoratorDemo() {
        System.out.println("\n\n🎨 DECORATOR PATTERN");
        System.out.println("-".repeat(40));
        System.out.println("Menambah behavior tanpa modifikasi class.\n");

        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " = Rp" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " = Rp" + coffee.getCost());

        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " = Rp" + coffee.getCost());
    }

    // =========================================================================
    // BEHAVIORAL PATTERNS
    // =========================================================================

    public static void observerDemo() {
        System.out.println("\n\n👁️ OBSERVER PATTERN");
        System.out.println("-".repeat(40));
        System.out.println("Notifikasi otomatis saat state berubah.\n");

        NewsAgency agency = new NewsAgency();

        agency.subscribe(news -> System.out.println("  Channel 1: " + news));
        agency.subscribe(news -> System.out.println("  Channel 2: " + news));

        agency.publishNews("Breaking: Design Patterns are awesome!");
    }

    public static void strategyDemo() {
        System.out.println("\n\n🎯 STRATEGY PATTERN");
        System.out.println("-".repeat(40));
        System.out.println("Mengganti algoritma secara runtime.\n");

        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Item 1", 100000);
        cart.addItem("Item 2", 50000);

        // Pay with credit card
        cart.pay(new CreditCardPayment("1234-5678-9012-3456"));

        // Pay with PayPal
        cart.pay(new PayPalPayment("user@email.com"));
    }
}

// =============================================================================
// PATTERN IMPLEMENTATIONS
// =============================================================================

// SINGLETON
class Database {
    private static Database instance;

    private Database() {
        System.out.println("Database connection created");
    }

    public static synchronized Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Executing: " + sql);
    }
}

// FACTORY
interface Vehicle {
    void drive();
}

class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a car 🚗");
    }
}

class Bike implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Riding a bike 🚲");
    }
}

class VehicleFactory {
    public static Vehicle create(String type) {
        return switch (type.toLowerCase()) {
            case "car" -> new Car();
            case "bike" -> new Bike();
            default -> throw new IllegalArgumentException("Unknown: " + type);
        };
    }
}

// BUILDER
class User {
    private final String email;
    private final String name;
    private final int age;
    private final String phone;

    private User(Builder builder) {
        this.email = builder.email;
        this.name = builder.name;
        this.age = builder.age;
        this.phone = builder.phone;
    }

    @Override
    public String toString() {
        return "User{email='" + email + "', name='" + name +
                "', age=" + age + ", phone='" + phone + "'}";
    }

    static class Builder {
        private final String email; // required
        private String name = "";
        private int age = 0;
        private String phone = "";

        public Builder(String email) {
            this.email = email;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}

// ADAPTER
class LegacyXmlData {
    public String getXml() {
        return "<data><name>John</name></data>";
    }
}

interface JsonData {
    String getJson();
}

class XmlToJsonAdapter implements JsonData {
    private LegacyXmlData legacy;

    public XmlToJsonAdapter(LegacyXmlData legacy) {
        this.legacy = legacy;
    }

    @Override
    public String getJson() {
        // Simple conversion
        return "{\"name\": \"John\"}";
    }
}

// DECORATOR
interface Coffee {
    String getDescription();

    int getCost();
}

class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Coffee";
    }

    @Override
    public int getCost() {
        return 15000;
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Milk";
    }

    @Override
    public int getCost() {
        return coffee.getCost() + 5000;
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Sugar";
    }

    @Override
    public int getCost() {
        return coffee.getCost() + 2000;
    }
}

// OBSERVER
interface NewsSubscriber {
    void update(String news);
}

class NewsAgency {
    private List<NewsSubscriber> subscribers = new ArrayList<>();

    public void subscribe(NewsSubscriber sub) {
        subscribers.add(sub);
    }

    public void unsubscribe(NewsSubscriber sub) {
        subscribers.remove(sub);
    }

    public void publishNews(String news) {
        System.out.println("Publishing: " + news);
        subscribers.forEach(s -> s.update(news));
    }
}

// STRATEGY
interface PaymentStrategy {
    void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paid Rp" + amount + " with Credit Card: " + cardNumber);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paid Rp" + amount + " with PayPal: " + email);
    }
}

class ShoppingCart {
    private List<int[]> items = new ArrayList<>(); // [name hash, price]

    public void addItem(String name, int price) {
        items.add(new int[] { name.hashCode(), price });
    }

    public int getTotal() {
        return items.stream().mapToInt(i -> i[1]).sum();
    }

    public void pay(PaymentStrategy strategy) {
        strategy.pay(getTotal());
    }
}
