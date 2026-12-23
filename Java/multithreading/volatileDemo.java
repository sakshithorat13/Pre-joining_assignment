package multithreading;
class resultTask extends Thread{
    volatile boolean running = true;
    public void run(){
        while(running){

        }
        System.out.println("Stopped");
    }
}
public class volatileDemo {
    public static void main(String[] args) throws InterruptedException {
        resultTask t1 = new resultTask();
        t1.start();
        Thread.sleep(1000);
        t1.running = false;
        System.out.println("Stopp signl sent");
        t1.join();
    }
}