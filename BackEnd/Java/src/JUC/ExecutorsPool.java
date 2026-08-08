package JUC;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorsPool {
    public static void main(String[] args) {
        // 創建線程池
        ExecutorService pool1 = Executors.newCachedThreadPool();
        ExecutorService pool2 = Executors.newFixedThreadPool(3);
        // 提交任務
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool2.submit(new MyRunnable());
        pool2.submit(new MyRunnable());
        pool2.submit(new MyRunnable());
        pool2.submit(new MyRunnable());
        pool2.submit(new MyRunnable());
        // 所有任務全部執行完畢,關閉線程池
        pool1.shutdown();
    }
}
