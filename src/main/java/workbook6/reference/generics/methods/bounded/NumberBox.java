package workbook6.reference.generics.methods.bounded;

public class NumberBox<T extends Number> {

    private T number;

    public NumberBox(T number) {
        this.number = number;
    }

    public double getDoubleValue() {
        return number.doubleValue(); // Works because T extends Number
    }

    public static void main(String[] args) {
        NumberBox<Integer> intBox = new NumberBox<>(42);
        NumberBox<Double> doubleBox = new NumberBox<>(3.14);

        System.out.println(intBox.getDoubleValue());    // 42.0
        System.out.println(doubleBox.getDoubleValue()); // 3.14

        // NumberBox<String> won't compile! ✅ Type safety
    }
}
