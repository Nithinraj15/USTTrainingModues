// SharedCounter class without synchronization to demonstrate race condition
class SharedCounter {
    private int count = 0;

    // Removed synchronized keyword, leading to race condition
    public void increment() {
        count++; // This operation is not atomic and can lead to lost updates
    }

    // Getter method to return the current count
    public int getCount() {
        return count;
    }
}

class CounterTask implements Runnable {
    private SharedCounter counter;

    public CounterTask(SharedCounter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        // Increment the counter 10,000 times
        for (int i = 1; i <= 10000; i++) {
            counter.increment();
        }
    }
}

class MainTask {
    public static void main(String[] args) {
        SharedCounter s = new SharedCounter();

        // Create and start 5 threads to perform the increment operation
        Thread t1 = new Thread(new CounterTask(s));
        Thread t2 = new Thread(new CounterTask(s));
        Thread t3 = new Thread(new CounterTask(s));
        Thread t4 = new Thread(new CounterTask(s));
        Thread t5 = new Thread(new CounterTask(s));

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        try {
            // Wait for all threads to finish
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
        } catch (InterruptedException e) {
            // Enhanced catch block for better error handling
            System.err.println("Thread was interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();  // Restore interrupt status
        }

        // Print the final count after all threads have finished
        System.out.println("Final count: " + s.getCount());
    }
}
