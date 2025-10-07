class Hi extends Thread{
    public void run(){
        for (int i = 1; i <=5; i++) {
            System.out.println("Hi");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
                System.out.println("hi sleep interupted");
            }
        }
    }
}
class Hello  extends Thread{
    public void run(){
        for (int i = 1; i <=5; i++) {
            System.out.println("Hello");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // e.printStackTrace();
                System.out.println("hello sleep interupted");
            }
        }
    }
}

public class ThreadDemo{
    public static void main(String[] args) {
        Hi obj=new Hi();
        Hello obj1=new Hello();
        obj.start();
        obj.interrupt();
        obj1.start();
        obj1.interrupt();
        // obj.run();
        // obj1.run();
        
    }
}
