package workbook6.reference.generics.methods;

public class ArrayUtils {

    // Generic method to print any type of array
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    // Generic method to swap elements
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 5};
        String[] words = {"Java", "is", "awesome"};

        printArray(numbers); // Works with Integer[]
        printArray(words);   // Works with String[]

        swap(numbers, 0, 4);
        printArray(numbers); // 5 2 3 4 1
    }
}
