import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.List;
public class ConsumerInterfaceDemo2{
    public static void main(String[] args) {

        List<Integer> values=Arrays.asList(10,4,5,8,13);
        System.out.println(values);

        //! Enhanced forloop(external looping)
        for(Integer no:values)
        {
            System.out.print(no+" ");
        }
        System.out.println();

        //? Internal looping 
        //! from List Interface -> Iterable Interface -> default method (forEach(Consumer<? super T> action))
        values.forEach(elem->System.out.print(elem+" "));
        // shorthand for Lambda Expression
        values.forEach(System.out::println);

        //! for normal interface
        // Contract3 cc=new Contract3()
        // { 
        //     public void rule1()
        //     {
        //         System.out.println("hi");
        //     }
        // };


        //! for functional interface
        Contract3 cc=()->System.out.println("hi");
        cc.rule1();

        //! Using external class Implementation(Consumer_implment())
        // Consumer<Integer> cc=new Consumer_implment();
        // cc.accept(66);

        //! since it is a functional interface and consumer has a anonymous inner class
        // Consumer<Integer> cc=new Consumer<Integer>() {
        //     @Override
        //     public void accept(Integer no)
        //     {
        //         System.out.println("anonymous inner class "+no);
        //     }
        // };
        // cc.accept(66);

        //! We can apply lambda expression
        //! Definition fro accept method By lambda
        // Consumer<Integer> cc=(no)-> System.out.println(no);
        // cc.accept(66);

        //List<Integer> values=Arrays.asList(10,4,5,8,13);
        // values.forEach(cc);
        //values.forEach((no)-> System.out.println(no)); 
    }
}

@FunctionalInterface
interface Contract3 {
    public void rule1();
}
