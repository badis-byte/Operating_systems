public class MonitorCounter {

    public static void main(String[] args) {
        SharedCounter monitor = new SharedCounter();
        Thread[] threads = new Thread[6];

        for (int i = 0; i < 6; i++) {
            int id = i + 1;
            if (id % 2 == 0) { // Even: increment
                threads[i] = new Thread(new IncrementTask(monitor), "T" + id);
            } else { // Odd: decrement
                threads[i] = new Thread(new DecrementTask(monitor), "T" + id);
            }
            threads[i].start();
        }

        // Join threads
        for (int i = 0; i < 6; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Print final value
        System.out.println("Final counter value: " + monitor.getValue());
    }
}

// Monitor class
class SharedCounter {
    private int counter = 0;

    public synchronized void increment() throws InterruptedException {
        for (int i = 0; i < 1000; i++) {
            while (counter == 7) {
                wait(); // wait if counter is already at max
            }
            counter++;
            System.out.println(Thread.currentThread().getName() + " incremented: " + counter);
            notifyAll(); // notify other waiting threads
        }
    }

    public synchronized void decrement() throws InterruptedException {
        for (int i = 0; i < 1000; i++) {
            while (counter == 0) {
                wait(); // wait if counter is already at min
            }
            counter--;
            System.out.println(Thread.currentThread().getName() + " decremented: " + counter);
            notifyAll(); // notify other waiting threads
        }
    }

    public synchronized int getValue() {
        return counter;
    }
}

// Task classes
class IncrementTask implements Runnable {
    private final SharedCounter counter;

    public IncrementTask(SharedCounter counter) {
        this.counter = counter;
    }

    public void run() {
        try {
            counter.increment();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class DecrementTask implements Runnable {
    private final SharedCounter counter;

    public DecrementTask(SharedCounter counter) {
        this.counter = counter;
    }

    public void run() {
        try {
            counter.decrement();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
