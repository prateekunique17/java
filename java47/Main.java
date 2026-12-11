public class Main {
    private static final class Box<T> {
        private T value;

        void set(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    private static <T> void printTwice(T value) {
        System.out.println(value);
        System.out.println(value);
    }

    public static void main(String[] args) {
        Box<String> box = new Box<>();
        box.set("Hello");
        System.out.println("Box contains: " + box.get());
        printTwice("Generics work with different types.");
    }
}
