import java.util.function.Function;

public class FunctionInterfaceDemo {
    public static void main(String[] args) {
         //! Anonymous inner class implmentation for abstarct method ->R apply(T t);
        //! <String,Integer>->input string  and return integer
        Function<String,Integer> f= new Function<>() {
            @Override
            public Integer apply(String s)
            {
              return s.length();
            }
        };
        System.out.println(f.apply("aashiqui"));

        //! Function Interafce-> Override Method -> R apply(T t); ->using lambda expression
        Function<String,Integer> f1=(name)->name.length();
        System.out.println(f1.apply("aashiqui"));

        Function<String,String> f2=(name)->name.substring(0,3);
        System.out.println(f2.apply("arunkumar"));

    }
}
