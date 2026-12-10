package Shopping_cart;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Product> products =
        new ArrayList<Product>();

    static Customer customer;
    static Cart cart;
    static Discount activeDiscount;
    static Order lastOrder;

    // Display available products
    public static void displayProducts() {

        System.out.println("\n====== AVAILABLE PRODUCTS ======");

        for (Product p : products) {
            p.displayProduct();
            System.out.println("-----------------------");
        }
    }

    // Find product using ID
    public static Product findProduct(int id) {

        for (Product p : products) {

            if (p.getProductId() == id) {
                return p;
            }
        }

        return null;
    }

    // Add product to cart
    public static void addToCart() {

        displayProducts();

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product p = findProduct(id);

        if (p == null) {
            throw new IllegalArgumentException(
                "Product not found");
        }

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        cart.addProduct(p, quantity);

        System.out.println("Product added successfully!");
    }

    // Remove product from cart
    public static void removeFromCart() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        cart.removeProduct(id);

        System.out.println("Product removed successfully!");
    }

    // Update quantity
    public static void updateCart() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Quantity: ");
        int quantity = sc.nextInt();

        cart.updateQuantity(id, quantity);

        System.out.println("Quantity updated successfully!");
    }

    // Apply discount coupon
    public static void applyCoupon() {

        System.out.println("\n===== AVAILABLE COUPONS =====");
        System.out.println("SAVE10  - Get 10% Discount");
        System.out.println("FLAT200 - Get Rs.200 Discount");
        System.out.println("=============================");

        System.out.print("Enter Coupon Code: ");
        String code = sc.next().toUpperCase();

        if (code.equals("SAVE10")) {

            activeDiscount =
                new PercentageDiscount("SAVE10", 10);

            System.out.println("10% Discount Applied!");

        } else if (code.equals("FLAT200")) {

            activeDiscount =
                new FlatDiscount("FLAT200", 200);

            System.out.println("Rs.200 Discount Applied!");

        } else {

            throw new IllegalArgumentException(
                "Invalid Coupon Code");
        }
    }
    // Checkout
    public static void checkout() {

        Order order = new Order(
            101, customer, cart, activeDiscount);

        System.out.println("\n====== PAYMENT METHODS ======");

        System.out.println("1. Card");
        System.out.println("2. UPI");
        System.out.println("3. Cash");

        System.out.print("Select Payment Method: ");

        int choice = sc.nextInt();

        Payment payment;
        PaymentMethod method;

        switch (choice) {

            case 1:
                payment = new CardPayment();
                method = PaymentMethod.CARD;
                break;

            case 2:
                payment = new UPIPayment();
                method = PaymentMethod.UPI;
                break;

            case 3:
                payment = new CashPayement();
                method = PaymentMethod.CASH;
                break;

            default:
                throw new IllegalArgumentException(
                    "Invalid Payment Selection");
        }

        order.processPayment(payment, method);

        lastOrder = order;

        order.generateSummary();

        if (order.getStatus() == OrderStatus.SUCCESS) {
            activeDiscount = null;
        }
    }

    // Main method
    public static void main(String[] args) {

        customer = new Customer(
            1, "Rahul", "rahul@gmail.com");

        cart = new Cart();

        // Adding sample products
        products.add(new Product(101, "Headphones", 1000, 10));
        products.add(new Product(102, "Mouse", 500, 20));
        products.add(new Product(103, "Keyboard", 1500, 15));
        products.add(new Product(104, "Monitor", 8000, 5));

        int choice = 0;

        do {

            System.out.println("\n================================");
            System.out.println("       ONLINE SHOPPING CART");
            System.out.println("================================");

            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. View Shopping Cart");
            System.out.println("6. Apply Discount Coupon");
            System.out.println("7. Checkout");
            System.out.println("8. View Order Summary");
            System.out.println("9. Exit");

            System.out.print("\nEnter your choice: ");

            try {

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        displayProducts();
                        break;

                    case 2:
                        addToCart();
                        break;

                    case 3:
                        removeFromCart();
                        break;

                    case 4:
                        updateCart();
                        break;

                    case 5:
                        cart.displayCart();
                        break;

                    case 6:
                        applyCoupon();
                        break;

                    case 7:
                        checkout();
                        break;

                    case 8:

                        if (lastOrder != null) {
                            lastOrder.generateSummary();
                        } else {
                            System.out.println(
                                "No order available.");
                        }

                        break;

                    case 9:
                        System.out.println(
                            "Thank you for shopping!");
                        break;

                    default:
                        System.out.println(
                            "Invalid menu choice.");
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                    "Please enter a valid number.");

                sc.nextLine();
            }

        } while (choice != 9);

        sc.close();
    }
}