class SharedResource {
    private int data;
    private boolean hasData = false; // Flag to check if data is available

    // Producer adds data
    public synchronized void produce(int value) throws InterruptedException {
        while (hasData) { // Wait if data is already produced but not consumed
            wait();
        }
        this.data = value;
        System.out.println("Produced: " + value);
        hasData = true;
        notify(); // Notify consumer that data is available
    }

    // Consumer consumes data
    public synchronized void consume() throws InterruptedException {
        while (!hasData) { // Wait if there is no data to consume
            wait();
        }
        System.out.println("Consumed: " + data);
        hasData = false;
        notify(); // Notify producer that data is consumed
    }
}

// Producer Thread
class Producer implements Runnable {
    SharedResource resource;

    Producer(SharedResource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                resource.produce(i);
                Thread.sleep(500); // Simulating some delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Consumer Thread
class Consumer implements Runnable {
    SharedResource resource;

    Consumer(SharedResource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                resource.consume();
                Thread.sleep(1000); // Simulating some delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


public class SyncITCExample {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Thread producerThread = new Thread(new Producer(resource));
        Thread consumerThread = new Thread(new Consumer(resource));

        producerThread.start();
        consumerThread.start();
    }
}
