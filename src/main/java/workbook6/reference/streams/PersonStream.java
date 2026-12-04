package workbook6.reference.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return name + " (" + age + ") ";
    }
}

public class PersonStream {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 22),
                new Person("Diana", 28)
        );

        // Find people over 25, sort by age
        System.out.println("👤 People over 25 (sorted by age):");
        people.stream()
                .filter(p -> p.age > 25)
                .sorted((p1, p2) -> Integer.compare(p1.age, p2.age))
                .forEach(System.out::println);

        // Get list of names only
        List<String> names = people.stream()
                .map(p -> p.name)
                .collect(Collectors.toList());

        System.out.println("\n📝 All names: " + names);
    }
}
