class NewRunnableThread implements Runnable {
    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " is running!");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
public class ThreadStates {
    public static void main(String[] args) throws InterruptedException {
        NewRunnableThread runnableTask = new NewRunnableThread();
        Thread thread1 = new Thread(runnableTask);
        System.out.println("Thread1 state before start: " + thread1.getState());
        thread1.start();
        System.out.println("Thread1 state after start: " + thread1.getState());
        thread1.join();  
        System.out.println("Thread1 state after termination: " + thread1.getState());
    }
}

class BlockedThread1 implements Runnable{
    private final Object lock;

    public BlockedThread1(Object lock) {
        this.lock = lock;
    }
    public void run(){
        synchronized (lock) {
        try {
            System.out.println(Thread.currentThread().getName() + " is trying to Lock");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " is Locked");
            }
        }
    }
}
class BlockedThread2 implements Runnable{
    private final Object lock;

    public BlockedThread2(Object lock) {
        this.lock = lock;
    }
    public void run(){
        System.out.println(Thread.currentThread().getName() + " is trying to Lock");
        
        synchronized (lock) {
            System.out.println(Thread.currentThread().getName() + " is Locked");
        }
    }
}
public class BlockedStatesMain{
    public static void main(String[] args) throws InterruptedException {
        Object lock = new Object();
        BlockedThread1 b1 = new BlockedThread1(lock);
        Thread t1 = new Thread(b1);
        BlockedThread2 b2 = new BlockedThread2(lock);
        Thread t2 = new Thread(b2);
        t1.start();
        Thread.sleep(100);
         System.out.println("Thread2 state (should be BLOCKED): " + t2.getState());
        
        t2.start();
        
        t1.join();
        t2.join();
    }
}