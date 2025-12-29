

class PriorityWorker implements Runnable{
    private String name;

    public PriorityWorker(String name) {
        this.name = name;
    }
    public void run(){
        long counter = 0;
        for(int i=0;i<1_000_000;i++){
            counter++;
            if (i % 100_000 == 0) {
            System.out.println("["+ name + "]" + "Current count: " + "[" +counter+"]");
        }
    }
        System.out.println("[" + name + "] finished. Total count: " + counter);
    }
}
public class ThreadPriority{
    public static void main(String[] args) {
        PriorityWorker LowPriorityWorker = new PriorityWorker("LowPriorityWorker");
        PriorityWorker NormalPriorityWorker = new PriorityWorker("NormalPriorityWorker");
        PriorityWorker HighPriorityWorker = new PriorityWorker("HighPriorityWorker");
        Thread t1 = new Thread(LowPriorityWorker);
        Thread t2 = new Thread(NormalPriorityWorker);
        Thread t3 = new Thread(HighPriorityWorker);
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException  e) {
            e.printStackTrace();
        }
    }
}