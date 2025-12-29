class MyThread extends Thread{
    public void run(){
        for (int i = 0; i < 10; i++) {
        try{
        System.out.println(Thread.currentThread().getName() + " is Alive!");
        Thread.sleep(500);
        }catch(InterruptedException e){
            System.out.println(Thread.currentThread().getName() + " is Interrupted!");
            return;
        }
        }
    }
}
class MyRunnable implements Runnable{
    public void run(){
        for (int i = 0; i < 10; i++) {
        try{
        System.out.println(Thread.currentThread().getName() + " is Executing!");
        Thread.sleep(300);
        }catch(InterruptedException e){
            System.out.println(Thread.currentThread().getName() + " is Interrupted!");
            return;
        }
        }
    }
}
public class ThreadCreatorApp{
public static void main(String[] args) {
    MyThread t1 = new MyThread();
     MyRunnable runThread = new MyRunnable();
        Thread t2 = new Thread(runThread);
    t1.start();
    t2.start();
    }
}   