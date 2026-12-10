package Shopping_cart;

public class Product {

    private int productId;
    private String name;
    private double price;
    private int stock;

    public Product(int productId, String name,
                   double price, int stock) {

        if (price < 0 || stock < 0) {
            throw new IllegalArgumentException(
                "Price and stock cannot be negative");
        }

        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setPrice(double price) {

        if (price < 0) {
            throw new IllegalArgumentException(
                "Invalid price");
        }

        this.price = price;
    }

    public void setStock(int stock) {

        if (stock < 0) {
            throw new IllegalArgumentException(
                "Invalid stock");
        }

        this.stock = stock;
    }

    public void displayProduct() {

        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: Rs." + price);
        System.out.println("Available Stock: " + stock);
    }
}