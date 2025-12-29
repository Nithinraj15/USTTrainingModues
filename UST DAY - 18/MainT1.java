class ExThread extends Thread{
    public void run(){
        System.out.println("Running in Extends class" + Thread.currentThread().getName());
    }
}
class RunThread implements Runnable{
    public void run(){
        System.out.println("Running in Runnable class" + Thread.currentThread().getName());
    }
}
public class MainT1{
public static void main(String[] args) {
    ExThread t1 = new ExThread();
     RunThread runThread = new RunThread();
        Thread t2 = new Thread(runThread);
    t1.start();
    t2.start();
    }
}   