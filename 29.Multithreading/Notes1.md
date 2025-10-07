### **What is Multithreading?**  
Multithreading is a feature of Java that allows multiple threads to run concurrently within a program. A **thread** is the smallest unit of a process that can execute independently.  

By using multiple threads, Java programs can perform multiple tasks at the same time, making them more efficient and responsive.

---

## **1. Why Use Multithreading?**
### ✅ **Advantages:**
1. **Better CPU Utilization:**  
   - Multiple threads share CPU resources efficiently.
2. **Faster Execution:**  
   - Tasks run concurrently instead of waiting in a queue.
3. **Responsive Applications:**  
   - Helps in UI applications (e.g., Android apps) where the main thread can handle UI while background threads process data.
4. **Simplifies Complex Tasks:**  
   - Suitable for handling tasks like file downloading, gaming, and parallel computations.

### ❌ **Disadvantages:**
1. **Complexity:**  
   - Synchronization issues can arise (race conditions, deadlocks, etc.).
2. **Overhead:**  
   - More threads mean more memory and CPU usage.
3. **Difficult Debugging:**  
   - Issues like deadlocks and inconsistent data states are hard to debug.

---

## **2. How to Create Threads in Java?**
Java provides two ways to create threads:

### **(A) Extending `Thread` Class**
```java
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread: " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();  // Starts the new thread
    }
}
```
### **(B) Implementing `Runnable` Interface**
```java
class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable: " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        t1.start();  // Starts the thread
    }
}
```
**Which one is better?**  
- **`Runnable` is preferred** when you need to extend another class, as Java does not support multiple inheritance.
- **`Thread` is simpler** for basic use cases.

---

## **3. Thread Lifecycle**
A thread in Java goes through multiple states:

1. **NEW** → Thread is created but not started.
2. **RUNNABLE** → Thread is started and ready to run.
3. **RUNNING** → JVM is executing the thread.
4. **BLOCKED/WAITING** → Thread is waiting (e.g., for I/O or lock).
5. **TERMINATED** → Thread has finished execution.

---

## **4. Thread Methods**
| Method | Description |
|--------|-------------|
| `start()` | Starts a new thread and calls `run()`. |
| `run()` | Defines the task for the thread. |
| `sleep(ms)` | Pauses thread execution for `ms` milliseconds. |
| `yield()` | Suggests the scheduler to give other threads a chance. |
| `join()` | Makes the current thread wait for another thread to finish. |

### **Example of `sleep()` and `join()`**
```java
class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread: " + i);
            try {
                Thread.sleep(500); // Sleep for 500ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();

        try {
            t1.join(); // Main thread waits until t1 finishes
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread finished!");
    }
}
```

---

## **5. Synchronization in Threads**
When multiple threads share a resource (e.g., a variable or file), it may lead to **race conditions**. Synchronization ensures only one thread accesses a resource at a time.

### **Example of Synchronization**
```java
class SharedResource {
    synchronized void printNumbers() { // Only one thread can access at a time
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class MyThread extends Thread {
    SharedResource sr;

    MyThread(SharedResource sr) {
        this.sr = sr;
    }

    public void run() {
        sr.printNumbers();
    }
}

public class Main {
    public static void main(String[] args) {
        SharedResource sr = new SharedResource();

        MyThread t1 = new MyThread(sr);
        MyThread t2 = new MyThread(sr);

        t1.start();
        t2.start();
    }
}
```
### **Output (without synchronization)**
```
1
1
2
2
3
3
4
4
5
5
```
### **Output (with `synchronized`)**
```
1
2
3
4
5
1
2
3
4
5
```
---

## **6. Deadlocks and Avoiding Them**
A **deadlock** occurs when two threads are waiting for each other to release a resource, causing a permanent block.

### **Deadlock Example**
```java
class Resource {
    synchronized void methodA(Resource r) {
        System.out.println(Thread.currentThread().getName() + " is in methodA");
        try { Thread.sleep(1000); } catch (Exception e) {}
        r.methodB(this); // Waiting for another resource
    }

    synchronized void methodB(Resource r) {
        System.out.println(Thread.currentThread().getName() + " is in methodB");
        try { Thread.sleep(1000); } catch (Exception e) {}
        r.methodA(this); // Waiting for another resource
    }
}

public class DeadlockExample {
    public static void main(String[] args) {
        Resource r1 = new Resource();
        Resource r2 = new Resource();

        Thread t1 = new Thread(() -> r1.methodA(r2));
        Thread t2 = new Thread(() -> r2.methodB(r1));

        t1.start();
        t2.start();
    }
}
```
### **How to Avoid Deadlocks?**
1. Always acquire locks in the same order.
2. Use **tryLock()** (from `java.util.concurrent.locks`).
3. Implement a timeout mechanism.

---

## **7. Thread Pools (`ExecutorService`)**
Creating too many threads can slow down performance. Instead, **thread pools** efficiently manage a fixed number of threads.

### **Example of Thread Pool**
```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task implements Runnable {
    public void run() {
        System.out.println("Executing task by: " + Thread.currentThread().getName());
    }
}

public class ThreadPoolExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3); // 3 threads in the pool

        for (int i = 1; i <= 5; i++) {
            executor.execute(new Task());
        }

        executor.shutdown();
    }
}
```

---

## **Conclusion**
- **Multithreading** improves performance by allowing multiple tasks to run simultaneously.
- **Synchronization** prevents race conditions.
- **Deadlocks** can occur but can be avoided using best practices.
- **Thread pools** help manage multiple threads efficiently.

