import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class SupplierInterfaceDemo {
    public static void main(String[] args) {

        Supplier<String> supplier = () -> "Hello from Supplier!";
        System.out.println(supplier.get());

        Supplier<String> stringSupplier = () -> "Item_" + (int) (Math.random() * 100);

        List<String> items = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            items.add(stringSupplier.get());
        }

        items.forEach(item -> System.out.println(item));

        // ! Shortand for lambda expression
        items.forEach(System.out::println);
    }
}
