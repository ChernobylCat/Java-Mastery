import java.time.LocalDateTime;
import java.util.*;

/**
 * E-COMMERCE ORDER PROCESSING SYSTEM
 * Sistem pemrosesan pesanan dengan catalog, cart, dan order queue.
 * 
 * DSA yang digunakan:
 * - Tree untuk kategori produk
 * - PriorityQueue untuk order processing
 * - HashMap untuk product dan inventory lookup
 */
public class ECommerceApp {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     E-COMMERCE ORDER SYSTEM              ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        ECommerceSystem shop = new ECommerceSystem("Java Mastery Shop");

        setupCatalog(shop);
        demonstrateOperations(shop);
    }

    private static void setupCatalog(ECommerceSystem shop) {
        // Setup category tree
        Category electronics = new Category("CAT1", "Electronics");
        Category phones = new Category("CAT1.1", "Phones");
        Category laptops = new Category("CAT1.2", "Laptops");
        electronics.addSubCategory(phones);
        electronics.addSubCategory(laptops);

        Category fashion = new Category("CAT2", "Fashion");
        Category shirts = new Category("CAT2.1", "Shirts");
        fashion.addSubCategory(shirts);

        shop.addCategory(electronics);
        shop.addCategory(fashion);

        // Add products
        shop.addProduct(new Product("P001", "iPhone 15", phones, 18000000, 10));
        shop.addProduct(new Product("P002", "Samsung Galaxy S24", phones, 15000000, 15));
        shop.addProduct(new Product("P003", "MacBook Pro", laptops, 35000000, 5));
        shop.addProduct(new Product("P004", "ThinkPad X1", laptops, 25000000, 8));
        shop.addProduct(new Product("P005", "Polo Shirt", shirts, 350000, 50));
        shop.addProduct(new Product("P006", "Formal Shirt", shirts, 450000, 30));

        // Add coupons
        shop.addCoupon(new Coupon("SAVE10", 10, 1000000));
        shop.addCoupon(new Coupon("NEWUSER", 15, 500000));
    }

    private static void demonstrateOperations(ECommerceSystem shop) {
        // Display catalog
        System.out.println("📦 PRODUCT CATALOG");
        System.out.println("-".repeat(60));
        shop.displayCatalog();

        // Create customers
        Customer customer1 = new Customer("C001", "Andi Pratama", CustomerType.PREMIUM);
        Customer customer2 = new Customer("C002", "Budi Santoso", CustomerType.REGULAR);

        // Shopping cart for customer1
        System.out.println("\n🛒 SHOPPING CART - " + customer1.getName());
        System.out.println("-".repeat(60));
        ShoppingCart cart1 = new ShoppingCart(customer1);
        cart1.addItem(shop.getProduct("P001"), 1);
        cart1.addItem(shop.getProduct("P005"), 2);
        cart1.displayCart();

        // Apply coupon
        System.out.println("\n🎫 APPLY COUPON");
        cart1.applyCoupon(shop.getCoupon("SAVE10"));
        System.out.printf("Total after discount: Rp %,.0f%n", cart1.calculateTotal());

        // Create orders
        System.out.println("\n📝 CREATE ORDERS");
        System.out.println("-".repeat(60));
        Order order1 = shop.createOrder(cart1);

        ShoppingCart cart2 = new ShoppingCart(customer2);
        cart2.addItem(shop.getProduct("P003"), 1);
        Order order2 = shop.createOrder(cart2);

        // Display order queue
        System.out.println("\n📋 ORDER QUEUE (by priority)");
        System.out.println("-".repeat(60));
        shop.displayOrderQueue();

        // Process orders
        System.out.println("\n⚙️ PROCESSING ORDERS");
        System.out.println("-".repeat(60));
        shop.processOrders();

        // Check inventory
        System.out.println("\n📊 INVENTORY STATUS");
        System.out.println("-".repeat(60));
        shop.displayInventory();

        // Order tracking
        System.out.println("\n🚚 ORDER TRACKING");
        System.out.println("-".repeat(60));
        shop.trackOrder(order1.getOrderId());
    }
}

// =============================================================================
// ENTITIES
// =============================================================================

enum CustomerType {
    REGULAR, PREMIUM, VIP
}

enum OrderStatus {
    PENDING, PROCESSING, SHIPPED, DELIVERED
}

// Category Tree structure
class Category {
    private String id;
    private String name;
    private List<Category> subCategories = new ArrayList<>();

    public Category(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Category> getSubCategories() {
        return subCategories;
    }

    public void addSubCategory(Category sub) {
        subCategories.add(sub);
    }

    public void display(int level) {
        System.out.println("  ".repeat(level) + "📁 " + name);
        subCategories.forEach(sub -> sub.display(level + 1));
    }
}

class Product {
    private String id;
    private String name;
    private Category category;
    private double price;
    private int stock;

    public Product(String id, String name, Category category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void reduceStock(int qty) {
        stock -= qty;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - Rp %,.0f (stock: %d)",
                id, name, price, stock);
    }
}

class Customer {
    private String id;
    private String name;
    private CustomerType type;

    public Customer(String id, String name, CustomerType type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public CustomerType getType() {
        return type;
    }

    public int getPriority() {
        return switch (type) {
            case VIP -> 1;
            case PREMIUM -> 2;
            case REGULAR -> 3;
        };
    }
}

class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%s x%d = Rp %,.0f",
                product.getName(), quantity, getSubtotal());
    }
}

class Coupon {
    private String code;
    private int discountPercent;
    private double minPurchase;

