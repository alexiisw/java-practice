package workbook6.reference.streams;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class TerminalOps {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30);

        // Count
        long count = numbers.stream().count();
        System.out.println("Count: " + count);

        // Sum
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Sum: " + sum);

        // Average
        OptionalDouble avg = numbers.stream()
                .mapToInt(Integer::intValue)
                .average();
        System.out.println("Average: " + avg.orElse(0));

        // Max
        int max = numbers.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);
        System.out.println("Max: " + max);

        // Min
        int min = numbers.stream()
                .mapToInt(Integer::intValue)
                .min()
                .orElse(0);
        System.out.println("Min: " + min);
    }
}
