package MultithreadingDemo;

public class ThreadDemo2 {
    public static void main(String[] args) throws InterruptedException {
        // 成員方法
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        // String getName() 返回此線程的名稱
        t1.start(); // Thread-0
        t2.start(); // Thread-1

        // void setName(String name) 設置線程的名稱
        t1.setName("t1: ");
        MyThread t3 = new MyThread("t3: "); // 用構造方法

        // static Thread currentThread() 獲取當前線程的對象
        Thread t = Thread.currentThread(); // 那條線程執行到這個方法,這時獲取到的就是那條線程的對象
        System.out.println(t.getName());

        // static void sleep(long time) 讓線程休眠指定的時間,單位為毫秒
        Thread.sleep(5000);

        // setPrioity(int newPriority) 設置線程的優先級
        MyRunnable mr = new MyRunnable();
        Thread t4 = new Thread(mr, "newPriority T4 : ");
        Thread t5 = new Thread(mr, "newPriority T5 : ");       
        t5.setPriority(10);
        t4.setPriority(1);
        t4.start();
        t5.start();

        // final int getPriority() 獲取線程的優先級
        System.out.print(t4.getPriority()); // 5
        System.out.println(t5.getPriority()); // 5

        // void setDaemon(boolean) 設置為守衛線程
        MyThread t6 = new MyThread();
        t6.setName("t6: ");
        t6.setDaemon(true);
        t6.start();

        // public static void yield() 出讓線程
        
        // public static void join() 插入線程
    }
}
