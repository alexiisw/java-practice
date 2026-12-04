package workbook6.exercises.productFilter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ProductChallenge {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("laptop", 899.99),
                new Product("mouse", 25.50),
                new Product("keyboard", 45.00),
                new Product("monitor", 199.99),
                new Product("usb cable", 9.99)
        );

        // TODO: Filter products under $50
        // TODO: Map to uppercase names
        // TODO: Collect to list
        // TODO: Print the result
    }
}
