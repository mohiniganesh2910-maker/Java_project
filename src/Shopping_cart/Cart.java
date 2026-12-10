package Shopping_cart;
import java.util.ArrayList;

public class Cart {

    private ArrayList<CartItem> items;

    public Cart() {
        items = new ArrayList<CartItem>();
    }

    // Add product to cart
    public void addProduct(Product product, int quantity) {

        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException(
                "Invalid product or quantity");
        }

        if (quantity > product.getStock()) {
            throw new IllegalArgumentException(
                "Insufficient stock");
        }

        for (CartItem item : items) {

            if (item.getProduct().getProductId()
                    == product.getProductId()) {

                int newQuantity = item.getQuantity() + quantity;

                if (newQuantity > product.getStock()) {
                    throw new IllegalArgumentException(
                        "Insufficient stock");
                }

                item.setQuantity(newQuantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
    }

    // Remove product from cart
    public void removeProduct(int productId) {

        for (int i = 0; i < items.size(); i++) {

            if (items.get(i).getProduct().getProductId()
                    == productId) {

                items.remove(i);
                return;
            }
        }

        throw new IllegalArgumentException(
            "Product not found in cart");
    }

    // Update product quantity
    public void updateQuantity(int productId, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be positive");
        }

        for (CartItem item : items) {

            if (item.getProduct().getProductId()
                    == productId) {

                if (quantity > item.getProduct().getStock()) {
                    throw new IllegalArgumentException(
                        "Insufficient stock");
                }

                item.setQuantity(quantity);
                return;
            }
        }

        throw new IllegalArgumentException(
            "Product not found in cart");
    }

    // Calculate subtotal
    public double calculateSubtotal() {

        double total = 0;

        for (CartItem item : items) {
            total = total + item.getTotal();
        }

        return total;
    }

    // Display cart
    public void displayCart() {

        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("========== SHOPPING CART ==========");

        for (CartItem item : items) {
            item.displayItem();
        }

        System.out.println("----------------------------");
        System.out.println(
            "Subtotal: Rs." + calculateSubtotal());
    }

    // Return cart items for order processing
    public ArrayList<CartItem> getItems() {
        return items;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Clear cart after successful checkout
    public void clearCart() {
        items.clear();
    }
}