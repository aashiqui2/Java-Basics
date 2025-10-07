interface A {
    void disp();
}

public class Main {
    public static void main(String[] args) {
        // A obj=new A(); //? cannot be instantiated Because it is Interface

        //?  Using anonymous class Implement Abstarct method -> disp()
        // A obj = new A() {
        //     public void disp() {
        //         System.out.println("display");
        //     }
        // };

        // ! lambda expression-> when there is only one method in the functional
        // interface we can do like this ()->
        A obj = () -> {System.out.println("display");};
        obj.disp();
    }
}
