package MultithreadingDemo;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MyTest extends Thread {
    
    static int ticket = 0;
    // static Object obj = new Object();
    static Lock lock = new ReentrantLock();

    // @Override
    // public void run() {
    //     while (true) {
    //        synchronized(MyTest.class){
    //        // synchronized(obj){
    //          if(ticket < 100){
    //             try {
    //                 Thread.sleep(100);
    //             } catch (InterruptedException e) {
    //                 e.printStackTrace();
    //             }
    //             ticket++;
    //             System.out.println(getName() + "賣出第" + ticket + "票");
    //         }else{
    //             break;
    //         }
    //     }
    //     }
        
    // }
    @Override
    public void run(){
        while (true) {
            lock.lock();
            try {
                if(ticket < 100){
                    Thread.sleep(100);
                    ticket++;
                    System.out.println(getName() + "賣出第" + ticket + "票");
                }else{
                    break;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lock.unlock();
            }        }
    }
    
}
