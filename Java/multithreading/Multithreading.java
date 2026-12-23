package multithreading;
//using thread class
class resultThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}
//using runnable interface
class resultRunnable implements Runnable {
    public void run() {
        System.out.println("Thread is running");
    }
}
public class Multithreading {
    public static void main(String[] args) {
        resultThread t1 = new resultThread();
        t1.start();
        resultRunnable r1 = new resultRunnable();
        Thread t2 = new Thread(r1);
        t2.start();
    }

    
}
