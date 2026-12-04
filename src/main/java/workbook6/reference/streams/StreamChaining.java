package workbook6.reference.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamChaining {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList(
                "apple", "banana", "cherry", "avocado",
                "apricot", "blueberry", "kiwi"
        );

        // Get fruits starting with 'a', make uppercase, sort, collect
        List<String> result = fruits.stream()
                .filter(f -> f.startsWith("a"))    // Filter
                .map(String::toUpperCase)          // Transform
                .sorted()                           // Sort
                .collect(Collectors.toList());  // Collect

        System.out.println("🍎 Fruits starting with 'a':");
        result.forEach(f -> System.out.println("  - " + f));
    }
}
