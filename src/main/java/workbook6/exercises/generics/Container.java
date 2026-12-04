package workbook6.exercises.generics;

import java.util.ArrayList;
import java.util.List;

public class Container<T> {
    private List<T> items;

    public Container() {
        items = new ArrayList<>();
    }

    // TODO: Add method to add an item
    // TODO: Add method to get count
    // TODO: Add method to display all items

    public static void main(String[] args) {
        // Test with Strings
        Container<String> fruits = new Container<>();
        // fruits.add("Apple");
        // fruits.add("Banana");

        // Test with Integers
        Container<Integer> numbers = new Container<>();
        // numbers.add(1);
        // numbers.add(2);
    }
}