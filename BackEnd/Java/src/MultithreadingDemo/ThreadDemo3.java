package MultithreadingDemo;

import java.util.concurrent.ArrayBlockingQueue;

public class ThreadDemo3 {
    public static void main(String[] args) {
        // 線程安全的問題,同步代式塊,鎖
        // 電影院賣票, 100張票, 3個賣票窗口
        
        MyTest t1 = new MyTest();
        MyTest t2 = new MyTest();
        MyTest t3 = new MyTest();

        t1.setName("一號窗口: ");
        t2.setName("二號窗口: ");
        t3.setName("三號窗口: ");

        t1.start();
        t2.start();
        t3.start();

        Producers c = new Producers();
        Consumers f = new Consumers();

        c.setName("c");
        f.setName("f");

        c.start();
        f.start();

        // 阻塞隊列
        ArrayBlockingQueue<String> queue = new ArrayBlockingQueue<>(1);

        Producers1 c1 = new Producers1(queue);
        Consumers1 f1 = new Consumers1(queue);

        c1.start();
        f1.start();
    }
}
