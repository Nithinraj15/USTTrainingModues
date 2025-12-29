class WorkerThread extends Thread{
    private String name;

    public WorkerThread(String name) {
        this.name = name;
    }
    public void run(){
        System.out.println("Thread has been started " + name);
        for (int i = 1; i < 3; i++){
            System.out.println(name + " is performing part " + i + " of 3");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if(i==2 && name.equals("Processor A")){
                System.out.println(name + " is Yielding");
                Thread.yield();
            }
        }
        System.out.println(name + " has Finished");   
        }
    }
public class SleepYieldJoin{
    public static void main(String[] args) {
        WorkerThread A = new WorkerThread("Processor A");
        WorkerThread B = new WorkerThread("Processor B");
        WorkerThread C = new WorkerThread("Processor C");
        Thread t1 = new Thread(A);
        Thread t2 = new Thread(B);
        Thread t3 = new Thread(C);
        t1.start();
        t2.start();
        t3.start();
        try{
        System.out.println("Main thread waiting for Processor A...");
        t1.join();
        System.out.println("Processor A has finished.");
        System.out.println("Main thread waiting for Processor B...");
        t2.join(); 
        System.out.println("Processor B has finished.");
        System.out.println("The Main Thread is now waiting for sleep 2sec");
        Thread.sleep(2000);
        System.out.println("The Thread Sleeping is Finished");
         System.out.println("All critical processors (A and B) have finished, and the main thread is continuing.");
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}