    public Coupon(String code, int discountPercent, double minPurchase) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.minPurchase = minPurchase;
    }

    public String getCode() {
        return code;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public double applyDiscount(double total) {
        if (total >= minPurchase) {
            return total * (1 - discountPercent / 100.0);
        }
        return total;
    }
}

class ShoppingCart {
    private Customer customer;
    private List<CartItem> items = new ArrayList<>();
    private Coupon coupon;

    public ShoppingCart(Customer customer) {
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void addItem(Product product, int qty) {
        if (product.getStock() >= qty) {
            items.add(new CartItem(product, qty));
            System.out.println("Added: " + product.getName() + " x" + qty);
        } else {
            System.out.println("❌ Not enough stock for " + product.getName());
        }
    }

    public void applyCoupon(Coupon coupon) {
        this.coupon = coupon;
        System.out.println("Coupon applied: " + coupon.getCode() +
                " (-" + coupon.getDiscountPercent() + "%)");
    }

    public double calculateTotal() {
        double total = items.stream().mapToDouble(CartItem::getSubtotal).sum();
        if (coupon != null) {
            total = coupon.applyDiscount(total);
        }
        return total;
    }

    public void displayCart() {
        System.out.println("Customer: " + customer.getName() +
                " (" + customer.getType() + ")");
        items.forEach(item -> System.out.println("  " + item));
        System.out.printf("Subtotal: Rp %,.0f%n", calculateTotal());
    }
}

class Order implements Comparable<Order> {
    private String orderId;
    private Customer customer;
    private List<CartItem> items;
    private double total;
    private OrderStatus status;
    private LocalDateTime orderTime;

    public Order(String orderId, ShoppingCart cart) {
        this.orderId = orderId;
        this.customer = cart.getCustomer();
        this.items = new ArrayList<>(cart.getItems());
        this.total = cart.calculateTotal();
        this.status = OrderStatus.PENDING;
        this.orderTime = LocalDateTime.now();
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    // Priority: VIP > Premium > Regular
    @Override
    public int compareTo(Order other) {
        return this.customer.getPriority() - other.customer.getPriority();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | %s | Rp %,.0f | %s",
                orderId, customer.getName(), customer.getType(), total, status);
    }
}

// =============================================================================
// E-COMMERCE SYSTEM
// =============================================================================

class ECommerceSystem {
    private String shopName;
    private List<Category> categories = new ArrayList<>();
    private Map<String, Product> products = new HashMap<>();
    private Map<String, Coupon> coupons = new HashMap<>();
    private PriorityQueue<Order> orderQueue = new PriorityQueue<>();
    private Map<String, Order> orders = new HashMap<>();
    private int orderCounter = 0;

    public ECommerceSystem(String shopName) {
        this.shopName = shopName;
    }

    // Category management
    public void addCategory(Category cat) {
        categories.add(cat);
    }

    // Product management
    public void addProduct(Product p) {
        products.put(p.getId(), p);
    }

    public Product getProduct(String id) {
        return products.get(id);
    }

    // Coupon management
    public void addCoupon(Coupon c) {
        coupons.put(c.getCode(), c);
    }

    public Coupon getCoupon(String code) {
        return coupons.get(code);
    }

    // Display catalog using tree structure
    public void displayCatalog() {
        System.out.println("🏪 " + shopName);
        categories.forEach(cat -> {
            cat.display(1);
            displayProductsByCategory(cat, 2);
        });
    }

    private void displayProductsByCategory(Category cat, int level) {
        products.values().stream()
                .filter(p -> p.getCategory().getId().startsWith(cat.getId()))
                .forEach(p -> System.out.println("  ".repeat(level) + "📦 " + p));

        cat.getSubCategories().forEach(sub -> displayProductsByCategory(sub, level));
    }

    // Order management with Priority Queue
    public Order createOrder(ShoppingCart cart) {
        String orderId = String.format("ORD%03d", ++orderCounter);
        Order order = new Order(orderId, cart);

        // Update inventory
        cart.getItems().forEach(item -> item.getProduct().reduceStock(item.getQuantity()));

        orderQueue.offer(order);
        orders.put(orderId, order);

        System.out.println("✅ Order created: " + order);
        return order;
    }

    public void displayOrderQueue() {
        PriorityQueue<Order> temp = new PriorityQueue<>(orderQueue);
        int i = 1;
        while (!temp.isEmpty()) {
            System.out.println(i++ + ". " + temp.poll());
        }
    }

    public void processOrders() {
        while (!orderQueue.isEmpty()) {
            Order order = orderQueue.poll();
            order.setStatus(OrderStatus.PROCESSING);
            System.out.println("Processing: " + order.getOrderId() +
                    " (" + order.getCustomer().getType() + " priority)");

            // Simulate processing
            order.setStatus(OrderStatus.SHIPPED);
            System.out.println("  → " + order.getOrderId() + " shipped!");
        }
    }

    public void displayInventory() {
        products.values().stream()
                .sorted(Comparator.comparing(Product::getStock))
                .forEach(p -> {
                    String status = p.getStock() < 5 ? "⚠️ LOW" : "✅";
                    System.out.printf("%s %s (stock: %d)%n", status, p.getName(), p.getStock());
                });
    }

    public void trackOrder(String orderId) {
        Order order = orders.get(orderId);
        if (order != null) {
            System.out.println("Order: " + orderId);
            System.out.println("Status: " + order.getStatus());
            System.out.println("Items:");
            order.getItems().forEach(item -> System.out.println("  - " + item));
        }
    }
}
