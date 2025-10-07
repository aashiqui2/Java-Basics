class Counter implements Runnable {
    int count;

    public void increment() {
        count++;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 1000; i++) {
            increment();
        }
    }
}

public class SyncDemo {
    public static void main(String[] args) throws Exception {
        Counter c = new Counter();
        // c.increment();
        // c.increment();
        // System.out.println(c.count);

        Thread t1 = new Thread(c);
        Thread t2 = new Thread(c);

        t1.start();
        t2.start();

        // Wait for thread completion before printing count
        t1.join();
        t2.join();

        // we cannot always get 2000 as result
        System.out.println(c.count);
        // Synchronized to prevent race condition
    }
}
