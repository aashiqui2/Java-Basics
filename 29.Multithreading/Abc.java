public class Abc extends Thread{
    public static void main(String[] args) {
        Abc abc=new Abc();
        abc.start();
    }
    public void start(){
        run();
    }
    public void run(){
        System.out.println("Child class ABC");  
    }
}