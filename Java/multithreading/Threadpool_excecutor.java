package multithreading;
import java.util.concurrent.*;
public class Threadpool_excecutor {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 10; i++) {
            final int roll_no = i;
            executor .execute(() -> {
                System.out.println("Generating report for roll no "+ roll_no);
            });
        }
        executor.shutdown();
    }
    
}
