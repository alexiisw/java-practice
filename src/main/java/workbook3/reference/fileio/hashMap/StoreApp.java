package workbook3.reference.fileio.hashMap;

import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;

public class StoreApp {
    // the key is the product id, the value is a Product object
    // note: keys must be objects, so use Integer instead of int
    static HashMap<Integer, Product> inventory = new HashMap<Integer, Product>();

    public static void main(String[] args) {
        loadInventory();

        Scanner scanner = new Scanner(System.in);
        System.out.print("What item # are you interested in? ");
        int id = scanner.nextInt();

        Product matchedProduct = inventory.get(id);
        if (matchedProduct == null) {
            System.out.println("We don't carry that product");
            return;
        }
        System.out.printf(Locale.US, "We carry %s and the price is $%.2f%n",
                matchedProduct.getName(), matchedProduct.getPrice());
    }

    public static void loadInventory() {
        inventory.put(4567, new Product(4567, "10' 2x4 (grade B)", 9.99f));
        inventory.put(1234, new Product(1234, "Hammer", 19.49f));
        inventory.put(2345, new Product(2345, "Box of nails", 9.29f));
    }
}

class Product {
    private int id;
    private String name;
    private float price;

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return this.id; }
    public String getName() { return this.name; }
    public float getPrice() { return this.price; }
}

