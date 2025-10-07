import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerInterfaceDemo {
    public static void main(String[] args) {
        List<Integer> values=Arrays.asList(10,4,5,8,13);

        //Consumer_implment ci=new Consumer_implment();
        //values.forEach(ci);

        Consumer<Integer> c=new Consumer<Integer>() {
            @Override
            public void accept(Integer no)
            {
                System.out.println(no);
            }
        };

        values.forEach(c);
        
    }
}
