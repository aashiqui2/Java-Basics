public class ChildThread extends Thread{
 
    @Override
    public void run(){
        for (int i = 1; i <=5; i++) {
            //! I'm willing to pause and let other equal-priority threads run(not garuntee)
            //Thread.yield();
            try{
                Thread.sleep(1000);
                System.out.println("Child Thread "+ i);    
            }
            catch(InterruptedException e){
                e.printStackTrace();
                System.out.println("My sleep got intrupted");
            }
            // System.out.println("Child Thread "+ i);    
        }
    }
    
  
}
