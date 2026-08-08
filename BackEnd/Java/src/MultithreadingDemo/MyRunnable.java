package MultithreadingDemo;

public class MyRunnable implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            Thread t = Thread.currentThread(); // 獲取當前線程的對象
            System.out.println(t.getName() + "hello world" + i);
        }
    }
    
}
