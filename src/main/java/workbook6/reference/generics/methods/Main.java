package workbook6.reference.generics.methods;

public class Main {
    public static void main(String[] args) {
        ShoppingCart<Product> cart = new ShoppingCart<>();
        cart.addItem(new FoodProduct("Sourdough Bread", 3.00), 2);
        cart.addItem(new FoodProduct("Organic Milk", 2.00), 3);
        cart.addItem(new FoodProduct("Pasta", 1.50), 4);

        System.out.println("Items in cart: " + cart.getItemCount());
        System.out.println("Total: €" + cart.getTotal());
    }
}

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}

class FoodProduct extends Product {
    public FoodProduct(String name, double price) {
        super(name, price);
    }
}

class ShoppingCart<T extends Product> {
    private java.util.List<CartItem<T>> items = new java.util.ArrayList<>();

    public void addItem(T product, int quantity) {
        items.add(new CartItem<>(product, quantity));
    }

    public int getItemCount() {
        return items.size();
    }

    public double getTotal() {
        double total = 0;
        for (CartItem<T> item : items) {
            total += item.getQuantity() * item.getProduct().getPrice();
        }
        return total;
    }
}

class CartItem<T extends Product> {
    private T product;
    private int quantity;

    public CartItem(T product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public T getProduct() { return product; }
    public int getQuantity() { return quantity; }
}
