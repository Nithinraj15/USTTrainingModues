class SharedCounter{
    private int count = 0;
    public synchronized void increment(){
        count ++;
    }
    public int getcount(){
        return count;
    }
}
class CounterTask implements Runnable{
    private SharedCounter counter;
    public CounterTask(SharedCounter counter){
        this.counter = counter;
}
public void run(){
    for (int i = 1; i < 10000; i++) {
       counter.increment(); 
    }
}
}
class Main{
    public static void main(String[] args) {
    SharedCounter s = new SharedCounter();
    Thread t1 = new Thread(new CounterTask(sharedCounter));
    Thread t2 = new Thread(new CounterTask(sharedCounter));
    Thread t3 = new Thread(new CounterTask(sharedCounter));
    Thread t4 = new Thread(new CounterTask(sharedCounter));
    Thread t5 = new Thread(new CounterTask(sharedCounter));
    t1.start();
    t2.start();
    t3.start();
    t4.start();
    t5.start();
    t1.join();
    t2.join();
    t3.join();
    t4.join();
    t5.join();
    System.out.println("Final count: " + sharedCounter.getCount());
}
}

