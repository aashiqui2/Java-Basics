public class ThreadCaller {
    public static void main(String[] args) throws InterruptedException{
        ChildThread ct = new ChildThread();
        System.out.println(ct.getState());
        ct.start();
        System.out.println(ct.getState());
        //! Executes your overridden run() like a normal method → runs in the current thread 
        //ct.run();
        //System.out.println(ct.getState());

        // you are starting a new thread
        // ct.start();// we cannot start a new thread multiple times.
        // ct.setPriority(1);
        //System.out.println(ct.getState());// after start it become runnables
        ct.join();

        // System.out.println(ct.getName());
        // ct.setName("Customer");
        // System.out.println(ct.getName());
        // System.out.println(ct.getId());//depreciated method
        // System.out.println(ct.getPriority());

        // AbcCaller ac=new AbcCaller();
        // ac.start();// we are starting new thread for AbcCaller

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main thread " + i);

        }
        System.out.println(ct.getState());// waiting/terminated or dead/runnable
    }

}
