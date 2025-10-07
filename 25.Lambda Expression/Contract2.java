@FunctionalInterface
public interface Contract2 {

    //! Contract2 is not a functional interface multiple non-overriding abstract methods found in interface Contract2
    // public void rule2();
    // public void add(int no1,int no2);
    // public int add(int no1,int no2);
    // public void rule5();

    //? functional interface has only one abstract method
    public void add(int no1,int no2);

    public static void rule3(){
        System.out.println("i am a static method");
    }
    public default void rule4(){
        System.out.println("i am a default method")
    }
}
