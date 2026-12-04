package workbook6.reference.genericsClass;

public class Box<T> {
    T value;

    public void set(T val) { value = val; }
    public T get() { return value; }

        //Use it
//    Box<String> b = new Box<>();
//    b.set("Java");
//    System.out.println(b.get());
}
