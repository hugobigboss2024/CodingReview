package JUC;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import MultithreadingDemo.MyRunnable;

public class ExecutorsPool1 {
    public static void main(String[] args) {
        ThreadPoolExecutor pool = new ThreadPoolExecutor(3, 6, 60,
             TimeUnit.SECONDS,
              new ArrayBlockingQueue<>(3),
               Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());   
        
        pool.submit(new MyRunnable());

        pool.shutdown();

        // 用java查cpu的數目
        int count = Runtime.getRuntime().availableProcessors();
        System.out.println("Runtime.getRuntime().availableProcessors() = " + count);
    }
}
