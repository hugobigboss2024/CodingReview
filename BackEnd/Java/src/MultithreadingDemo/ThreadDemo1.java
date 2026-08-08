package MultithreadingDemo;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class ThreadDemo1 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // Thread
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t1.setName("one: ");
        t2.setName("two: ");
        t3.setName("three: ");
        
        // 開始線程 
        t1.start();       
        t2.start(); 
        t3.start(); 

        // Runnable
        MyRunnable mr = new MyRunnable();
        Thread t4 = new Thread(mr);
        Thread t5 = new Thread(mr);

        t4.setName("R1 ");
        t5.setName("R2 ");

        t4.start();
        t5.start();

        // Callable & Future
        MyCallable mc = new MyCallable();
        FutureTask<Integer> ft = new FutureTask<>(mc);
        Thread t6 = new Thread(ft);
        t6.start();
        Integer result = ft.get();
        System.out.println("Callable & Future : " + result);
    }
}
