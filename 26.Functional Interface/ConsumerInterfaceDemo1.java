import java.util.ArrayList;
import java.util.function.Consumer;

public class ConsumerInterfaceDemo1 implements Consumer<Object> {
    public static void main(String[] args) {
        ArrayList<Object> al = new ArrayList<>();
        al.add(20);
        al.add(30);
        al.add(40);

        ConsumerInterfaceDemo1 demo = new ConsumerInterfaceDemo1();
        al.forEach(demo);
    }

    @Override
    public void accept(Object obj) {
        System.out.println("From accept(): " + obj);
    }
}
